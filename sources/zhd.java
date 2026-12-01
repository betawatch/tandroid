// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zhd extends n9d {
    public final qid Z(zd1 zd1Var, bo5 bo5Var, cgd cgdVar) {
        qid fidVar;
        Parcel R = R();
        sqd.c(R, zd1Var);
        sqd.d(R, bo5Var);
        sqd.d(R, cgdVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = kid.b;
        if (readStrongBinder == null) {
            fidVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            fidVar = queryLocalInterface instanceof qid ? (qid) queryLocalInterface : new fid(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return fidVar;
    }

    public final yjd a0(iv7 iv7Var, bo5 bo5Var, bo5 bo5Var2) {
        yjd njdVar;
        Parcel R = R();
        sqd.d(R, iv7Var);
        sqd.d(R, bo5Var);
        sqd.d(R, bo5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = pjd.b;
        if (readStrongBinder == null) {
            njdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            njdVar = queryLocalInterface instanceof yjd ? (yjd) queryLocalInterface : new njd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return njdVar;
    }

    public final rkd b0(String str, String str2, cgd cgdVar) {
        rkd ekdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        sqd.d(R, cgdVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = nkd.b;
        if (readStrongBinder == null) {
            ekdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            ekdVar = queryLocalInterface instanceof rkd ? (rkd) queryLocalInterface : new ekd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return ekdVar;
    }

    public final fse c0(iv7 iv7Var, cgd cgdVar, int i, int i2) {
        fse lgeVar;
        Parcel R = R();
        sqd.d(R, iv7Var);
        sqd.d(R, cgdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(nr7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = rme.b;
        if (readStrongBinder == null) {
            lgeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            lgeVar = queryLocalInterface instanceof fse ? (fse) queryLocalInterface : new lge(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return lgeVar;
    }

    public final fse d0(iv7 iv7Var, iv7 iv7Var2, cgd cgdVar, int i, int i2) {
        fse lgeVar;
        Parcel R = R();
        sqd.d(R, iv7Var);
        sqd.d(R, iv7Var2);
        sqd.d(R, cgdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(nr7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = rme.b;
        if (readStrongBinder == null) {
            lgeVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            lgeVar = queryLocalInterface instanceof fse ? (fse) queryLocalInterface : new lge(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return lgeVar;
    }
}
