// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zh6 extends hr7 {
    public final zmd l;
    public ma6 m;
    public t41 n;

    public zh6(zmd zmdVar) {
        this.l = zmdVar;
        if (zmdVar.a == null) {
            zmdVar.a = this;
        } else {
            cub.b("There is already a listener registered");
            throw null;
        }
    }

    @Override // hr7
    public final void e() {
        zmd zmdVar = this.l;
        zmdVar.b = true;
        zmdVar.d = false;
        zmdVar.c = false;
        zmdVar.i.drainPermits();
        zmdVar.c();
    }

    @Override // hr7
    public final void f() {
        this.l.b = false;
    }

    @Override // hr7
    public final void h(p08 p08Var) {
        super.h(p08Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        ma6 ma6Var = this.m;
        t41 t41Var = this.n;
        if (ma6Var == null || t41Var == null) {
            return;
        }
        super.h(t41Var);
        d(ma6Var, t41Var);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        Class<?> cls = this.l.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
