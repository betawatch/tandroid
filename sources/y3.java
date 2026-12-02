// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
