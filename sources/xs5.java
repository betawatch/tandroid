// default package

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xs5 extends mj0 {
    public final List d;
    public final long e;

    public xs5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // sz6
    public final long B() {
        a();
        return this.e + ((kt5) this.d.get((int) this.c)).e;
    }

    @Override // sz6
    public final long t0() {
        a();
        kt5 kt5Var = (kt5) this.d.get((int) this.c);
        return this.e + kt5Var.e + kt5Var.c;
    }
}
