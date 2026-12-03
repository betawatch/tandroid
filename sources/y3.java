// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class y3 implements Runnable {
    public final dj9 a;
    public final vb6 b;

    public y3(dj9 dj9Var, vb6 vb6Var) {
        this.a = dj9Var;
        this.b = vb6Var;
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
