// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zr6 extends c4 {
    public static final Parcelable.Creator<zr6> CREATOR = new lxe((byte) 0);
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
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 2, this.a, i);
        q9f.l(parcel, 3, this.b);
        q9f.l(parcel, 4, this.c);
        el0 el0Var = this.d;
        q9f.f(parcel, 5, el0Var == null ? null : el0Var.a.asBinder());
        float f = this.e;
        q9f.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        q9f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        q9f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        q9f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        q9f.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        q9f.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        q9f.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        q9f.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        q9f.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.E;
        q9f.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        q9f.s(parcel, r);
    }
}
