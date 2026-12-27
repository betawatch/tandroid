// default package

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vr4 {
    public final yq4 a;
    public final rta b;

    public vr4(yq4 yq4Var, rta rtaVar, c23 c23Var, pta ptaVar) {
        yq4Var.getClass();
        rtaVar.getClass();
        c23Var.getClass();
        ptaVar.getClass();
        this.a = yq4Var;
        this.b = rtaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        yq4Var.a();
        Context applicationContext = yq4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(ptaVar);
            i2g.b(fng.a(c23Var), new ur4(this, ptaVar, null, (byte) 0));
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
