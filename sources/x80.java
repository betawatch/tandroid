// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class x80 extends rr2 {
    public final sa0 a;

    public x80(sa0 sa0Var) {
        qr2 qr2Var = qr2.a;
        this.a = sa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rr2)) {
            return false;
        }
        if (!this.a.equals(((x80) ((rr2) obj)).a)) {
            return false;
        }
        Object obj2 = qr2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ qr2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + qr2.a + "}";
    }
}
