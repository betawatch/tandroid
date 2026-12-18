// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vie extends c4 {
    public static final Parcelable.Creator<vie> CREATOR = new rfe((byte) 11);
    public final int a;
    public final boolean b;
    public final boolean c;

    public vie(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        hkf.s(parcel, r);
    }
}
