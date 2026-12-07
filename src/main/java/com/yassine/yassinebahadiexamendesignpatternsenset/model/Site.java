package com.yassine.yassinebahadiexamendesignpatternsenset.model;

/**
 * @author pc
 **/
public class Site {

    private String code;
    private String nom;
    private TypeSite type;

    public Site(String code, String nom, TypeSite type) {
        this.code = code;
        this.nom = nom;
        this.type = type;
    }

    public String getCode() {
        return code;
    }

    public String getNom() {
        return nom;
    }

    public TypeSite getType() {
        return type;
    }

    @Override
    public String toString() {
        return nom + " (" + code + ")";
    }
}