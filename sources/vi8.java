// default package

import android.os.Handler;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vi8 implements p8f {
    public final qs9 a;
    public final nf3 b = new nf3((byte) 12, false);
    public final vg7 c = new vg7();
    public long d = -9223372036854775807L;
    public final /* synthetic */ wi8 e;

    public vi8(wi8 wi8Var, qg2 qg2Var) {
        this.e = wi8Var;
        this.a = new qs9(qg2Var, null, null);
    }

    @Override // p8f
    public final void a(long j, int i, int i2, int i3, o8f o8fVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, o8fVar);
        while (this.a.A(false)) {
            vg7 vg7Var = this.c;
            vg7Var.clear();
            if (this.a.F(this.b, vg7Var, 0, false) == -4) {
                vg7Var.d();
            } else {
                vg7Var = null;
            }
            if (vg7Var != null) {
                long j4 = vg7Var.e;
                tg7 a = this.e.c.a(vg7Var);
                if (a != null) {
                    t44 t44Var = (t44) a.a[0];
                    String str = t44Var.a;
                    String str2 = t44Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = ojf.a0(ojf.t(t44Var.e));
                        } catch (u18 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            ui8 ui8Var = new ui8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, ui8Var));
                        }
                    }
                }
            }
        }
        qs9 qs9Var = this.a;
        ls9 ls9Var = qs9Var.a;
        synchronized (qs9Var) {
            int i4 = qs9Var.s;
            j2 = i4 == 0 ? -1L : qs9Var.j(i4);
        }
        ls9Var.b(j2);
    }

    @Override // p8f
    public final void b(r18 r18Var, int i, int i2) {
        this.a.b(r18Var, i, 0);
    }

    @Override // p8f
    public final int c(h63 h63Var, int i, boolean z) {
        return this.a.c(h63Var, i, z);
    }

    @Override // p8f
    public final void e(int i, r18 r18Var) {
        b(r18Var, i, 0);
    }

    @Override // p8f
    public final int f(h63 h63Var, int i, boolean z) {
        return c(h63Var, i, z);
    }

    @Override // p8f
    public final void g(wo4 wo4Var) {
        this.a.g(wo4Var);
    }

    @Override // p8f
    public final void d(long j) {
    }
}
