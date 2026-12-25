// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vic extends rh3 {
    public Runnable F;
    public int G;
    public final /* synthetic */ gjc H;

    public vic(gjc gjcVar) {
        this.H = gjcVar;
    }

    @Override // rh3
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                cn.r(runnable);
                this.F = null;
            }
        }
    }

    @Override // rh3
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            cn.r(runnable);
            this.F = null;
        }
        uic uicVar = new uic(this, (byte) 0);
        this.F = uicVar;
        cn.g3(uicVar);
    }

    @Override // rh3, eo9
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            cn.r(runnable);
        }
        uic uicVar = new uic(this, (byte) 1);
        this.F = uicVar;
        cn.g3(uicVar);
    }

    @Override // rh3
    public final void z(vo9 vo9Var) {
        gjc gjcVar = this.H;
        djc djcVar = gjcVar.g1;
        if (djcVar == vo9Var.a) {
            djcVar.setTranslationX(0.0f);
            mic micVar = gjcVar.S;
            if (micVar != null) {
                micVar.J.clear();
            }
            djc djcVar2 = gjcVar.g1;
            if (k09.B(djcVar2)) {
                djcVar2.setTopicIcon(djcVar2.f5);
            }
            gjcVar.g1 = null;
        }
    }
}
