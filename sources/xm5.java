// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xm5 extends ai0 {
    public final List d;
    public final long e;

    public xm5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // ws6
    public final long a() {
        b();
        return this.e + ((kn5) this.d.get((int) this.c)).e;
    }

    @Override // ws6
    public final long d() {
        b();
        kn5 kn5Var = (kn5) this.d.get((int) this.c);
        return this.e + kn5Var.e + kn5Var.c;
    }
}
