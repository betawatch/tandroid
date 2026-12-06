// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class y3 implements Runnable {
    public final uk9 a;
    public final lc6 b;

    public y3(uk9 uk9Var, lc6 lc6Var) {
        this.a = uk9Var;
        this.b = lc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            if (b4.f.b(this.a, this, b4.h(this.b))) {
                b4.e(this.a);
            }
        }
    }
}
