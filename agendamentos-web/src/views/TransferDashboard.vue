<script setup lang="ts">
  import { onMounted, ref } from 'vue';
  import type { TransferFilterForm } from '@/types/transfer'

  import TransferFilters from '@/components/transfers/TransferFilters.vue'
  import TransferTable from '@/components/transfers/TransferTable.vue'
  import TransferScheduleDialog from '@/components/transfers/TransferScheduleDialog.vue'

  import { useTransferStatement } from '@/composables/transfers/useTransferStatement.ts'

  import Button from 'primevue/button';
  import Card from 'primevue/card';

  const showTransferDialog = ref(false)

  const {
    transfers,
    loading,
    page,
    rows,
    totalRecords,
    loadTransfers,
    changePage,
    changeSort,
    search,
    clearFilters
  } = useTransferStatement()

  const filterForm = ref<TransferFilterForm>({
    sourceAccount: '',
    destinationAccount: '',
    transferDateRange: [],
    schedulingDateRange: []
  })

  function resetFilters() {
    filterForm.value = {
      sourceAccount: '',
      destinationAccount: '',
      transferDateRange: [],
      schedulingDateRange: []
    }

    clearFilters()
  }

  onMounted(loadTransfers)
</script>

<template>
  <div class="app-container">

    <!-- Header -->
    <header class="app-header">
      <div class="header-content">
        <div class="brand">
          <i class="pi pi-building-columns brand-icon"></i>

          <div class="brand-divider"></div>

          <div>
            <h1>Agendamento de Transferências</h1>
          </div>
        </div>

        <Button
            label="Nova transferência"
            icon="pi pi-plus"
            class="new-transfer-button"
            @click="showTransferDialog = true"
        />
      </div>
    </header>

    <!-- Main -->
    <main class="main-content">

      <Card class="dashboard-card">

        <template #title>
          <div class="section-title">
            <i class="pi pi-file-edit"></i>
            <span>Extrato de agendamentos</span>
          </div>
        </template>

        <template #content>
          <TransferFilters
              v-model="filterForm"
              @search="search"
              @clear="resetFilters"
          />

          <TransferTable
              :transfers="transfers"
              :loading="loading"
              :total-records="totalRecords"
              :rows="rows"
              :first="page * rows"
              @page="changePage"
              @sort="changeSort"
          />
        </template>
      </Card>
    </main>

    <TransferScheduleDialog
        v-model:visible="showTransferDialog"
        @scheduled="loadTransfers"
    />

  </div>
</template>

<style scoped>

</style>
