// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zs2 extends a11 {
    public final y01 G;

    public zs2(int i, y01 y01Var) {
        super(i);
        this.G = y01Var;
        if (y01Var != y01.a) {
            if (i >= 1) {
                return;
            }
            qja.h(se4.o(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + hc9.a(a11.class).b() + " instead").toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Object obj, boolean z) {
        y01 y01Var = this.G;
        y01 y01Var2 = y01.c;
        edc edcVar = edc.a;
        if (y01Var == y01Var2) {
            Object d = super.d(obj);
            return (!(d instanceof qj1) || (d instanceof pj1)) ? d : edcVar;
        }
        Object obj2 = c11.d;
        sj1 sj1Var = (sj1) ex.a.getObjectVolatile(this, a11.E);
        while (true) {
            long andIncrement = a11.b.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean r = r(andIncrement, false);
            int i = c11.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (sj1Var.d != j3) {
                sj1 i3 = i(j3, sj1Var);
                if (i3 != null) {
                    sj1Var = i3;
                } else if (r) {
                    return new pj1(n());
                }
            }
            int D = D(sj1Var, i2, obj, j, obj2, r);
            if (D == 0) {
                sj1Var.b();
                return edcVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    llb.g("unexpected");
                    return null;
                }
                if (D == 4) {
                    if (j < m()) {
                        sj1Var.b();
                    }
                    return new pj1(n());
                }
                if (D == 5) {
                    sj1Var.b();
                }
            } else {
                if (r) {
                    sj1Var.i();
                    return new pj1(n());
                }
                rsc rscVar = obj2 instanceof rsc ? (rsc) obj2 : null;
                if (rscVar != null) {
                    rscVar.a(sj1Var, i2 + i);
                }
                f((sj1Var.d * j2) + i2);
            }
        }
    }

    @Override // a11, g8a
    public final Object a(kx2 kx2Var, Object obj) {
        if (G(obj, true) instanceof pj1) {
            throw n();
        }
        return edc.a;
    }

    @Override // a11, g8a
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // a11
    public final boolean u() {
        return this.G == y01.b;
    }
}
