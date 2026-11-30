// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wgd extends k8d {
    public final nhd Z(nd1 nd1Var, dn5 dn5Var, zed zedVar) {
        nhd chdVar;
        Parcel R = R();
        ppd.c(R, nd1Var);
        ppd.d(R, dn5Var);
        ppd.d(R, zedVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = hhd.b;
        if (readStrongBinder == null) {
            chdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            chdVar = queryLocalInterface instanceof nhd ? (nhd) queryLocalInterface : new chd(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return chdVar;
    }

    public final vid a0(eu7 eu7Var, dn5 dn5Var, dn5 dn5Var2) {
        vid kidVar;
        Parcel R = R();
        ppd.d(R, eu7Var);
        ppd.d(R, dn5Var);
        ppd.d(R, dn5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = mid.b;
        if (readStrongBinder == null) {
            kidVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            kidVar = queryLocalInterface instanceof vid ? (vid) queryLocalInterface : new kid(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return kidVar;
    }

    public final ojd b0(String str, String str2, zed zedVar) {
        ojd bjdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        ppd.d(R, zedVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = kjd.b;
        if (readStrongBinder == null) {
            bjdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            bjdVar = queryLocalInterface instanceof ojd ? (ojd) queryLocalInterface : new bjd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return bjdVar;
    }

    public final dre c0(eu7 eu7Var, zed zedVar, int i, int i2) {
        dre ifeVar;
        Parcel R = R();
        ppd.d(R, eu7Var);
        ppd.d(R, zedVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(lq7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = ple.b;
        if (readStrongBinder == null) {
            ifeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            ifeVar = queryLocalInterface instanceof dre ? (dre) queryLocalInterface : new ife(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return ifeVar;
    }

    public final dre d0(eu7 eu7Var, eu7 eu7Var2, zed zedVar, int i, int i2) {
        dre ifeVar;
        Parcel R = R();
        ppd.d(R, eu7Var);
        ppd.d(R, eu7Var2);
        ppd.d(R, zedVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(lq7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = ple.b;
        if (readStrongBinder == null) {
            ifeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            ifeVar = queryLocalInterface instanceof dre ? (dre) queryLocalInterface : new ife(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return ifeVar;
    }
}
