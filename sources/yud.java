// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yud extends c4 {
    public static final Parcelable.Creator<yud> CREATOR = new msd((byte) 15);
    public final int a;
    public final IBinder b;
    public final tx2 c;
    public final boolean d;
    public final boolean e;

    public yud(int i, IBinder iBinder, tx2 tx2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = tx2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object n5gVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yud)) {
            return false;
        }
        yud yudVar = (yud) obj;
        if (!this.c.equals(yudVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            n5gVar = null;
        } else {
            int i = f5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            n5gVar = queryLocalInterface instanceof dv5 ? (dv5) queryLocalInterface : new n5g(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = yudVar.b;
        if (iBinder2 != null) {
            int i2 = f5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof dv5 ? (dv5) queryLocalInterface2 : new n5g(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return lif.a(n5gVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.f(parcel, 2, this.b);
        nlf.k(parcel, 3, this.c, i);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        nlf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        nlf.s(parcel, r);
    }
}
