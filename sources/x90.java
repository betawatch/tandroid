// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class x90 extends iq2 {
    public final sb0 a;

    public x90(sb0 sb0Var) {
        hq2 hq2Var = hq2.a;
        this.a = sb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof iq2)) {
            return false;
        }
        if (!this.a.equals(((x90) ((iq2) obj)).a)) {
            return false;
        }
        Object obj2 = hq2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ hq2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + hq2.a + "}";
    }
}
