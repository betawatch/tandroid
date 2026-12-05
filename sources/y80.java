// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class y80 extends sr2 {
    public final ta0 a;

    public y80(ta0 ta0Var) {
        rr2 rr2Var = rr2.a;
        this.a = ta0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sr2)) {
            return false;
        }
        if (!this.a.equals(((y80) ((sr2) obj)).a)) {
            return false;
        }
        Object obj2 = rr2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ rr2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + rr2.a + "}";
    }
}
