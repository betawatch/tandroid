// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class vf2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vf2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((aq3) obj).c(runnable);
                break;
            case 1:
                ((xjb) obj).e(runnable);
                break;
            case 2:
                ((q15) obj).post(runnable);
                break;
            case 3:
                ifc.X(((vz6) obj).l, runnable);
                break;
            case 4:
                ((n07) obj).m0(runnable);
                break;
            case 5:
                ((p17) obj).R(runnable);
                break;
            case 6:
                ((ku9) obj).b.post(runnable);
                break;
            default:
                ((bq3) obj).postRunnable(runnable);
                break;
        }
    }
}
