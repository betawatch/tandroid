// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ymd extends led {
    public final pnd Z(ze1 ze1Var, hr5 hr5Var, bld bldVar) {
        pnd endVar;
        Parcel R = R();
        qvd.c(R, ze1Var);
        qvd.d(R, hr5Var);
        qvd.d(R, bldVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = jnd.b;
        if (readStrongBinder == null) {
            endVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            endVar = queryLocalInterface instanceof pnd ? (pnd) queryLocalInterface : new end(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return endVar;
    }

    public final xod a0(ez7 ez7Var, hr5 hr5Var, hr5 hr5Var2) {
        xod modVar;
        Parcel R = R();
        qvd.d(R, ez7Var);
        qvd.d(R, hr5Var);
        qvd.d(R, hr5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ood.b;
        if (readStrongBinder == null) {
            modVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            modVar = queryLocalInterface instanceof xod ? (xod) queryLocalInterface : new mod(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return modVar;
    }

    public final qpd b0(String str, String str2, bld bldVar) {
        qpd dpdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        qvd.d(R, bldVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = mpd.b;
        if (readStrongBinder == null) {
            dpdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            dpdVar = queryLocalInterface instanceof qpd ? (qpd) queryLocalInterface : new dpd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return dpdVar;
    }

    public final dxe c0(ez7 ez7Var, bld bldVar, int i, int i2) {
        dxe jleVar;
        Parcel R = R();
        qvd.d(R, ez7Var);
        qvd.d(R, bldVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(ov7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = pre.b;
        if (readStrongBinder == null) {
            jleVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            jleVar = queryLocalInterface instanceof dxe ? (dxe) queryLocalInterface : new jle(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return jleVar;
    }

    public final dxe d0(ez7 ez7Var, ez7 ez7Var2, bld bldVar, int i, int i2) {
        dxe jleVar;
        Parcel R = R();
        qvd.d(R, ez7Var);
        qvd.d(R, ez7Var2);
        qvd.d(R, bldVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(ov7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = pre.b;
        if (readStrongBinder == null) {
            jleVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            jleVar = queryLocalInterface instanceof dxe ? (dxe) queryLocalInterface : new jle(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return jleVar;
    }
}
