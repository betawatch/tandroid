// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wr2 {
    public final Object a;
    public final cc1 b;
    public final vv4 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ wr2(Object obj, cc1 cc1Var, vv4 vv4Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : cc1Var, (i & 4) != 0 ? null : vv4Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static wr2 a(wr2 wr2Var, cc1 cc1Var, CancellationException cancellationException, int i) {
        Object obj = wr2Var.a;
        if ((i & 2) != 0) {
            cc1Var = wr2Var.b;
        }
        cc1 cc1Var2 = cc1Var;
        vv4 vv4Var = wr2Var.c;
        Object obj2 = wr2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = wr2Var.e;
        }
        return new wr2(obj, cc1Var2, vv4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wr2)) {
            return false;
        }
        wr2 wr2Var = (wr2) obj;
        return hx5.a(this.a, wr2Var.a) && hx5.a(this.b, wr2Var.b) && hx5.a(this.c, wr2Var.c) && hx5.a(this.d, wr2Var.d) && hx5.a(this.e, wr2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        cc1 cc1Var = this.b;
        int hashCode2 = (hashCode + (cc1Var == null ? 0 : cc1Var.hashCode())) * 31;
        vv4 vv4Var = this.c;
        int hashCode3 = (hashCode2 + (vv4Var == null ? 0 : vv4Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public wr2(Object obj, cc1 cc1Var, vv4 vv4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = cc1Var;
        this.c = vv4Var;
        this.d = obj2;
        this.e = th;
    }
}
