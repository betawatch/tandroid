// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xf9 extends hs5 {
    public static final xf9 r = new xf9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient xf9 n;

    public xf9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? dt5.o(i) : 0;
        Object h = dg9.h(objArr, i, o, 0);
        if (h instanceof Object[]) {
            throw ((us5) ((Object[]) h)[2]).a();
        }
        this.d = h;
        Object h2 = dg9.h(objArr, i, o, 1);
        if (h2 instanceof Object[]) {
            throw ((us5) ((Object[]) h2)[2]).a();
        }
        this.n = new xf9(h2, objArr, i, this);
    }

    @Override // vs5
    public final ag9 c() {
        boolean z = this.f;
        return new ag9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // vs5
    public final bg9 d() {
        boolean z = this.f;
        return new bg9(this, new cg9(z ? 1 : 0, this.h, this.e));
    }

    @Override // vs5, java.util.Map
    public final Object get(Object obj) {
        Object i = dg9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public xf9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public xf9(Object obj, Object[] objArr, int i, xf9 xf9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = xf9Var;
    }
}
