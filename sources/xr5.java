// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class xr5 extends as5 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ yr5 e;

    public /* synthetic */ xr5(yr5 yr5Var, byte b) {
        this.d = b;
        this.e = yr5Var;
    }

    @Override // ir5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.d;
        yr5 yr5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof dv7) {
                    dv7 dv7Var = (dv7) obj;
                    if (dv7Var.a() > 0) {
                        if (((je9) yr5Var).e.b(dv7Var.a) == dv7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((je9) yr5Var).contains(obj);
        }
    }

    @Override // as5, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // ir5
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override // ir5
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
    public final afc iterator() {
        return h().listIterator(0);
    }

    @Override // as5
    public final or5 r() {
        return new ms5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.d;
        yr5 yr5Var = this.e;
        switch (b) {
            case 0:
                je9 je9Var = (je9) yr5Var;
                xr5 xr5Var = je9Var.h;
                if (xr5Var == null) {
                    xr5Var = new xr5(je9Var, (byte) 1);
                    je9Var.h = xr5Var;
                }
                return xr5Var.size();
            default:
                return ((je9) yr5Var).e.c;
        }
    }
}
