// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class zye {
    public static final void a(onc oncVar, ap apVar, w66 w66Var) {
        AutoCloseable autoCloseable;
        apVar.getClass();
        w66Var.getClass();
        pnc pncVar = oncVar.a;
        synchronized (pncVar.a) {
            autoCloseable = (AutoCloseable) pncVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        yy9 yy9Var = (yy9) autoCloseable;
        if (yy9Var == null || yy9Var.c) {
            return;
        }
        yy9Var.a(apVar, w66Var);
        v66 v66Var = ((g76) w66Var).b;
        if (v66Var == v66.b || v66Var.compareTo(v66.d) >= 0) {
            apVar.g();
        } else {
            w66Var.a(new ae3(w66Var, apVar, (byte) 1));
        }
    }
}
