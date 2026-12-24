// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                ((wr3) obj).b(runnable);
                break;
            case 1:
                ((ktb) obj).e(runnable);
                break;
            case 2:
                ((e65) obj).post(runnable);
                break;
            case 3:
                spc.X(((i57) obj).l, runnable);
                break;
            case 4:
                ((z57) obj).m0(runnable);
                break;
            case 5:
                ((c77) obj).R(runnable);
                break;
            case 6:
                ((k2a) obj).b.post(runnable);
                break;
            default:
                ((xr3) obj).postRunnable(runnable);
                break;
        }
    }
}
