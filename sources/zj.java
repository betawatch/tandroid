// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class zj {
    public final /* synthetic */ ak a;

    public final void a(dw2 dw2Var) {
        ak akVar = this.a;
        synchronized (akVar) {
            ((ArrayList) akVar.b).add(dw2Var);
            Object obj = akVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
