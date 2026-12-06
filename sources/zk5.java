// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zk5 extends th0 {
    public final List d;
    public final long e;

    public zk5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // xq6
    public final long a() {
        b();
        return this.e + ((ml5) this.d.get((int) this.c)).e;
    }

    @Override // xq6
    public final long h() {
        b();
        ml5 ml5Var = (ml5) this.d.get((int) this.c);
        return this.e + ml5Var.e + ml5Var.c;
    }
}
