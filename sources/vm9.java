// default package

import android.os.Handler;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class vm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn9 b;
    public final /* synthetic */ en9 c;

    public /* synthetic */ vm9(cn9 cn9Var, en9 en9Var, byte b) {
        this.a = b;
        this.b = cn9Var;
        this.c = en9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rn9 rn9Var;
        byte b = 2;
        switch (this.a) {
            case 0:
                cn9 cn9Var = this.b;
                en9 en9Var = this.c;
                cn9Var.getClass();
                vm9 vm9Var = new vm9(cn9Var, en9Var, (byte) 3);
                Handler handler = cn9Var.n;
                if (handler != null) {
                    handler.post(vm9Var);
                    return;
                }
                return;
            case 1:
                cn9 cn9Var2 = this.b;
                en9 en9Var2 = this.c;
                cn9Var2.getClass();
                vm9 vm9Var2 = new vm9(cn9Var2, en9Var2, b);
                Handler handler2 = cn9Var2.n;
                if (handler2 != null) {
                    handler2.post(vm9Var2);
                    return;
                }
                return;
            case 2:
                cn9 cn9Var3 = this.b;
                en9 en9Var3 = this.c;
                if (cn9Var3.V && !cn9Var3.Z && cn9Var3.w == en9Var3) {
                    cn9Var3.f();
                    if (cn9Var3.i0 == 0) {
                        cn9Var3.i0 = en9Var3.f;
                    }
                    cn9Var3.j.b("common A/V start completed: segmentElapsedMs=" + cn9.y(cn9Var3.G0));
                    bp9 bp9Var = (bp9) cn9Var3.k.b;
                    bp9Var.i.post(new mo9(bp9Var, b));
                    return;
                }
                return;
            default:
                cn9 cn9Var4 = this.b;
                en9 en9Var4 = this.c;
                if (!cn9Var4.V || cn9Var4.Z || cn9Var4.w != en9Var4 || cn9Var4.z == null || (rn9Var = cn9Var4.v) == null) {
                    return;
                }
                try {
                    long j = en9Var4.G;
                    if (j <= 0) {
                        throw new IllegalArgumentException("Invalid recording time origin");
                    }
                    rn9Var.z = j;
                    rn9Var.t0 = -1L;
                    rn9Var.u0 = 0L;
                    rn9Var.v0 = -1L;
                    rn9Var.A = Long.MAX_VALUE;
                    rn9Var.Y0 = true;
                    cn9Var4.j.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + cn9.y(cn9Var4.G0));
                    return;
                } catch (RuntimeException e) {
                    cn9Var4.f();
                    cn9Var4.R(e);
                    return;
                }
        }
    }
}
