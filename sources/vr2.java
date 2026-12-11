// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vr2 {
    public final Object a;
    public final cc1 b;
    public final tv4 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ vr2(Object obj, cc1 cc1Var, tv4 tv4Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : cc1Var, (i & 4) != 0 ? null : tv4Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static vr2 a(vr2 vr2Var, cc1 cc1Var, CancellationException cancellationException, int i) {
        Object obj = vr2Var.a;
        if ((i & 2) != 0) {
            cc1Var = vr2Var.b;
        }
        cc1 cc1Var2 = cc1Var;
        tv4 tv4Var = vr2Var.c;
        Object obj2 = vr2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = vr2Var.e;
        }
        return new vr2(obj, cc1Var2, tv4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vr2)) {
            return false;
        }
        vr2 vr2Var = (vr2) obj;
        return fx5.a(this.a, vr2Var.a) && fx5.a(this.b, vr2Var.b) && fx5.a(this.c, vr2Var.c) && fx5.a(this.d, vr2Var.d) && fx5.a(this.e, vr2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        cc1 cc1Var = this.b;
        int hashCode2 = (hashCode + (cc1Var == null ? 0 : cc1Var.hashCode())) * 31;
        tv4 tv4Var = this.c;
        int hashCode3 = (hashCode2 + (tv4Var == null ? 0 : tv4Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public vr2(Object obj, cc1 cc1Var, tv4 tv4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = cc1Var;
        this.c = tv4Var;
        this.d = obj2;
        this.e = th;
    }
}
