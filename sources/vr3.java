// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vr3 extends xr3 implements n03, qz2 {
    public static final /* synthetic */ long n = cy.a.objectFieldOffset(vr3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final g03 d;
    public final rz2 e;
    public Object f;
    public final Object h;

    public vr3(g03 g03Var, rz2 rz2Var) {
        super(-1);
        this.d = g03Var;
        this.e = rz2Var;
        this.f = ohc.a;
        this.h = usd.b(rz2Var.getContext());
    }

    @Override // n03
    public final n03 getCallerFrame() {
        return this.e;
    }

    @Override // qz2
    public final d03 getContext() {
        return this.e.getContext();
    }

    @Override // xr3
    public final Object i() {
        Object obj = this.f;
        this.f = ohc.a;
        return obj;
    }

    @Override // qz2
    public final void resumeWith(Object obj) {
        Throwable a = zm9.a(obj);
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
        v74 a2 = d1c.a();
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
            Object c = usd.c(context2, this.h);
            try {
                rz2Var.resumeWith(obj);
                while (a2.i()) {
                }
            } finally {
                usd.a(context2, c);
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

    @Override // xr3
    public final qz2 d() {
        return this;
    }
}
