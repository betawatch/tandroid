// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class wzd implements u2e {
    public static final Object d = new Object();
    public static final b96 e = new b96(o4e.class, (byte) 3);
    public static final boolean f;
    public static final chf h;
    public volatile Object a;
    public volatile izd b;
    public volatile qzd c;

    static {
        boolean z;
        chf ozdVar;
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
                ozdVar = new pzd();
            } catch (Error | Exception e2) {
                try {
                    ozdVar = new nzd();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    ozdVar = new ozd();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                ozdVar = new nzd();
            } catch (NoClassDefFoundError unused2) {
                ozdVar = new ozd();
            }
        }
        th = null;
        th2 = null;
        h = ozdVar;
        if (th != null) {
            b96 b96Var = e;
            Logger c = b96Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            b96Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(qzd qzdVar) {
        qzdVar.a = null;
        while (true) {
            qzd qzdVar2 = this.c;
            if (qzdVar2 != qzd.c) {
                qzd qzdVar3 = null;
                while (qzdVar2 != null) {
                    qzd qzdVar4 = qzdVar2.b;
                    if (qzdVar2.a != null) {
                        qzdVar3 = qzdVar2;
                    } else if (qzdVar3 != null) {
                        qzdVar3.b = qzdVar4;
                        if (qzdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, qzdVar2, qzdVar4)) {
                    }
                    qzdVar2 = qzdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
