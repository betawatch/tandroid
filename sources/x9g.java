// default package

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class x9g extends o1g {
    public final oag Z(bf1 bf1Var, nr5 nr5Var, d8g d8gVar) {
        oag dagVar;
        Parcel R = R();
        pig.c(R, bf1Var);
        pig.d(R, nr5Var);
        pig.d(R, d8gVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = iag.b;
        if (readStrongBinder == null) {
            dagVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            dagVar = queryLocalInterface instanceof oag ? (oag) queryLocalInterface : new dag(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
        }
        T.recycle();
        return dagVar;
    }

    public final wbg a0(oz7 oz7Var, nr5 nr5Var, nr5 nr5Var2) {
        wbg lbgVar;
        Parcel R = R();
        pig.d(R, oz7Var);
        pig.d(R, nr5Var);
        pig.d(R, nr5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = nbg.b;
        if (readStrongBinder == null) {
            lbgVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            lbgVar = queryLocalInterface instanceof wbg ? (wbg) queryLocalInterface : new lbg(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
        }
        T.recycle();
        return lbgVar;
    }

    public final pcg b0(String str, String str2, d8g d8gVar) {
        pcg ccgVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        pig.d(R, d8gVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = lcg.b;
        if (readStrongBinder == null) {
            ccgVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            ccgVar = queryLocalInterface instanceof pcg ? (pcg) queryLocalInterface : new ccg(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
        }
        T.recycle();
        return ccgVar;
    }

    public final yjh c0(oz7 oz7Var, d8g d8gVar, int i, int i2) {
        yjh f8hVar;
        Parcel R = R();
        pig.d(R, oz7Var);
        pig.d(R, d8gVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(yv7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = keh.b;
        if (readStrongBinder == null) {
            f8hVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            f8hVar = queryLocalInterface instanceof yjh ? (yjh) queryLocalInterface : new f8h(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return f8hVar;
    }

    public final yjh d0(oz7 oz7Var, oz7 oz7Var2, d8g d8gVar, int i, int i2) {
        yjh f8hVar;
        Parcel R = R();
        pig.d(R, oz7Var);
        pig.d(R, oz7Var2);
        pig.d(R, d8gVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(yv7.D5);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = keh.b;
        if (readStrongBinder == null) {
            f8hVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            f8hVar = queryLocalInterface instanceof yjh ? (yjh) queryLocalInterface : new f8h(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
        }
        T.recycle();
        return f8hVar;
    }
}
