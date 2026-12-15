// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                ((sr3) obj).b(runnable);
                break;
            case 1:
                ((yqb) obj).e(runnable);
                break;
            case 2:
                ((s55) obj).post(runnable);
                break;
            case 3:
                nmc.X(((d47) obj).l, runnable);
                break;
            case 4:
                ((u47) obj).m0(runnable);
                break;
            case 5:
                ((w57) obj).R(runnable);
                break;
            case 6:
                ((o0a) obj).b.post(runnable);
                break;
            default:
                ((tr3) obj).postRunnable(runnable);
                break;
        }
    }
}
