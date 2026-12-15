// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class xr3 extends ptb {
    public int c;

    public xr3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract qz2 d();

    public Throwable f(Object obj) {
        js2 js2Var = obj instanceof js2 ? (js2) obj : null;
        if (js2Var != null) {
            return js2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        gpe.a(d().getContext(), new p03("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            qz2 d = d();
            d.getClass();
            vr3 vr3Var = (vr3) d;
            rz2 rz2Var = vr3Var.e;
            Object obj = vr3Var.h;
            d03 context = rz2Var.getContext();
            Object c = usd.c(context, obj);
            p16 p16Var = null;
            wic c2 = c != usd.a ? toe.c(rz2Var, context, c) : null;
            try {
                d03 context2 = rz2Var.getContext();
                Object i = i();
                Throwable f = f(i);
                if (f == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        p16Var = (p16) context2.get(xl5.c);
                    }
                }
                if (p16Var != null && !p16Var.isActive()) {
                    CancellationException cancellationException = p16Var.getCancellationException();
                    c(cancellationException);
                    rz2Var.resumeWith(q8f.a(cancellationException));
                } else if (f != null) {
                    rz2Var.resumeWith(new xm9(f));
                } else {
                    rz2Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    usd.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    usd.a(context, c);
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
