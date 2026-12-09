// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yf0 extends c4 {
    public static final Parcelable.Creator<yf0> CREATOR = new n3e((byte) 16);
    public cg0 a;
    public String b;
    public String c;
    public dg0[] d;
    public ag0[] e;
    public String[] f;
    public vf0[] h;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 2, this.a, i);
        r7f.l(parcel, 3, this.b);
        r7f.l(parcel, 4, this.c);
        r7f.o(parcel, 5, this.d, i);
        r7f.o(parcel, 6, this.e, i);
        r7f.m(parcel, 7, this.f);
        r7f.o(parcel, 8, this.h, i);
        r7f.s(parcel, r);
    }
}
