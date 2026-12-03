// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class w03 {
    public static final khe c = new khe();
    public final xy7 a;
    public final AtomicReference b = new AtomicReference(null);

    public w03(xy7 xy7Var) {
        this.a = xy7Var;
        xy7Var.a(new dv2(this, (byte) 3));
    }

    public final khe a() {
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

    public final void d(String str, long j, lb0 lb0Var) {
        String i = z00.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new nt0((Object) str, j, (Object) lb0Var, (byte) 1));
    }
}
