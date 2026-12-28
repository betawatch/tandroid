// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class yk {
    public final /* synthetic */ zk a;

    public /* synthetic */ yk(zk zkVar) {
        this.a = zkVar;
    }

    public final void a(jp2 jp2Var) {
        zk zkVar = this.a;
        synchronized (zkVar) {
            ((ArrayList) zkVar.b).add(jp2Var);
            Object obj = zkVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
