export class InvoiceDto {

    constructor(public id: number, public customerName: string, public issueDate: Date, public dueDate: Date, public itemName: string, public comment: string, public price: number) {}

}