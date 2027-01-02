// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w90 extends mp2 {
    public final rb0 a;

    public w90(rb0 rb0Var) {
        lp2 lp2Var = lp2.a;
        this.a = rb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mp2)) {
            return false;
        }
        if (!this.a.equals(((w90) ((mp2) obj)).a)) {
            return false;
        }
        Object obj2 = lp2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ lp2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + lp2.a + "}";
    }
}
