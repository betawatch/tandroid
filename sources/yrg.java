// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yrg extends c4 {
    public static final Parcelable.Creator<yrg> CREATOR = new wrg((byte) 11);
    public final byte a;
    public final byte b;
    public final String c;

    public yrg(byte b, byte b2, String str) {
        this.a = b;
        this.b = b2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yrg.class != obj.getClass()) {
            return false;
        }
        yrg yrgVar = (yrg) obj;
        return this.a == yrgVar.a && this.b == yrgVar.b && this.c.equals(yrgVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.a + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        return w50.k(rw2.p("AmsEntityUpdateParcelable{, mEntityId=", this.a, ", mAttributeId=", this.b, ", mValue='"), this.c, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        s4h.l(parcel, 4, this.c);
        s4h.s(parcel, r);
    }
}
