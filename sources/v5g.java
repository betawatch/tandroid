// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v5g extends c4 {
    public static final Parcelable.Creator<v5g> CREATOR = new x5g((byte) 0);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public v5g(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        hkf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        hkf.s(parcel, r);
    }
}
