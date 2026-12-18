// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zh2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zh2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((iu3) obj).b(runnable);
                break;
            case 1:
                ((ia5) obj).post(runnable);
                break;
            case 2:
                ovc.c0(((w97) obj).l, runnable);
                break;
            case 3:
                ((na7) obj).m0(runnable);
                break;
            case 4:
                ((pb7) obj).R(runnable);
                break;
            case 5:
                ((d8a) obj).b.post(runnable);
                break;
            default:
                ((ju3) obj).postRunnable(runnable);
                break;
        }
    }
}
