// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w1e extends kh3 {
    public Runnable F;
    public int G;
    public final /* synthetic */ h2e H;

    public w1e(h2e h2eVar) {
        this.H = h2eVar;
    }

    @Override // kh3
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                an.r(runnable);
                this.F = null;
            }
        }
    }

    @Override // kh3
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            an.r(runnable);
            this.F = null;
        }
        v1e v1eVar = new v1e(this, (byte) 0);
        this.F = v1eVar;
        an.h3(v1eVar);
    }

    @Override // kh3, zn9
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            an.r(runnable);
        }
        v1e v1eVar = new v1e(this, (byte) 1);
        this.F = v1eVar;
        an.h3(v1eVar);
    }

    @Override // kh3
    public final void z(qo9 qo9Var) {
        h2e h2eVar = this.H;
        e2e e2eVar = h2eVar.g1;
        if (e2eVar == qo9Var.a) {
            e2eVar.setTranslationX(0.0f);
            n1e n1eVar = h2eVar.S;
            if (n1eVar != null) {
                n1eVar.J.clear();
            }
            e2e e2eVar2 = h2eVar.g1;
            if (g09.B(e2eVar2)) {
                e2eVar2.setTopicIcon(e2eVar2.g5);
            }
            h2eVar.g1 = null;
        }
    }
}
