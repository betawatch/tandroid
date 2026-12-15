// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class wg2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((tr3) obj).b(runnable);
                break;
            case 1:
                ((erb) obj).e(runnable);
                break;
            case 2:
                ((v55) obj).post(runnable);
                break;
            case 3:
                smc.X(((g47) obj).l, runnable);
                break;
            case 4:
                ((x47) obj).m0(runnable);
                break;
            case 5:
                ((z57) obj).R(runnable);
                break;
            case 6:
                ((r0a) obj).b.post(runnable);
                break;
            default:
                ((ur3) obj).postRunnable(runnable);
                break;
        }
    }
}
