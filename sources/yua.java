// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yua extends yh0 {
    public final int F;
    public final ur4 G;
    public long H;
    public boolean I;

    public yua(q93 q93Var, w93 w93Var, ur4 ur4Var, int i, Object obj, long j, long j2, long j3, int i2, ur4 ur4Var2) {
        super(q93Var, w93Var, ur4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = ur4Var2;
    }

    @Override // jg6
    public final void a() {
        mab mabVar = this.r;
        jj2 jj2Var = this.y;
        jj2Var.getClass();
        int i = 0;
        for (v0a v0aVar : (v0a[]) jj2Var.c) {
            if (v0aVar.I != 0) {
                v0aVar.I = 0L;
                v0aVar.C = true;
            }
        }
        jac L = jj2Var.L(this.F);
        L.g(this.G);
        try {
            long open = mabVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            md3 md3Var = new md3(mabVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i == -1) {
                    L.a(this.h, 1, (int) j, 0, null);
                    pqe.a(mabVar);
                    this.I = true;
                    return;
                }
                this.H = j + i;
                i = L.f(md3Var, ConnectionsManager.DEFAULT_DATACENTER_ID, true);
            }
        } catch (Throwable th) {
            pqe.a(mabVar);
            throw th;
        }
    }

    @Override // bs6
    public final boolean d() {
        return this.I;
    }

    @Override // jg6
    public final void c() {
    }
}
