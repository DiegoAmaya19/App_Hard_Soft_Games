package devseniorproyectofinal.appjuegos.model.DTOs.response;

public record OrderResponse (

    String status,

    String date,

    Long idUser,

    Long idProduct,

    int quantity,

    double unitPrice

){
    
}