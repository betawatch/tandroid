// default package

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class v4d implements u4d, mv2, OnSuccessListener, OnFailureListener {
    public static v4d b;
    public final /* synthetic */ byte a;

    public /* synthetic */ v4d(ng1 ng1Var) {
        this.a = (byte) 4;
    }

    public r4d a(Class cls) {
        return zff.a(cls);
    }

    @Override // u4d
    public r4d h(Class cls, f73 f73Var) {
        f73Var.getClass();
        return a(cls);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        btf.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    @Override // u4d
    public final r4d t(an2 an2Var, f73 f73Var) {
        f73Var.getClass();
        Class a = an2Var.a();
        a.getClass();
        return h(a, f73Var);
    }

    @Override // mv2
    public final Object w(rq2 rq2Var) {
        switch (this.a) {
            case 1:
                return new nu7();
            default:
                return new or9(rq2Var.H(nr9.class));
        }
    }

    public /* synthetic */ v4d(byte b2) {
        this.a = b2;
    }
}
