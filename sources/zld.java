// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zld extends rld {
    public final m09 a;

    public zld(m09 m09Var) {
        this.a = m09Var;
    }

    @Override // rld
    public final Object a() {
        return this.a;
    }

    @Override // rld
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zld) {
            return this.a.equals(((zld) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return te4.y("Optional.of(", this.a.toString(), ")");
    }
}
