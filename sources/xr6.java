// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xr6 extends c4 {
    public static final Parcelable.Creator<xr6> CREATOR = new jxe((byte) 0);
    public float E;
    public LatLng a;
    public String b;
    public String c;
    public el0 d;
    public float e;
    public float f;
    public boolean h;
    public boolean n;
    public boolean r;
    public float s;
    public float w;
    public float x;
    public float y;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 2, this.a, i);
        o9f.l(parcel, 3, this.b);
        o9f.l(parcel, 4, this.c);
        el0 el0Var = this.d;
        o9f.f(parcel, 5, el0Var == null ? null : el0Var.a.asBinder());
        float f = this.e;
        o9f.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        o9f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        o9f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        o9f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        o9f.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        o9f.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        o9f.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        o9f.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        o9f.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.E;
        o9f.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        o9f.s(parcel, r);
    }
}
