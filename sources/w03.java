// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class w03 {
    public static final aje c = new aje();
    public final g08 a;
    public final AtomicReference b = new AtomicReference(null);

    public w03(g08 g08Var) {
        this.a = g08Var;
        g08Var.a(new dv2(this, (byte) 3));
    }

    public final aje a() {
        w03 w03Var = (w03) this.b.get();
        return w03Var == null ? c : w03Var.a();
    }

    public final boolean b() {
        w03 w03Var = (w03) this.b.get();
        return w03Var != null && w03Var.b();
    }

    public final boolean c() {
        w03 w03Var = (w03) this.b.get();
        return w03Var != null && w03Var.c();
    }

    public final void d(String str, long j, mb0 mb0Var) {
        String i = a10.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new ot0((Object) str, j, (Object) mb0Var, (byte) 1));
    }
}
