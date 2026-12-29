// default package

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class yk {
    public final /* synthetic */ zk a;

    public /* synthetic */ yk(zk zkVar) {
        this.a = zkVar;
    }

    public final void a(kp2 kp2Var) {
        zk zkVar = this.a;
        synchronized (zkVar) {
            ((ArrayList) zkVar.b).add(kp2Var);
            Object obj = zkVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
