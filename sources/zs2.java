// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zs2 extends h21 {
    public final f21 J;

    public zs2(int i, f21 f21Var) {
        super(i);
        this.J = f21Var;
        if (f21Var != f21.a) {
            if (i >= 1) {
                return;
            }
            qba.n(of4.q(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + fd9.a(h21.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        f21 f21Var = this.J;
        f21 f21Var2 = f21.c;
        fgf fgfVar = fgf.a;
        if (f21Var == f21Var2) {
            Object d = super.d(obj);
            return (!(d instanceof lk1) || (d instanceof kk1)) ? d : fgfVar;
        }
        Object obj2 = j21.d;
        nk1 nk1Var = (nk1) jy.a.getObjectVolatile(this, h21.H);
        while (true) {
            long andIncrement = h21.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = j21.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (nk1Var.d != j3) {
                nk1 i3 = i(j3, nk1Var);
                if (i3 != null) {
                    nk1Var = i3;
                } else if (r) {
                    return new kk1(n());
                }
            }
            int D = D(nk1Var, i2, obj, j, obj2, r);
            if (D == 0) {
                nk1Var.b();
                return fgfVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    une.b("unexpected");
                    return null;
                }
                if (D == 4) {
                    if (j < m()) {
                        nk1Var.b();
                    }
                    return new kk1(n());
                }
                if (D == 5) {
                    nk1Var.b();
                }
            } else {
                if (r) {
                    nk1Var.i();
                    return new kk1(n());
                }
                qxf qxfVar = obj2 instanceof qxf ? (qxf) obj2 : null;
                if (qxfVar != null) {
                    qxfVar.a(nk1Var, i2 + i);
                }
                f((nk1Var.d * j2) + i2);
            }
        }
    }

    @Override // h21, j8a
    public final Object a(hx2 hx2Var, Object obj) {
        if (G(obj, true) instanceof kk1) {
            throw n();
        }
        return fgf.a;
    }

    @Override // h21, j8a
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // h21
    public final boolean u() {
        return this.J == f21.b;
    }
}
