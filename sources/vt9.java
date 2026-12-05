// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu9 b;
    public final /* synthetic */ rv9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ vt9(fu9 fu9Var, rv9 rv9Var, long j, byte b) {
        this.a = b;
        this.b = fu9Var;
        this.c = rv9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                fu9 fu9Var = this.b;
                fu9Var.c.post(new vt9(fu9Var, this.c, this.d, (byte) 1));
                break;
            default:
                fu9 fu9Var2 = this.b;
                rv9 rv9Var = this.c;
                long j = this.d;
                if (fu9Var2.U && fu9Var2.F == rv9Var) {
                    fu9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + fu9.y(j));
                    yv9 yv9Var = (yv9) fu9Var2.k.b;
                    Handler handler = yv9Var.i;
                    yi4 yi4Var = yv9Var.d;
                    Objects.requireNonNull(yi4Var);
                    handler.post(new l79(yi4Var, (byte) 26));
                    break;
                }
                break;
        }
    }
}
