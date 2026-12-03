// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zid extends nad {
    public final qjd Z(le1 le1Var, vo5 vo5Var, chd chdVar) {
        qjd fjdVar;
        Parcel R = R();
        trd.c(R, le1Var);
        trd.d(R, vo5Var);
        trd.d(R, chdVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = kjd.b;
        if (readStrongBinder == null) {
            fjdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            fjdVar = queryLocalInterface instanceof qjd ? (qjd) queryLocalInterface : new fjd(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return fjdVar;
    }

    public final zkd a0(zv7 zv7Var, vo5 vo5Var, vo5 vo5Var2) {
        zkd okdVar;
        Parcel R = R();
        trd.d(R, zv7Var);
        trd.d(R, vo5Var);
        trd.d(R, vo5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = qkd.b;
        if (readStrongBinder == null) {
            okdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            okdVar = queryLocalInterface instanceof zkd ? (zkd) queryLocalInterface : new okd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return okdVar;
    }

    public final sld b0(String str, String str2, chd chdVar) {
        sld fldVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        trd.d(R, chdVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = old.b;
        if (readStrongBinder == null) {
            fldVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            fldVar = queryLocalInterface instanceof sld ? (sld) queryLocalInterface : new fld(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return fldVar;
    }

    public final fte c0(zv7 zv7Var, chd chdVar, int i, int i2) {
        fte kheVar;
        Parcel R = R();
        trd.d(R, zv7Var);
        trd.d(R, chdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(es7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = rne.b;
        if (readStrongBinder == null) {
            kheVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            kheVar = queryLocalInterface instanceof fte ? (fte) queryLocalInterface : new khe(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return kheVar;
    }

    public final fte d0(zv7 zv7Var, zv7 zv7Var2, chd chdVar, int i, int i2) {
        fte kheVar;
        Parcel R = R();
        trd.d(R, zv7Var);
        trd.d(R, zv7Var2);
        trd.d(R, chdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(es7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = rne.b;
        if (readStrongBinder == null) {
            kheVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            kheVar = queryLocalInterface instanceof fte ? (fte) queryLocalInterface : new khe(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return kheVar;
    }
}
