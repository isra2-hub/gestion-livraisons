import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
//orderService hwa l massoul 3l communication fl backend
//Angular                    Spring Boot
  // |                            |
   //| ---- GET /orders --------> |
   //|                            |
   //| <---- liste orders --------|
@Injectable({ providedIn: 'root' })
export class OrdersService {
    constructor(private http: HttpClient){}
getMyOrders() {
  return this.http.get<any[]>('http://localhost:8081/orders/my-orders');
}        //t9oul lel backend het el orders 
deleteOrder(id:number){
return this.http.delete(`http://localhost:8081/orders/${id}`);
}   
updateOrder(id: number, order: any) {
  return this.http.put(
    `http://localhost:8081/orders/${id}`,
    order
  );
}
updateStatus(orderId: number, livreurId: number, status: string) {
  return this.http.put(
    `http://localhost:8081/orders/${orderId}/update-status/${livreurId}`,
    { status }
  );
}
confirmOrder(orderId: number) {

  return this.http.put(
    `http://localhost:8081/orders/${orderId}/confirm`,
    {}
  );

}
getOrderHistory(orderId: number) {
  return this.http.get<any[]>(
    `http://localhost:8081/orders/history/sorted/${orderId}`
  );
}
evaluateOrder(
  orderId: number,
  note: number,
  commentaire: string
) {
  return this.http.post(
    `http://localhost:8081/evaluations/${orderId}`,
    {
      note: note,
      commentaire: commentaire
    }
  );
}
}


