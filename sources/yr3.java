// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class yr3 extends as3 implements n03, qz2 {
    public static final /* synthetic */ long n = cy.a.objectFieldOffset(yr3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final g03 d;
    public final rz2 e;
    public Object f;
    public final Object h;

    public yr3(g03 g03Var, rz2 rz2Var) {
        super(-1);
        this.d = g03Var;
        this.e = rz2Var;
        this.f = zhc.a;
        this.h = itd.b(rz2Var.getContext());
    }

    @Override // n03
    public final n03 getCallerFrame() {
        return this.e;
    }

    @Override // qz2
    public final d03 getContext() {
        return this.e.getContext();
    }

    @Override // as3
    public final Object i() {
        Object obj = this.f;
        this.f = zhc.a;
        return obj;
    }

    @Override // qz2
    public final void resumeWith(Object obj) {
        Throwable a = fn9.a(obj);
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
        y74 a2 = o1c.a();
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
            Object c = itd.c(context2, this.h);
            try {
                rz2Var.resumeWith(obj);
                while (a2.i()) {
                }
            } finally {
                itd.a(context2, c);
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

    @Override // as3
    public final qz2 d() {
        return this;
    }
}
