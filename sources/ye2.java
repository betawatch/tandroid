// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ye2 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ye2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dp3) obj).c(runnable);
                break;
            case 1:
                ((njb) obj).e(runnable);
                break;
            case 2:
                ((u05) obj).post(runnable);
                break;
            case 3:
                xec.X(((cz6) obj).l, runnable);
                break;
            case 4:
                ((uz6) obj).m0(runnable);
                break;
            case 5:
                ((w07) obj).R(runnable);
                break;
            case 6:
                ((au9) obj).b.post(runnable);
                break;
            default:
                ((ep3) obj).postRunnable(runnable);
                break;
        }
    }
}
