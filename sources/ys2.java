// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ys2 extends a11 {
    public final y01 G;

    public ys2(int i, y01 y01Var) {
        super(i);
        this.G = y01Var;
        if (y01Var != y01.a) {
            if (i >= 1) {
                return;
            }
            p0b.a(me4.n(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + ab9.a(a11.class).b() + " instead").toString());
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
        xbc xbcVar = xbc.a;
        if (y01Var == y01Var2) {
            Object d = super.d(obj);
            return (!(d instanceof qj1) || (d instanceof pj1)) ? d : xbcVar;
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
                return xbcVar;
            }
            if (D == 1) {
                break;
            }
            if (D != 2) {
                if (D == 3) {
                    wtb.i("unexpected");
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
                hrc hrcVar = obj2 instanceof hrc ? (hrc) obj2 : null;
                if (hrcVar != null) {
                    hrcVar.a(sj1Var, i2 + i);
                }
                f((sj1Var.d * j2) + i2);
            }
        }
    }

    @Override // a11, z6a
    public final Object a(ix2 ix2Var, Object obj) {
        if (G(obj, true) instanceof pj1) {
            throw n();
        }
        return xbc.a;
    }

    @Override // a11, z6a
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override // a11
    public final boolean u() {
        return this.G == y01.b;
    }
}
