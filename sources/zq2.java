// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zq2 {
    public final Object a;
    public final fb1 b;
    public final ju4 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ zq2(Object obj, fb1 fb1Var, ju4 ju4Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : fb1Var, (i & 4) != 0 ? null : ju4Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static zq2 a(zq2 zq2Var, fb1 fb1Var, CancellationException cancellationException, int i) {
        Object obj = zq2Var.a;
        if ((i & 2) != 0) {
            fb1Var = zq2Var.b;
        }
        fb1 fb1Var2 = fb1Var;
        ju4 ju4Var = zq2Var.c;
        Object obj2 = zq2Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = zq2Var.e;
        }
        return new zq2(obj, fb1Var2, ju4Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zq2)) {
            return false;
        }
        zq2 zq2Var = (zq2) obj;
        return vu5.a(this.a, zq2Var.a) && vu5.a(this.b, zq2Var.b) && vu5.a(this.c, zq2Var.c) && vu5.a(this.d, zq2Var.d) && vu5.a(this.e, zq2Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        fb1 fb1Var = this.b;
        int hashCode2 = (hashCode + (fb1Var == null ? 0 : fb1Var.hashCode())) * 31;
        ju4 ju4Var = this.c;
        int hashCode3 = (hashCode2 + (ju4Var == null ? 0 : ju4Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public zq2(Object obj, fb1 fb1Var, ju4 ju4Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = fb1Var;
        this.c = ju4Var;
        this.d = obj2;
        this.e = th;
    }
}
