// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
