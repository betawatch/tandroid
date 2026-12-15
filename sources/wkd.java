// default package

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class wkd implements et2, OnSuccessListener, OnFailureListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ wkd(we1 we1Var) {
        this.a = (byte) 3;
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 0:
                return new kn7((byte) 0);
            default:
                Set<zi9> H = mo2Var.H(zi9.class);
                aj9 aj9Var = new aj9();
                aj9Var.a = new HashMap();
                for (zi9 zi9Var : H) {
                    HashMap hashMap = (HashMap) aj9Var.a;
                    zi9Var.getClass();
                    hashMap.put(i83.class, zi9Var.a);
                }
                return aj9Var;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        lff.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public /* synthetic */ wkd(byte b) {
        this.a = b;
    }
}
