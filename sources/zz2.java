// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class zz2 {
    public final yz2 a;
    public long b;
    public boolean c;
    public final ce2 d = new ce2(this, (byte) 19);

    public zz2(yz2 yz2Var) {
        this.a = yz2Var;
    }

    public final void a(long j) {
        if (this.c && this.b == j) {
            return;
        }
        this.b = j;
        if (j <= 0) {
            b();
            return;
        }
        this.c = true;
        ce2 ce2Var = this.d;
        pl.r(ce2Var);
        pl.f3(ce2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        pl.r(this.d);
    }
}
