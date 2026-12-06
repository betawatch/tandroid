// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class yjd {
    public static final zi6 a = new zi6("CastDynamiteModule", null);

    public static rkd a(Context context, re1 re1Var, upd updVar, HashMap hashMap) {
        rkd hkdVar;
        tkd b = b(context);
        px7 px7Var = new px7(context.getApplicationContext());
        Parcel R = b.R();
        ntd.d(R, px7Var);
        ntd.c(R, re1Var);
        ntd.d(R, updVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = nkd.b;
        if (readStrongBinder == null) {
            hkdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            hkdVar = queryLocalInterface instanceof rkd ? (rkd) queryLocalInterface : new hkd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return hkdVar;
    }

    public static tkd b(Context context) {
        try {
            IBinder b = dv3.c(context, dv3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof tkd ? (tkd) queryLocalInterface : new tkd(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (av3 e) {
            throw new vl7(e);
        }
    }
}
