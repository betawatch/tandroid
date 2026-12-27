// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ydf extends c4 {
    public static final Parcelable.Creator<ydf> CREATOR = new mbf((byte) 15);
    public final int a;
    public final IBinder b;
    public final mx2 c;
    public final boolean d;
    public final boolean e;

    public ydf(int i, IBinder iBinder, mx2 mx2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = mx2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object nohVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ydf)) {
            return false;
        }
        ydf ydfVar = (ydf) obj;
        if (!this.c.equals(ydfVar.c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            nohVar = null;
        } else {
            int i = f5.b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            nohVar = queryLocalInterface instanceof wu5 ? (wu5) queryLocalInterface : new noh(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        IBinder iBinder2 = ydfVar.b;
        if (iBinder2 != null) {
            int i2 = f5.b;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof wu5 ? (wu5) queryLocalInterface2 : new noh(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
        }
        return m1h.a(nohVar, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        s4h.f(parcel, 2, this.b);
        s4h.k(parcel, 3, this.c, i);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        s4h.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        s4h.s(parcel, r);
    }
}
