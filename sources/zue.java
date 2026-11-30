// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class zue {
    public static final void a(ekc ekcVar, oo ooVar, c46 c46Var) {
        AutoCloseable autoCloseable;
        ooVar.getClass();
        c46Var.getClass();
        fkc fkcVar = ekcVar.a;
        synchronized (fkcVar.a) {
            autoCloseable = (AutoCloseable) fkcVar.b.get("androidx.lifecycle.savedstate.vm.tag");
        }
        yv9 yv9Var = (yv9) autoCloseable;
        if (yv9Var == null || yv9Var.c) {
            return;
        }
        yv9Var.a(ooVar, c46Var);
        b46 b46Var = ((m46) c46Var).b;
        if (b46Var == b46.b || b46Var.compareTo(b46.d) >= 0) {
            ooVar.g();
        } else {
            c46Var.a(new kc3(c46Var, ooVar, (byte) 1));
        }
    }
}
