// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class yid extends mad {
    public final pjd Z(me1 me1Var, wo5 wo5Var, bhd bhdVar) {
        pjd ejdVar;
        Parcel R = R();
        srd.c(R, me1Var);
        srd.d(R, wo5Var);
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

    public final ykd a0(zv7 zv7Var, wo5 wo5Var, wo5 wo5Var2) {
        ykd nkdVar;
        Parcel R = R();
        srd.d(R, zv7Var);
        srd.d(R, wo5Var);
        srd.d(R, wo5Var2);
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

    public final ete c0(zv7 zv7Var, bhd bhdVar, int i, int i2) {
        ete jheVar;
        Parcel R = R();
        srd.d(R, zv7Var);
        srd.d(R, bhdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(es7.D5);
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

    public final ete d0(zv7 zv7Var, zv7 zv7Var2, bhd bhdVar, int i, int i2) {
        ete jheVar;
        Parcel R = R();
        srd.d(R, zv7Var);
        srd.d(R, zv7Var2);
        srd.d(R, bhdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(es7.D5);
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
