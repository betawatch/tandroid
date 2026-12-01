// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class vdd extends c4 {
    public static final Parcelable.Creator<vdd> CREATOR = new lbd((byte) 15);
    public final int a;
    public final IBinder b;
    public final zt2 c;
    public final boolean d;
    public final boolean e;

    public vdd(int i, IBinder iBinder, zt2 zt2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = zt2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object sofVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vdd)) {
            return false;
        }
        vdd vddVar = (vdd) obj;
        if (!this.c.equals(vddVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            sofVar = null;
        } else {
            int i = f5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            sofVar = queryLocalInterface instanceof wl5 ? (wl5) queryLocalInterface : new sof(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = vddVar.b;
        if (iBinder2 != null) {
            int i2 = f5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof wl5 ? (wl5) queryLocalInterface2 : new sof(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return s0f.a(sofVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.f(parcel, 2, this.b);
        y3f.k(parcel, 3, this.c, i);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        y3f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        y3f.s(parcel, r);
    }
}
