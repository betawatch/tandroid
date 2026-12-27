// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zr4 {
    public final CountDownLatch a;
    public i33 b = null;

    public zr4(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zr4)) {
            return false;
        }
        zr4 zr4Var = (zr4) obj;
        return this.a.equals(zr4Var.a) && g46.a(this.b, zr4Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        i33 i33Var = this.b;
        return hashCode + (i33Var == null ? 0 : i33Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
