// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xe1 extends c4 {
    public final String a;
    public final String b;
    public final mqd c;
    public final uw7 d;
    public final boolean e;
    public final boolean f;
    public static final zk6 h = new zk6("CastMediaOptions", null);
    public static final Parcelable.Creator<xe1> CREATOR = new igd((byte) 28);

    public xe1(String str, String str2, IBinder iBinder, uw7 uw7Var, boolean z, boolean z2) {
        mqd mqdVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            mqdVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            mqdVar = queryLocalInterface instanceof mqd ? (mqd) queryLocalInterface : new mqd(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
        }
        this.c = mqdVar;
        this.d = uw7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        mqd mqdVar = this.c;
        if (mqdVar != null) {
            try {
                Parcel T = mqdVar.T(mqdVar.R(), 2);
                hr5 T2 = ez7.T(T.readStrongBinder());
                T.recycle();
                if (ez7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", mqd.class.getSimpleName());
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.l(parcel, 3, this.b);
        mqd mqdVar = this.c;
        c9f.f(parcel, 4, mqdVar == null ? null : mqdVar.b);
        c9f.k(parcel, 5, this.d, i);
        c9f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        c9f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        c9f.s(parcel, r);
    }
}
