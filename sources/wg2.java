// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                ((qr3) obj).b(runnable);
                break;
            case 1:
                ((rqb) obj).e(runnable);
                break;
            case 2:
                ((q55) obj).post(runnable);
                break;
            case 3:
                gmc.X(((a47) obj).l, runnable);
                break;
            case 4:
                ((r47) obj).m0(runnable);
                break;
            case 5:
                ((t57) obj).R(runnable);
                break;
            case 6:
                ((l0a) obj).b.post(runnable);
                break;
            default:
                ((rr3) obj).postRunnable(runnable);
                break;
        }
    }
}
