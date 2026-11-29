// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vt2 extends z11 {
    public final x11 G;

    public vt2(int i, x11 x11Var) {
        super(i);
        this.G = x11Var;
        if (x11Var != x11.a) {
            if (i >= 1) {
                return;
            }
            vpa.c(te4.n(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + kb9.a(z11.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        x11 x11Var = this.G;
        x11 x11Var2 = x11.c;
        icc iccVar = icc.a;
        if (x11Var == x11Var2) {
            Object d = super.d(obj);
            return (!(d instanceof ok1) || (d instanceof nk1)) ? d : iccVar;
        }
        Object obj2 = b21.d;
        qk1 qk1Var = (qk1) fy.a.getObjectVolatile(this, z11.E);
        while (true) {
            long andIncrement = z11.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = b21.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (qk1Var.d != j3) {
                qk1 i3 = i(j3, qk1Var);
                if (i3 != null) {
                    qk1Var = i3;
                } else if (r) {
                    return new nk1(n());
                }
            }
            int D = D(qk1Var, i2, obj, j, obj2, r);
            if (D == 0) {
                qk1Var.b();
                return iccVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    okb.g("unexpected");
                    return null;
                }
                if (D == 4) {
                    if (j < m()) {
                        qk1Var.b();
                    }
                    return new nk1(n());
                }
                if (D == 5) {
                    qk1Var.b();
                }
            } else {
                if (r) {
                    qk1Var.i();
                    return new nk1(n());
                }
                rrc rrcVar = obj2 instanceof rrc ? (rrc) obj2 : null;
                if (rrcVar != null) {
                    rrcVar.a(qk1Var, i2 + i);
                }
                f((qk1Var.d * j2) + i2);
            }
        }
    }

    @Override // z11, g7a
    public final Object a(fy2 fy2Var, Object obj) {
        if (G(obj, true) instanceof nk1) {
            throw n();
        }
        return icc.a;
    }

    @Override // z11, g7a
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // z11
    public final boolean u() {
        return this.G == x11.b;
    }
}
