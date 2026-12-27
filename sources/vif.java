// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class vif {
    public static final lr6 a = new lr6("CastDynamiteModule", null);

    public static ojf a(Context context, kg1 kg1Var, oof oofVar, HashMap hashMap) {
        ojf ejfVar;
        qjf b = b(context);
        v68 v68Var = new v68(context.getApplicationContext());
        Parcel R = b.R();
        hsf.d(R, v68Var);
        hsf.c(R, kg1Var);
        hsf.d(R, oofVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = kjf.b;
        if (readStrongBinder == null) {
            ejfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            ejfVar = queryLocalInterface instanceof ojf ? (ojf) queryLocalInterface : new ejf(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
        }
        T.recycle();
        return ejfVar;
    }

    public static qjf b(Context context) {
        try {
            IBinder b = lz3.c(context, lz3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return queryLocalInterface instanceof qjf ? (qjf) queryLocalInterface : new qjf(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (iz3 e) {
            throw new qu7(e);
        }
    }
}
