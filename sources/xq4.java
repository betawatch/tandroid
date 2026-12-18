// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xq4 {
    public final aq4 a;
    public final gsa b;

    public xq4(aq4 aq4Var, gsa gsaVar, i13 i13Var, esa esaVar) {
        aq4Var.getClass();
        gsaVar.getClass();
        i13Var.getClass();
        esaVar.getClass();
        this.a = aq4Var;
        this.b = gsaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        aq4Var.a();
        Context applicationContext = aq4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(esaVar);
            lge.b(h1f.a(i13Var), new wq4(this, esaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
