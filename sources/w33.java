// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class w33 {
    public static final h5g c = new h5g(16);
    public final t98 a;
    public final AtomicReference b = new AtomicReference(null);

    public w33(t98 t98Var) {
        this.a = t98Var;
        t98Var.a(new uq2(this, (byte) 4));
    }

    public final h5g a() {
        w33 w33Var = (w33) this.b.get();
        return w33Var == null ? c : w33Var.a();
    }

    public final boolean b() {
        w33 w33Var = (w33) this.b.get();
        return w33Var != null && w33Var.b();
    }

    public final boolean c() {
        w33 w33Var = (w33) this.b.get();
        return w33Var != null && w33Var.c();
    }

    public final void d(String str, long j, id0 id0Var) {
        String i = y50.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new lv0((Object) str, j, (Object) id0Var, (byte) 1));
    }
}
