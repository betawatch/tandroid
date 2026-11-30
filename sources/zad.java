// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zad extends c4 {
    public static final Parcelable.Creator<zad> CREATOR = new p8d((byte) 15);
    public final int a;
    public final IBinder b;
    public final ft2 c;
    public final boolean d;
    public final boolean e;

    public zad(int i, IBinder iBinder, ft2 ft2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = ft2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object xlfVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zad)) {
            return false;
        }
        zad zadVar = (zad) obj;
        if (!this.c.equals(zadVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            xlfVar = null;
        } else {
            int i = f5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            xlfVar = queryLocalInterface instanceof vj5 ? (vj5) queryLocalInterface : new xlf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = zadVar.b;
        if (iBinder2 != null) {
            int i2 = f5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof vj5 ? (vj5) queryLocalInterface2 : new xlf(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return txe.a(xlfVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.f(parcel, 2, this.b);
        a1f.k(parcel, 3, this.c, i);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        a1f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        a1f.s(parcel, r);
    }
}
