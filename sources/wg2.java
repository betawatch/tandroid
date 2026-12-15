// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                ((crb) obj).e(runnable);
                break;
            case 2:
                ((t55) obj).post(runnable);
                break;
            case 3:
                pmc.X(((e47) obj).l, runnable);
                break;
            case 4:
                ((v47) obj).m0(runnable);
                break;
            case 5:
                ((x57) obj).R(runnable);
                break;
            case 6:
                ((p0a) obj).b.post(runnable);
                break;
            default:
                ((ur3) obj).postRunnable(runnable);
                break;
        }
    }
}
