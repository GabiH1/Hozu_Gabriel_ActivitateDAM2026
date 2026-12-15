package com.example.test2;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "zboruri")
public class Zbor implements Parcelable {
    @PrimaryKey
    private int id;
    private String destinatie;
    private int durata;

    public Zbor(int id, String destinatie, int durata) {
        this.id = id;
        this.destinatie = destinatie;
        this.durata = durata;
    }
    @Ignore
    protected Zbor(Parcel in) {
        id = in.readInt();
        destinatie = in.readString();
        durata = in.readInt();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(destinatie);
        dest.writeInt(durata);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Zbor> CREATOR = new Creator<Zbor>() {
        @Override
        public Zbor createFromParcel(Parcel in) {
            return new Zbor(in);
        }

        @Override
        public Zbor[] newArray(int size) {
            return new Zbor[size];
        }
    };

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDestinatie() {
        return destinatie;
    }

    public void setDestinatie(String destinatie) {
        this.destinatie = destinatie;
    }

    public int getDurata() {
        return durata;
    }

    public void setDurata(int durata) {
        this.durata = durata;
    }

    @Override
    public String toString() {
        return "Zbor{" +
                "id=" + id +
                ", destinatie='" + destinatie + '\'' +
                ", durata=" + durata +
                '}';
    }
}
