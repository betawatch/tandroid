// default package

import android.os.Handler;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu9 b;
    public final /* synthetic */ iu9 c;

    public /* synthetic */ xt9(fu9 fu9Var, iu9 iu9Var, byte b) {
        this.a = b;
        this.b = fu9Var;
        this.c = iu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ou9 ou9Var;
        byte b = 2;
        switch (this.a) {
            case 0:
                fu9 fu9Var = this.b;
                iu9 iu9Var = this.c;
                fu9Var.getClass();
                xt9 xt9Var = new xt9(fu9Var, iu9Var, (byte) 3);
                Handler handler = fu9Var.n;
                if (handler != null) {
                    handler.post(xt9Var);
                    return;
                }
                return;
            case 1:
                fu9 fu9Var2 = this.b;
                iu9 iu9Var2 = this.c;
                fu9Var2.getClass();
                xt9 xt9Var2 = new xt9(fu9Var2, iu9Var2, b);
                Handler handler2 = fu9Var2.n;
                if (handler2 != null) {
                    handler2.post(xt9Var2);
                    return;
                }
                return;
            case 2:
                fu9 fu9Var3 = this.b;
                iu9 iu9Var3 = this.c;
                if (fu9Var3.U && !fu9Var3.Y && fu9Var3.w == iu9Var3) {
                    fu9Var3.f();
                    if (fu9Var3.h0 == 0) {
                        fu9Var3.h0 = iu9Var3.e;
                    }
                    fu9Var3.j.b("common A/V start completed: segmentElapsedMs=" + fu9.y(fu9Var3.E0));
                    yv9 yv9Var = (yv9) fu9Var3.k.b;
                    yv9Var.i.post(new jv9(yv9Var, b));
                    return;
                }
                return;
            default:
                fu9 fu9Var4 = this.b;
                iu9 iu9Var4 = this.c;
                if (!fu9Var4.U || fu9Var4.Y || fu9Var4.w != iu9Var4 || fu9Var4.z == null || (ou9Var = fu9Var4.v) == null) {
                    return;
                }
                try {
                    long j = iu9Var4.F;
                    if (j <= 0) {
                        throw new IllegalArgumentException("Invalid recording time origin");
                    }
                    ou9Var.p = j;
                    ou9Var.Q = -1L;
                    ou9Var.R = 0L;
                    ou9Var.S = -1L;
                    ou9Var.q = Long.MAX_VALUE;
                    ou9Var.t0 = true;
                    fu9Var4.j.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + fu9.y(fu9Var4.E0));
                    return;
                } catch (RuntimeException e) {
                    fu9Var4.f();
                    fu9Var4.N(e);
                    return;
                }
        }
    }
}
