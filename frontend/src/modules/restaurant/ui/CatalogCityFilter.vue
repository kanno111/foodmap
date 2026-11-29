<script setup lang="ts">
import { useRestaurantCatalog } from '../model/catalog.store'
import RestaurantCityFilter from './RestaurantCityFilter.vue'

const catalog = useRestaurantCatalog()
</script>

<template>
  <RestaurantCityFilter
    v-model="catalog.cityName"
    class="catalog-city-filter"
    :cities="catalog.cities"
    :loading="catalog.citiesLoading"
    :error="catalog.citiesError"
    @load="catalog.loadCities"
  />
</template>

<style scoped>
.catalog-city-filter {
  margin-inline-end: -10px;
}
@media (max-width: 700px) {
  .catalog-city-filter {
    margin-inline-end: 0;
  }
}
</style>
