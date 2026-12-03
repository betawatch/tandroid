// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
