package com.licence.project.Exception;

public enum ErrorCodes {
    PRODUCT_NOT_FOUND(404),
    INVALID_PRODUCT(800),
    CATEGORIE_NOT_FOUND(406),
    INVALID_CATEGORIE(806),
    COMMANDE_NOT_FOUND(602),
    INVALID_COMMANDE(653),
    RECEPTION_NOT_FOUND(900),
    INVALID_RECEPTION(950),
    NOTIFICATION_NOT_FOUND(700),
    INVALID_NOTIFICATION(750),
    UTILISATEUR_NOT_FOUND(900),
    INVALID_UTILISATEUR(950),
    INVALID_ROLE(300),
    ROLE_NOT_FOUND(350),
    CLIENT_NOT_FOUND(200),
    INVALID_CLIENT(250),
    FOURNISSEUR_NOT_FOUND(500),
    INVALID_FOURNISSEUR(550),
    INVALID_VENTE(100),
    VENTE_NOT_FOUND(150),
    COMMANDE_NON_MODIFIABLE(404)

    ;



    private int code;
    ErrorCodes(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }


}
