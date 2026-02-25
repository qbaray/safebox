export class AbstractLazyDataTable<T> {
    data: T[];

    loading: boolean;

    totalRecords: number;

    selectAll: boolean = false;

    selectedData: T[];
}