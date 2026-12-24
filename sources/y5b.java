// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class y5b extends lj0 {
    public final int I;
    public final ix4 J;
    public long K;
    public boolean L;

    public y5b(mc3 mc3Var, sc3 sc3Var, ix4 ix4Var, int i, Object obj, long j, long j2, long j3, int i2, ix4 ix4Var2) {
        super(mc3Var, sc3Var, ix4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.I = i2;
        this.J = ix4Var2;
    }

    @Override // wn6
    public final void a() {
        qlb qlbVar = this.r;
        ab7 ab7Var = this.y;
        ab7Var.getClass();
        int i = 0;
        for (aba abaVar : (aba[]) ab7Var.c) {
            if (abaVar.I != 0) {
                abaVar.I = 0L;
                abaVar.C = true;
            }
        }
        vmc R = ab7Var.R(this.I);
        R.g(this.J);
        try {
            long open = qlbVar.open(this.b.b(this.K));
            if (open != -1) {
                open += this.K;
            }
            xg3 xg3Var = new xg3(qlbVar, this.K, open);
            while (true) {
                long j = this.K;
                if (i == -1) {
                    R.a(this.h, 1, (int) j, 0, null);
                    b6f.a(qlbVar);
                    this.L = true;
                    return;
                }
                this.K = j + i;
                i = R.f(xg3Var, ConnectionsManager.DEFAULT_DATACENTER_ID, true);
            }
        } catch (Throwable th) {
            b6f.a(qlbVar);
            throw th;
        }
    }

    @Override // g07
    public final boolean c() {
        return this.L;
    }

    @Override // wn6
    public final void i() {
    }
}
