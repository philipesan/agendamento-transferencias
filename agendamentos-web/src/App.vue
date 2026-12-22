<script setup lang="ts">
  import TransferDashboard from '@views/TransferDashboard.vue'
  import Toast from 'primevue/toast'
  import { useToast } from 'primevue/usetoast'
  import { registerErrorNotifier } from '@/utils/apiErrorHandler'
  import {onMounted} from "vue";

  const toast = useToast()

  onMounted(() => {
    registerErrorNotifier((message: string) => {
      toast.add({
        severity: 'error',
        summary: 'Erro na operação',
        detail: message,
        life: 6000
      })
    })
  })
</script>

<template>
  <Toast
      position="top-right"
      :life="6000"
      :group="undefined"
  />
  <TransferDashboard />
</template>
