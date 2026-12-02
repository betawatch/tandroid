// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class xd1 extends c4 {
    public final String a;
    public final String b;
    public final old c;
    public final us7 d;
    public final boolean e;
    public final boolean f;
    public static final oh6 h = new oh6("CastMediaOptions", null);
    public static final Parcelable.Creator<xd1> CREATOR = new lbd((byte) 28);

    public xd1(String str, String str2, IBinder iBinder, us7 us7Var, boolean z, boolean z2) {
        old oldVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            oldVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            oldVar = queryLocalInterface instanceof old ? (old) queryLocalInterface : new old(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
        }
        this.c = oldVar;
        this.d = us7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        old oldVar = this.c;
        if (oldVar != null) {
            try {
                Parcel T = oldVar.T(oldVar.R(), 2);
                ao5 T2 = jv7.T(T.readStrongBinder());
                T.recycle();
                if (jv7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", old.class.getSimpleName());
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        old oldVar = this.c;
        y3f.f(parcel, 4, oldVar == null ? null : oldVar.b);
        y3f.k(parcel, 5, this.d, i);
        y3f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        y3f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        y3f.s(parcel, r);
    }
}
