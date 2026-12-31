// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ywg implements Runnable {
    public final f2h a;
    public final l0h b;

    public ywg(f2h f2hVar, l0h l0hVar) {
        this.a = f2hVar;
        this.b = l0hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            l0h l0hVar = this.b;
            if (oxg.h.f(this.a, this, f2h.h(l0hVar))) {
                f2h.j(this.a);
            }
        }
    }
}
