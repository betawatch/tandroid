// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class xxd implements u0e {
    public static final Object d = new Object();
    public static final c86 e = new c86(p2e.class, (byte) 3);
    public static final boolean f;
    public static final dff h;
    public volatile Object a;
    public volatile jxd b;
    public volatile rxd c;

    static {
        boolean z;
        dff pxdVar;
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
                pxdVar = new qxd();
            } catch (Error | Exception e2) {
                try {
                    pxdVar = new oxd();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    pxdVar = new pxd();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                pxdVar = new oxd();
            } catch (NoClassDefFoundError unused2) {
                pxdVar = new pxd();
            }
        }
        th = null;
        th2 = null;
        h = pxdVar;
        if (th != null) {
            c86 c86Var = e;
            Logger c = c86Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            c86Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(rxd rxdVar) {
        rxdVar.a = null;
        while (true) {
            rxd rxdVar2 = this.c;
            if (rxdVar2 != rxd.c) {
                rxd rxdVar3 = null;
                while (rxdVar2 != null) {
                    rxd rxdVar4 = rxdVar2.b;
                    if (rxdVar2.a != null) {
                        rxdVar3 = rxdVar2;
                    } else if (rxdVar3 != null) {
                        rxdVar3.b = rxdVar4;
                        if (rxdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, rxdVar2, rxdVar4)) {
                    }
                    rxdVar2 = rxdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
