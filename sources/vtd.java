// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vtd extends ntd {
    public final f79 a;

    public vtd(f79 f79Var) {
        this.a = f79Var;
    }

    @Override // ntd
    public final Object a() {
        return this.a;
    }

    @Override // ntd
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vtd) {
            return this.a.equals(((vtd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return jo4.x("Optional.of(", this.a.toString(), ")");
    }
}
