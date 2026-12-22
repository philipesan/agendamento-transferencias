export interface TransferResponse {
    id: number
    sourceAccount: string
    sourceAccountNumber: string
    destinationAccount: string
    destinationAccountNumber: string
    amount: number
    fee: number
    transferDate: string
    schedulingDate: string
}

export interface TransferPageResponse {
    content: TransferResponse[]
    page: number
    size: number
    totalElements: number
    totalPages: number
    first: boolean
    last: boolean
}

export interface TransferScheduleRequest {
    sourceAccount: string
    destinationAccount: string
    amount: number
    transferDate: string
}

export interface TransferFilters {
    sourceAccount?: string
    destinationAccount?: string
    startSchedulingDate?: string
    endSchedulingDate?: string
    startTransferDate?: string
    endTransferDate?: string
    page?: number
    size?: number
    sort?: string
}

export interface TransferFilterForm {
    sourceAccount: string
    destinationAccount: string
    transferDateRange: Date[]
    schedulingDateRange: Date[]
}

export interface TransferFeeRule {
    minDays: number
    maxDays: number
    fixedFee: number
    percentage: number
}

export interface TransferFeeRulesResponse {
    feeRules: TransferFeeRule[]
}
