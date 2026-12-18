// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class x3f extends c4 {
    public static final Parcelable.Creator<x3f> CREATOR = new roe((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public x3f(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        hkf.p(parcel, 4, this.c);
        hkf.s(parcel, r);
    }
}
