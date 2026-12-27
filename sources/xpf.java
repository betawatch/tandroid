// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xpf extends ppf {
    public final mf9 a;

    public xpf(mf9 mf9Var) {
        this.a = mf9Var;
    }

    @Override // ppf
    public final Object a() {
        return this.a;
    }

    @Override // ppf
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xpf) {
            return this.a.equals(((xpf) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return qz6.n("Optional.of(", this.a.toString(), ")");
    }
}
