// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class z4b extends lj0 {
    public final int I;
    public final gx4 J;
    public long K;
    public boolean L;

    public z4b(kc3 kc3Var, qc3 qc3Var, gx4 gx4Var, int i, Object obj, long j, long j2, long j3, int i2, gx4 gx4Var2) {
        super(kc3Var, qc3Var, gx4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.I = i2;
        this.J = gx4Var2;
    }

    @Override // tn6
    public final void a() {
        rkb rkbVar = this.r;
        la7 la7Var = this.y;
        la7Var.getClass();
        int i = 0;
        for (aaa aaaVar : (aaa[]) la7Var.c) {
            if (aaaVar.I != 0) {
                aaaVar.I = 0L;
                aaaVar.C = true;
            }
        }
        llc R = la7Var.R(this.I);
        R.g(this.J);
        try {
            long open = rkbVar.open(this.b.b(this.K));
            if (open != -1) {
                open += this.K;
            }
            vg3 vg3Var = new vg3(rkbVar, this.K, open);
            while (true) {
                long j = this.K;
                if (i == -1) {
                    R.a(this.h, 1, (int) j, 0, null);
                    w4f.a(rkbVar);
                    this.L = true;
                    return;
                }
                this.K = j + i;
                i = R.f(vg3Var, ConnectionsManager.DEFAULT_DATACENTER_ID, true);
            }
        } catch (Throwable th) {
            w4f.a(rkbVar);
            throw th;
        }
    }

    @Override // rz6
    public final boolean c() {
        return this.L;
    }

    @Override // tn6
    public final void i() {
    }
}
