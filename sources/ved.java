// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class ved {
    public static final hg6 a = new hg6("CastDynamiteModule", null);

    public static ofd a(Context context, me1 me1Var, qkd qkdVar, HashMap hashMap) {
        ofd efdVar;
        qfd b = b(context);
        gt7 gt7Var = new gt7(context.getApplicationContext());
        Parcel R = b.R();
        jod.d(R, gt7Var);
        jod.c(R, me1Var);
        jod.d(R, qkdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = kfd.b;
        if (readStrongBinder == null) {
            efdVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            efdVar = queryLocalInterface instanceof ofd ? (ofd) queryLocalInterface : new efd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return efdVar;
    }

    public static qfd b(Context context) {
        try {
            IBinder b = eu3.c(context, eu3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof qfd ? (qfd) queryLocalInterface : new qfd(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (bu3 e) {
            throw new dj7(e);
        }
    }
}
