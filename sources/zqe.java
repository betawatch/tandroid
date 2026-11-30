// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zqe extends c4 {
    public static final Parcelable.Creator<zqe> CREATOR = new xqe((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public zqe(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zqe.class != obj.getClass()) {
            return false;
        }
        zqe zqeVar = (zqe) obj;
        return this.a == zqeVar.a && this.b == zqeVar.b && this.c.equals(zqeVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return b00.k(ls2.o("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u2f.l(parcel, 4, this.c);
        u2f.s(parcel, r);
    }
}
