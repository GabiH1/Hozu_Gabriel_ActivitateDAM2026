package com.example.cursuri;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "cursuri")
public class Cursuri implements Parcelable {
    @PrimaryKey
    private int idCurs;
    private String denumire;
    private String profesorTitular;

    public Cursuri(int idCurs, String denumire, String profesorTitular) {
        this.idCurs = idCurs;
        this.denumire = denumire;
        this.profesorTitular = profesorTitular;
    }

    @Ignore
    protected Cursuri(Parcel in) {
        idCurs = in.readInt();
        denumire = in.readString();
        profesorTitular = in.readString();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(idCurs);
        dest.writeString(denumire);
        dest.writeString(profesorTitular);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Cursuri> CREATOR = new Creator<Cursuri>() {
        @Override
        public Cursuri createFromParcel(Parcel in) {
            return new Cursuri(in);
        }

        @Override
        public Cursuri[] newArray(int size) {
            return new Cursuri[size];
        }
    };

    public int getIdCurs() {
        return idCurs;
    }

    public void setIdCurs(int idCurs) {
        this.idCurs = idCurs;
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public String getProfesorTitular() {
        return profesorTitular;
    }

    public void setProfesorTitular(String profesorTitular) {
        this.profesorTitular = profesorTitular;
    }

    @Override
    public String toString() {
        return "Cursuri{" +
                "idCurs=" + idCurs +
                ", denumire='" + denumire + '\'' +
                ", profesorTitular='" + profesorTitular + '\'' +
                '}';
    }
}
