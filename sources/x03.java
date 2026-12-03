// default package

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class x03 {
    public static final khe c = new khe();
    public final yy7 a;
    public final AtomicReference b = new AtomicReference(null);

    public x03(yy7 yy7Var) {
        this.a = yy7Var;
        yy7Var.a(new ev2(this, (byte) 3));
    }

    public final khe a() {
        x03 x03Var = (x03) this.b.get();
        return x03Var == null ? c : x03Var.a();
    }

    public final boolean b() {
        x03 x03Var = (x03) this.b.get();
        return x03Var != null && x03Var.b();
    }

    public final boolean c() {
        x03 x03Var = (x03) this.b.get();
        return x03Var != null && x03Var.c();
    }

    public final void d(String str, long j, mb0 mb0Var) {
        String i = a10.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new ot0((Object) str, j, (Object) mb0Var, (byte) 1));
    }
}
