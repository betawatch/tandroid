// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class xe2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xe2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((tq3) obj).b(runnable);
                break;
            case 1:
                ((q45) obj).post(runnable);
                break;
            case 2:
                pjf.c0(((n17) obj).l, runnable);
                break;
            case 3:
                ((g27) obj).m0(runnable);
                break;
            case 4:
                ((i37) obj).R(runnable);
                break;
            case 5:
                ((qv9) obj).b.post(runnable);
                break;
            default:
                ((uq3) obj).postRunnable(runnable);
                break;
        }
    }
}
