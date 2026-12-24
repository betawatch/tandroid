// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class ypd {
    public static final ql6 a = new ql6("CastDynamiteModule", null);

    public static rqd a(Context context, ve1 ve1Var, vvd vvdVar, HashMap hashMap) {
        rqd hqdVar;
        tqd b = b(context);
        o08 o08Var = new o08(context.getApplicationContext());
        Parcel R = b.R();
        ozd.d(R, o08Var);
        ozd.c(R, ve1Var);
        ozd.d(R, vvdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = nqd.b;
        if (readStrongBinder == null) {
            hqdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            hqdVar = queryLocalInterface instanceof rqd ? (rqd) queryLocalInterface : new hqd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return hqdVar;
    }

    public static tqd b(Context context) {
        try {
            IBinder b = xv3.c(context, xv3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof tqd ? (tqd) queryLocalInterface : new tqd(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (uv3 e) {
            throw new to7(e);
        }
    }
}
