// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ze2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ze2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gp3) obj).c(runnable);
                break;
            case 1:
                ((ukb) obj).e(runnable);
                break;
            case 2:
                ((p15) obj).post(runnable);
                break;
            case 3:
                egc.X(((d07) obj).l, runnable);
                break;
            case 4:
                ((v07) obj).m0(runnable);
                break;
            case 5:
                ((x17) obj).R(runnable);
                break;
            case 6:
                ((jv9) obj).b.post(runnable);
                break;
            default:
                ((hp3) obj).postRunnable(runnable);
                break;
        }
    }
}
