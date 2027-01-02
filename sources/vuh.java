// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vuh extends e4 {
    public static final Parcelable.Creator<vuh> CREATOR = new tuh((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public vuh(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vuh.class != obj.getClass()) {
            return false;
        }
        vuh vuhVar = (vuh) obj;
        return this.a == vuhVar.a && this.b == vuhVar.b && this.c.equals(vuhVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return b50.k(sr2.p("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        c9i.l(parcel, 4, this.c);
        c9i.s(parcel, r);
    }
}
