// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ycf extends c4 {
    public static final Parcelable.Creator<ycf> CREATOR = new s7f((byte) 17);
    public Bundle a;
    public lf4[] b;
    public int c;
    public uw2 d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.b(parcel, 1, this.a);
        hkf.o(parcel, 2, this.b, i);
        int i2 = this.c;
        hkf.q(parcel, 3, 4);
        parcel.writeInt(i2);
        hkf.k(parcel, 4, this.d, i);
        hkf.s(parcel, r);
    }
}
