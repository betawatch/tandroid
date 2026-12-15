// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class zr3 extends wtb {
    public int c;

    public zr3(int i) {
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
        qpe.a(d().getContext(), new p03("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            qz2 d = d();
            d.getClass();
            xr3 xr3Var = (xr3) d;
            rz2 rz2Var = xr3Var.e;
            Object obj = xr3Var.h;
            d03 context = rz2Var.getContext();
            Object c = etd.c(context, obj);
            r16 r16Var = null;
            djc c2 = c != etd.a ? dpe.c(rz2Var, context, c) : null;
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
                        r16Var = (r16) context2.get(zl5.c);
                    }
                }
                if (r16Var != null && !r16Var.isActive()) {
                    CancellationException cancellationException = r16Var.getCancellationException();
                    c(cancellationException);
                    rz2Var.resumeWith(a9f.a(cancellationException));
                } else if (f != null) {
                    rz2Var.resumeWith(new an9(f));
                } else {
                    rz2Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    etd.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    etd.a(context, c);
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
