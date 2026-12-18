// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vxd extends kpd {
    public final myd Z(qf1 qf1Var, ew5 ew5Var, bwd bwdVar) {
        myd bydVar;
        Parcel R = R();
        l6e.c(R, qf1Var);
        l6e.d(R, ew5Var);
        l6e.d(R, bwdVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = gyd.b;
        if (readStrongBinder == null) {
            bydVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            bydVar = queryLocalInterface instanceof myd ? (myd) queryLocalInterface : new byd(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return bydVar;
    }

    public final tzd a0(l58 l58Var, ew5 ew5Var, ew5 ew5Var2) {
        tzd izdVar;
        Parcel R = R();
        l6e.d(R, l58Var);
        l6e.d(R, ew5Var);
        l6e.d(R, ew5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = kzd.b;
        if (readStrongBinder == null) {
            izdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            izdVar = queryLocalInterface instanceof tzd ? (tzd) queryLocalInterface : new izd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return izdVar;
    }

    public final m0e b0(String str, String str2, bwd bwdVar) {
        m0e zzdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        l6e.d(R, bwdVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = i0e.b;
        if (readStrongBinder == null) {
            zzdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            zzdVar = queryLocalInterface instanceof m0e ? (m0e) queryLocalInterface : new zzd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return zzdVar;
    }

    public final y7f c0(l58 l58Var, bwd bwdVar, int i, int i2) {
        y7f dweVar;
        Parcel R = R();
        l6e.d(R, l58Var);
        l6e.d(R, bwdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(v18.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = j2f.b;
        if (readStrongBinder == null) {
            dweVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            dweVar = queryLocalInterface instanceof y7f ? (y7f) queryLocalInterface : new dwe(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return dweVar;
    }

    public final y7f d0(l58 l58Var, l58 l58Var2, bwd bwdVar, int i, int i2) {
        y7f dweVar;
        Parcel R = R();
        l6e.d(R, l58Var);
        l6e.d(R, l58Var2);
        l6e.d(R, bwdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(v18.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = j2f.b;
        if (readStrongBinder == null) {
            dweVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            dweVar = queryLocalInterface instanceof y7f ? (y7f) queryLocalInterface : new dwe(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return dweVar;
    }
}
