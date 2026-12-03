// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class w03 {
    public static final lhe c = new lhe();
    public final yy7 a;
    public final AtomicReference b = new AtomicReference(null);

    public w03(yy7 yy7Var) {
        this.a = yy7Var;
        yy7Var.a(new dv2(this, (byte) 3));
    }

    public final lhe a() {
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
