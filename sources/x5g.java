// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class x5g extends c4 {
    public static final Parcelable.Creator<x5g> CREATOR = new l3g((byte) 15);
    public final int a;
    public final IBinder b;
    public final vu2 c;
    public final boolean d;
    public final boolean e;

    public x5g(int i, IBinder iBinder, vu2 vu2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = vu2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object kgiVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x5g)) {
            return false;
        }
        x5g x5gVar = (x5g) obj;
        if (!this.c.equals(x5gVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            kgiVar = null;
        } else {
            int i = f5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            kgiVar = queryLocalInterface instanceof jp5 ? (jp5) queryLocalInterface : new kgi(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = x5gVar.b;
        if (iBinder2 != null) {
            int i2 = f5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof jp5 ? (jp5) queryLocalInterface2 : new kgi(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return tth.a(kgiVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.f(parcel, 2, this.b);
        wwh.k(parcel, 3, this.c, i);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        wwh.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        wwh.s(parcel, r);
    }
}
