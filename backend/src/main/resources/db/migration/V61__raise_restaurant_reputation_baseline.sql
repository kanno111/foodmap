-- 长期口碑的基准改为五分制3.8，平滑权重仍为2。重算生成列，保留原始累计和与排序索引。
ALTER TABLE restaurant_review_statistics
    MODIFY COLUMN reputation_score DECIMAL(12,8) GENERATED ALWAYS AS (
        CASE WHEN participant_count = 0 THEN NULL ELSE
            ((taste_sum * 0.70 + value_sum * 0.15 + service_sum * 0.10 + ambience_sum * 0.05) / 2
                + 7.6) / (participant_count + 2)
        END
    ) STORED COMMENT '五分制长期口碑分，八位小数，无评价为NULL';

-- 新投影版本与待同步任务同时提交。恢复执行时可产生更新版本，旧任务不会覆盖新分数。
START TRANSACTION;
UPDATE restaurants r
JOIN restaurant_review_statistics s ON s.restaurant_id = r.id
SET r.search_projection_version = r.search_projection_version + 1, r.updated_at = r.updated_at
WHERE r.deleted_at IS NULL AND s.participant_count > 0;

INSERT INTO restaurant_search_outbox (restaurant_id, projection_version)
SELECT r.id, r.search_projection_version
FROM restaurants r
JOIN restaurant_review_statistics s ON s.restaurant_id = r.id
WHERE r.deleted_at IS NULL AND s.participant_count > 0;
COMMIT;
