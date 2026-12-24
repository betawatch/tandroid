// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class z23 {
    public final y23 a;
    public long b;
    public boolean c;
    public final mg2 d = new mg2(this, (byte) 20);

    public z23(y23 y23Var) {
        this.a = y23Var;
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
        mg2 mg2Var = this.d;
        cn.r(mg2Var);
        cn.h3(mg2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        cn.r(this.d);
    }
}
