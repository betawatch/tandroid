// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xr3 extends zr3 implements n03, qz2 {
    public static final /* synthetic */ long n = cy.a.objectFieldOffset(xr3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final g03 d;
    public final rz2 e;
    public Object f;
    public final Object h;

    public xr3(g03 g03Var, rz2 rz2Var) {
        super(-1);
        this.d = g03Var;
        this.e = rz2Var;
        this.f = vhc.a;
        this.h = etd.b(rz2Var.getContext());
    }

    @Override // n03
    public final n03 getCallerFrame() {
        return this.e;
    }

    @Override // qz2
    public final d03 getContext() {
        return this.e.getContext();
    }

    @Override // zr3
    public final Object i() {
        Object obj = this.f;
        this.f = vhc.a;
        return obj;
    }

    @Override // qz2
    public final void resumeWith(Object obj) {
        Throwable a = cn9.a(obj);
        Object js2Var = a == null ? obj : new js2(a, false);
        rz2 rz2Var = this.e;
        d03 context = rz2Var.getContext();
        g03 g03Var = this.d;
        if (g03Var.d(context)) {
            this.f = js2Var;
            this.c = 0;
            g03Var.c(rz2Var.getContext(), this);
            return;
        }
        x74 a2 = k1c.a();
        if (a2.c >= 4294967296L) {
            this.f = js2Var;
            this.c = 0;
            kt ktVar = a2.e;
            if (ktVar == null) {
                ktVar = new kt();
                a2.e = ktVar;
            }
            ktVar.addLast(this);
            return;
        }
        a2.g(true);
        try {
            d03 context2 = rz2Var.getContext();
            Object c = etd.c(context2, this.h);
            try {
                rz2Var.resumeWith(obj);
                while (a2.i()) {
                }
            } finally {
                etd.a(context2, c);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + gc3.d(this.e) + ']';
    }

    @Override // zr3
    public final qz2 d() {
        return this;
    }
}
