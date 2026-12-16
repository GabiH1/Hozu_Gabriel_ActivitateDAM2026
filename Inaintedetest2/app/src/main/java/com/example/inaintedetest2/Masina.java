package com.example.inaintedetest2;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "masina")
public class Masina implements Parcelable {
    @PrimaryKey
    private int id;
    private String marca;
    private float pret;
    private boolean esteElectrica;
    private String combustibil;
    private int caiPutere;

    @Override
    public String toString() {
        return "Masina{" +
                "id=" + id +
                ", marca='" + marca + '\'' +
                ", pret=" + pret +
                ", esteElectrica=" + esteElectrica +
                ", combustibil='" + combustibil + '\'' +
                ", caiPutere=" + caiPutere +
                '}';
    }

    public Masina(int id, String marca, float pret, boolean esteElectrica, String combustibil, int caiPutere) {
        this.id = id;
        this.marca = marca;
        this.pret = pret;
        this.esteElectrica = esteElectrica;
        this.combustibil = combustibil;
        this.caiPutere = caiPutere;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public float getPret() {
        return pret;
    }

    public void setPret(float pret) {
        this.pret = pret;
    }

    public boolean isEsteElectrica() {
        return esteElectrica;
    }

    public void setEsteElectrica(boolean esteElectrica) {
        this.esteElectrica = esteElectrica;
    }

    public String getCombustibil() {
        return combustibil;
    }

    public void setCombustibil(String combustibil) {
        this.combustibil = combustibil;
    }

    public int getCaiPutere() {
        return caiPutere;
    }

    public void setCaiPutere(int caiPutere) {
        this.caiPutere = caiPutere;
    }

    @Ignore
    protected Masina(Parcel in) {
        id = in.readInt();
        marca = in.readString();
        pret = in.readFloat();
        esteElectrica = in.readByte() != 0;
        combustibil = in.readString();
        caiPutere = in.readInt();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(marca);
        dest.writeFloat(pret);
        dest.writeByte((byte) (esteElectrica ? 1 : 0));
        dest.writeString(combustibil);
        dest.writeInt(caiPutere);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Masina> CREATOR = new Creator<Masina>() {
        @Override
        public Masina createFromParcel(Parcel in) {
            return new Masina(in);
        }

        @Override
        public Masina[] newArray(int size) {
            return new Masina[size];
        }
    };
}
