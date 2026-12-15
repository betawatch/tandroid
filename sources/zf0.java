// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zf0 extends c4 {
    public static final Parcelable.Creator<zf0> CREATOR = new k5e((byte) 16);
    public dg0 a;
    public String b;
    public String c;
    public eg0[] d;
    public bg0[] e;
    public String[] f;
    public wf0[] h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 2, this.a, i);
        o9f.l(parcel, 3, this.b);
        o9f.l(parcel, 4, this.c);
        o9f.o(parcel, 5, this.d, i);
        o9f.o(parcel, 6, this.e, i);
        o9f.m(parcel, 7, this.f);
        o9f.o(parcel, 8, this.h, i);
        o9f.s(parcel, r);
    }
}
