// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class y3 implements Runnable {
    public final mo9 a;
    public final cf6 b;

    public y3(mo9 mo9Var, cf6 cf6Var) {
        this.a = mo9Var;
        this.b = cf6Var;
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
