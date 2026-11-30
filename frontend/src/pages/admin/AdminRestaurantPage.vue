<script setup lang="ts">
import { useLoginStore } from '@/modules/auth'
import { AdminRestaurantWorkspace } from '@/modules/admin'
import { RestaurantCorrection, RestaurantDetail } from '@/modules/restaurant'

defineProps<{ editing?: boolean; detail?: boolean; id?: string }>()
const auth = useLoginStore()
</script>

<template>
  <AdminRestaurantWorkspace
    :editing="editing"
    :detail="detail"
    :username="auth.user?.username ?? ''"
    :logging-out="auth.loggingOut"
    :session-error="auth.error"
    @logout="auth.signOut"
  >
    <RestaurantCorrection v-if="editing" :id="id" :key="id ?? 'new'" :submission="!id" admin />
    <RestaurantDetail v-else-if="detail && id" :id="id" admin />
  </AdminRestaurantWorkspace>
</template>
