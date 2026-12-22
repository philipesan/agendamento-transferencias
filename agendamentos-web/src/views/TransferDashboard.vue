<script setup lang="ts">
  import { ref, onMounted  } from 'vue';
  import { transferService } from '@/services/transferService'
  import type { TransferFeeRule } from '@/types/transfer'

  import Button from 'primevue/button';
  import Card from 'primevue/card';
  import InputText from 'primevue/inputtext';
  import DatePicker from 'primevue/datepicker';
  import InputNumber from 'primevue/inputnumber';
  import DataTable from 'primevue/datatable';
  import Column from 'primevue/column';
  import Dialog from 'primevue/dialog';

  const feeRules = ref<TransferFeeRule[]>([])

  async function loadFeeRules() {
    feeRules.value = await transferService.findFeeRules()
  }

  onMounted(loadFeeRules)

  // Dados estáticos para composição do layout
  const transfers = ref([
    {
      id: 1,
      sourceAccount: '0123456789',
      destinationAccount: '9876543210',
      amount: 1000.00,
      fee: 28.00,
      transferDate: '21/12/2026',
      schedulingDate: '21/12/2026 14:32'
    },
    {
      id: 2,
      sourceAccount: '1111111111',
      destinationAccount: '2222222222',
      amount: 500.00,
      fee: 12.00,
      transferDate: '29/12/2026',
      schedulingDate: '21/12/2026 13:45'
    },
    {
      id: 3,
      sourceAccount: '3333333333',
      destinationAccount: '4444444444',
      amount: 2500.00,
      fee: 82.00,
      transferDate: '05/01/2027',
      schedulingDate: '20/12/2026 18:20'
    }
  ]);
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
            <p>Consulte e gerencie seus agendamentos</p>
          </div>
        </div>

        <Button
            label="Nova transferência"
            icon="pi pi-plus"
            class="new-transfer-button"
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

          <!-- Filters -->
          <div class="filters-container">

            <div class="filter-field">
              <label>Conta de origem</label>
              <InputText
                  placeholder="Digite a conta (10 dígitos)"
                  maxlength="10"
              />
            </div>

            <div class="filter-field">
              <label>Conta de destino</label>
              <InputText
                  placeholder="Digite a conta (10 dígitos)"
                  maxlength="10"
              />
            </div>

            <div class="filter-field">
              <label>Data do agendamento</label>
              <DatePicker
                  placeholder="dd/mm/aaaa"
                  dateFormat="dd/mm/yy"
                  showIcon
              />
            </div>

            <div class="filter-field">
              <label>Até</label>
              <DatePicker
                  placeholder="dd/mm/aaaa"
                  dateFormat="dd/mm/yy"
                  showIcon
              />
            </div>

            <div class="filter-actions">
              <Button
                  label="Pesquisar"
                  icon="pi pi-search"
                  class="search-button"
              />

              <Button
                  label="Limpar"
                  icon="pi pi-refresh"
                  text
                  class="clear-button"
              />
            </div>

          </div>

          <!-- Transfers Table -->
          <DataTable
              :value="transfers"
              dataKey="id"
              paginator
              :rows="10"
              :rowsPerPageOptions="[10, 20, 50]"
              paginatorTemplate="CurrentPageReport PrevPageLink PageLinks NextPageLink"
              currentPageReportTemplate="Mostrando {first} a {last} de {totalRecords} agendamentos"
              class="transfers-table"
          >
            <Column
                field="sourceAccount"
                header="Conta de origem"
            />

            <Column
                field="destinationAccount"
                header="Conta de destino"
            />

            <Column
                field="amount"
                header="Valor"
            >
              <template #body="{ data }">
                {{ data.amount.toLocaleString('pt-BR', {
                style: 'currency',
                currency: 'BRL'
              }) }}
              </template>
            </Column>

            <Column
                field="fee"
                header="Taxa"
            >
              <template #body="{ data }">
                {{ data.fee.toLocaleString('pt-BR', {
                style: 'currency',
                currency: 'BRL'
              }) }}
              </template>
            </Column>

            <Column
                field="transferDate"
                header="Data da transferência"
            />

            <Column
                field="schedulingDate"
                header="Agendado em"
            />
          </DataTable>

        </template>
      </Card>
    </main>

    <!-- Static transfer dialog -->
    <Dialog
        :visible="true"
        modal
        :draggable="false"
        :closable="true"
        class="transfer-dialog"
        :style="{ width: '630px' }"
    >
      <template #header>
        <div class="dialog-title">
          <i class="pi pi-calendar-plus"></i>
          <span>Nova transferência</span>
        </div>
      </template>

      <div class="transfer-form">

        <div class="form-grid">

          <div class="form-field">
            <label>Conta de origem <span>*</span></label>
            <InputText placeholder="Digite a conta (10 dígitos)" />
          </div>

          <div class="form-field">
            <label>Conta de destino <span>*</span></label>
            <InputText placeholder="Digite a conta (10 dígitos)" />
          </div>

          <div class="form-field">
            <label>Valor da transferência <span>*</span></label>
            <InputNumber
                placeholder="0,00"
                mode="currency"
                currency="BRL"
                locale="pt-BR"
            />
          </div>

          <div class="form-field">
            <label>Data da transferência <span>*</span></label>
            <DatePicker
                placeholder="dd/mm/aaaa"
                dateFormat="dd/mm/yy"
                showIcon
            />
          </div>

        </div>

        <!-- Fee Preview -->
        <div class="fee-preview">

          <div class="fee-icon">
            <i class="pi pi-info-circle"></i>
          </div>

          <div class="fee-content">
            <strong>Prévia da taxa</strong>
            <h2>R$ 28,00</h2>
            <p>
              Valor estimado; a taxa final será recalculada pelo servidor.
            </p>
          </div>

        </div>

        <!-- Dialog Actions -->
        <div class="dialog-actions">
          <Button
              label="Cancelar"
              outlined
              class="cancel-button"
          />

          <Button
              label="Agendar transferência"
              icon="pi pi-check"
              class="confirm-button"
          />
        </div>

      </div>
    </Dialog>

  </div>
</template>

<style scoped>

</style>