// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yjg extends pjg {
    public final f89 a;

    public yjg(f89 f89Var) {
        this.a = f89Var;
    }

    @Override // pjg
    public final Object a() {
        return this.a;
    }

    @Override // pjg
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yjg) {
            return this.a.equals(((yjg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return zt6.o("Optional.of(", this.a.toString(), ")");
    }
}
