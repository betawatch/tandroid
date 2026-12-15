// default package

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zm5 extends ai0 {
    public final List d;
    public final long e;

    public zm5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // ys6
    public final long a() {
        b();
        return this.e + ((mn5) this.d.get((int) this.c)).e;
    }

    @Override // ys6
    public final long d() {
        b();
        mn5 mn5Var = (mn5) this.d.get((int) this.c);
        return this.e + mn5Var.e + mn5Var.c;
    }
}
