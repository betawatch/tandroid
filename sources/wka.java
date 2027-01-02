// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wka extends ii0 {
    public final int I;
    public final wo4 J;
    public long K;
    public boolean L;

    public wka(p63 p63Var, v63 v63Var, wo4 wo4Var, int i, Object obj, long j, long j2, long j3, int i2, wo4 wo4Var2) {
        super(p63Var, v63Var, wo4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.I = i2;
        this.J = wo4Var2;
    }

    @Override // xb6
    public final void a() {
        wza wzaVar = this.r;
        xy6 xy6Var = this.y;
        xy6Var.getClass();
        int i = 0;
        for (qs9 qs9Var : (qs9[]) xy6Var.c) {
            if (qs9Var.I != 0) {
                qs9Var.I = 0L;
                qs9Var.C = true;
            }
        }
        p8f V = xy6Var.V(this.I);
        V.g(this.J);
        try {
            long open = wzaVar.open(this.b.b(this.K));
            if (open != -1) {
                open += this.K;
            }
            ab3 ab3Var = new ab3(wzaVar, this.K, open);
            while (true) {
                long j = this.K;
                if (i == -1) {
                    V.a(this.h, 1, (int) j, 0, null);
                    gsh.a(wzaVar);
                    this.L = true;
                    return;
                }
                this.K = j + i;
                i = V.f(ab3Var, ConnectionsManager.DEFAULT_DATACENTER_ID, true);
            }
        } catch (Throwable th) {
            gsh.a(wzaVar);
            throw th;
        }
    }

    @Override // eo6
    public final boolean d() {
        return this.L;
    }

    @Override // xb6
    public final void b() {
    }
}
