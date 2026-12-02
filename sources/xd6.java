// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class xd6 extends cn7 {
    public final fed l;
    public k66 m;
    public z31 n;

    public xd6(fed fedVar) {
        this.l = fedVar;
        if (fedVar.a == null) {
            fedVar.a = this;
        } else {
            rmb.g("There is already a listener registered");
            throw null;
        }
    }

    @Override // cn7
    public final void e() {
        fed fedVar = this.l;
        fedVar.b = true;
        fedVar.d = false;
        fedVar.c = false;
        fedVar.i.drainPermits();
        fedVar.c();
    }

    @Override // cn7
    public final void f() {
        this.l.b = false;
    }

    @Override // cn7
    public final void h(kv7 kv7Var) {
        super.h(kv7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        k66 k66Var = this.m;
        z31 z31Var = this.n;
        if (k66Var == null || z31Var == null) {
            return;
        }
        super.h(z31Var);
        d(k66Var, z31Var);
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
