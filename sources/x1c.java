// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x1c extends ic3 {
    public Runnable F;
    public int G;
    public final /* synthetic */ k2c H;

    public x1c(k2c k2cVar) {
        this.H = k2cVar;
    }

    @Override // ic3
    public final void F() {
        if (this.G == -1) {
            this.G = this.H.getNotificationCenter().p(null, this.G, false);
            Runnable runnable = this.F;
            if (runnable != null) {
                gl.r(runnable);
                this.F = null;
            }
        }
    }

    @Override // ic3
    public final void N() {
        Runnable runnable = this.F;
        if (runnable != null) {
            gl.r(runnable);
            this.F = null;
        }
        w1c w1cVar = new w1c(this, (byte) 0);
        this.F = w1cVar;
        gl.d3(w1cVar);
    }

    @Override // ic3, w99
    public final void g() {
        super.g();
        Runnable runnable = this.F;
        if (runnable != null) {
            gl.r(runnable);
        }
        w1c w1cVar = new w1c(this, (byte) 1);
        this.F = w1cVar;
        gl.d3(w1cVar);
    }

    @Override // ic3
    public final void z(na9 na9Var) {
        k2c k2cVar = this.H;
        g2c g2cVar = k2cVar.d1;
        if (g2cVar == na9Var.a) {
            g2cVar.setTranslationX(0.0f);
            o1c o1cVar = k2cVar.P;
            if (o1cVar != null) {
                o1cVar.G.clear();
            }
            g2c g2cVar2 = k2cVar.d1;
            if (km8.A(g2cVar2)) {
                g2cVar2.setTopicIcon(g2cVar2.d5);
            }
            k2cVar.d1 = null;
        }
    }
}
