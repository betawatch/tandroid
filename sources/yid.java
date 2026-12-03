// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yid extends mad {
    public final pjd Z(le1 le1Var, uo5 uo5Var, bhd bhdVar) {
        pjd ejdVar;
        Parcel R = R();
        srd.c(R, le1Var);
        srd.d(R, uo5Var);
        srd.d(R, bhdVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = jjd.b;
        if (readStrongBinder == null) {
            ejdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            ejdVar = queryLocalInterface instanceof pjd ? (pjd) queryLocalInterface : new ejd(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return ejdVar;
    }

    public final ykd a0(yv7 yv7Var, uo5 uo5Var, uo5 uo5Var2) {
        ykd nkdVar;
        Parcel R = R();
        srd.d(R, yv7Var);
        srd.d(R, uo5Var);
        srd.d(R, uo5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = pkd.b;
        if (readStrongBinder == null) {
            nkdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            nkdVar = queryLocalInterface instanceof ykd ? (ykd) queryLocalInterface : new nkd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return nkdVar;
    }

    public final rld b0(String str, String str2, bhd bhdVar) {
        rld eldVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        srd.d(R, bhdVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = nld.b;
        if (readStrongBinder == null) {
            eldVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            eldVar = queryLocalInterface instanceof rld ? (rld) queryLocalInterface : new eld(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return eldVar;
    }

    public final ete c0(yv7 yv7Var, bhd bhdVar, int i, int i2) {
        ete jheVar;
        Parcel R = R();
        srd.d(R, yv7Var);
        srd.d(R, bhdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(ds7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = qne.b;
        if (readStrongBinder == null) {
            jheVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            jheVar = queryLocalInterface instanceof ete ? (ete) queryLocalInterface : new jhe(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return jheVar;
    }

    public final ete d0(yv7 yv7Var, yv7 yv7Var2, bhd bhdVar, int i, int i2) {
        ete jheVar;
        Parcel R = R();
        srd.d(R, yv7Var);
        srd.d(R, yv7Var2);
        srd.d(R, bhdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(ds7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = qne.b;
        if (readStrongBinder == null) {
            jheVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            jheVar = queryLocalInterface instanceof ete ? (ete) queryLocalInterface : new jhe(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return jheVar;
    }
}
