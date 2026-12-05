// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zqd extends rqd {
    public final q49 a;

    public zqd(q49 q49Var) {
        this.a = q49Var;
    }

    @Override // rqd
    public final Object a() {
        return this.a;
    }

    @Override // rqd
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zqd) {
            return this.a.equals(((zqd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return wx6.o("Optional.of(", this.a.toString(), ")");
    }
}
