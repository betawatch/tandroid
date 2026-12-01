// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xd1 extends c4 {
    public final String a;
    public final String b;
    public final nld c;
    public final ts7 d;
    public final boolean e;
    public final boolean f;
    public static final ph6 h = new ph6("CastMediaOptions", null);
    public static final Parcelable.Creator<xd1> CREATOR = new kbd((byte) 28);

    public xd1(String str, String str2, IBinder iBinder, ts7 ts7Var, boolean z, boolean z2) {
        nld nldVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            nldVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            nldVar = queryLocalInterface instanceof nld ? (nld) queryLocalInterface : new nld(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
        }
        this.c = nldVar;
        this.d = ts7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        nld nldVar = this.c;
        if (nldVar != null) {
            try {
                Parcel T = nldVar.T(nldVar.R(), 2);
                bo5 T2 = iv7.T(T.readStrongBinder());
                T.recycle();
                if (iv7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", nld.class.getSimpleName());
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        nld nldVar = this.c;
        x3f.f(parcel, 4, nldVar == null ? null : nldVar.b);
        x3f.k(parcel, 5, this.d, i);
        x3f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        x3f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        x3f.s(parcel, r);
    }
}
