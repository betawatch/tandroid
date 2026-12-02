// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
