// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class wv3 extends e4c {
    public int c;

    public wv3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract x13 d();

    public Throwable f(Object obj) {
        ru2 ru2Var = obj instanceof ru2 ? (ru2) obj : null;
        if (ru2Var != null) {
            return ru2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        q3f.a(d().getContext(), new w23("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            x13 d = d();
            d.getClass();
            uv3 uv3Var = (uv3) d;
            y13 y13Var = uv3Var.e;
            Object obj = uv3Var.h;
            k23 context = y13Var.getContext();
            Object c = g6e.c(context, obj);
            h86 h86Var = null;
            euc c2 = c != g6e.a ? z2f.c(y13Var, context, c) : null;
            try {
                k23 context2 = y13Var.getContext();
                Object i = i();
                Throwable f = f(i);
                if (f == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        h86Var = (h86) context2.get(nu7.b);
                    }
                }
                if (h86Var != null && !h86Var.isActive()) {
                    CancellationException cancellationException = h86Var.getCancellationException();
                    c(cancellationException);
                    y13Var.resumeWith(jmf.a(cancellationException));
                } else if (f != null) {
                    y13Var.resumeWith(new tv9(f));
                } else {
                    y13Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    g6e.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    g6e.a(context, c);
                }
                throw th;
            }
        } catch (Throwable th2) {
            h(th2);
        }
    }

    public void c(CancellationException cancellationException) {
    }

    public Object g(Object obj) {
        return obj;
    }
}
