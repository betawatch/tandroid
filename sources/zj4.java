// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zj4 {
    public final CountDownLatch a;
    public by2 b = null;

    public zj4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zj4)) {
            return false;
        }
        zj4 zj4Var = (zj4) obj;
        return this.a.equals(zj4Var.a) && mt5.a(this.b, zj4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        by2 by2Var = this.b;
        return hashCode + (by2Var == null ? 0 : by2Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
