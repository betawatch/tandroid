// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class zwd implements xzd {
    public static final Object d = new Object();
    public static final q66 e = new q66(r1e.class, (byte) 3);
    public static final boolean f;
    public static final def h;
    public volatile Object a;
    public volatile lwd b;
    public volatile twd c;

    static {
        boolean z;
        def rwdVar;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        f = z;
        String property = System.getProperty("java.runtime.name", "");
        Throwable th3 = null;
        if (property == null || property.contains("Android")) {
            try {
                rwdVar = new swd();
            } catch (Error | Exception e2) {
                try {
                    rwdVar = new qwd();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    rwdVar = new rwd();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                rwdVar = new qwd();
            } catch (NoClassDefFoundError unused2) {
                rwdVar = new rwd();
            }
        }
        th = null;
        th2 = null;
        h = rwdVar;
        if (th != null) {
            q66 q66Var = e;
            Logger c = q66Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            q66Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(twd twdVar) {
        twdVar.a = null;
        while (true) {
            twd twdVar2 = this.c;
            if (twdVar2 != twd.c) {
                twd twdVar3 = null;
                while (twdVar2 != null) {
                    twd twdVar4 = twdVar2.b;
                    if (twdVar2.a != null) {
                        twdVar3 = twdVar2;
                    } else if (twdVar3 != null) {
                        twdVar3.b = twdVar4;
                        if (twdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, twdVar2, twdVar4)) {
                    }
                    twdVar2 = twdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
