// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class yr5 extends bs5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ zr5 e;

    public /* synthetic */ yr5(zr5 zr5Var, byte b) {
        this.d = b;
        this.e = zr5Var;
    }

    @Override // jr5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.d;
        zr5 zr5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof cv7) {
                    cv7 cv7Var = (cv7) obj;
                    if (cv7Var.a() > 0) {
                        if (((ie9) zr5Var).e.b(cv7Var.a) == cv7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((ie9) zr5Var).contains(obj);
        }
    }

    @Override // bs5, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // jr5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // jr5
    public final boolean m() {
        switch (this.d) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final yec iterator() {
        return h().listIterator(0);
    }

    @Override // bs5
    public final pr5 r() {
        return new ns5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        zr5 zr5Var = this.e;
        switch (b) {
            case 0:
                ie9 ie9Var = (ie9) zr5Var;
                yr5 yr5Var = ie9Var.h;
                if (yr5Var == null) {
                    yr5Var = new yr5(ie9Var, (byte) 1);
                    ie9Var.h = yr5Var;
                }
                return yr5Var.size();
            default:
                return ((ie9) zr5Var).e.c;
        }
    }
}
