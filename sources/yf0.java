// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class yf0 extends c4 {
    public static final Parcelable.Creator<yf0> CREATOR = new g3e((byte) 16);
    public cg0 a;
    public String b;
    public String c;
    public dg0[] d;
    public ag0[] e;
    public String[] f;
    public vf0[] h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 2, this.a, i);
        i7f.l(parcel, 3, this.b);
        i7f.l(parcel, 4, this.c);
        i7f.o(parcel, 5, this.d, i);
        i7f.o(parcel, 6, this.e, i);
        i7f.m(parcel, 7, this.f);
        i7f.o(parcel, 8, this.h, i);
        i7f.s(parcel, r);
    }
}
