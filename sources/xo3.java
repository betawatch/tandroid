// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xo3 implements Executor {
    public static final xo3 b = new xo3(0);
    public static final /* synthetic */ xo3 c = new xo3(1);
    public static final /* synthetic */ xo3 d = new xo3(2);
    public static final /* synthetic */ xo3 e = new xo3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ xo3(byte b2) {
        this.a = b2;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.a) {
            case 0:
                runnable.run();
                break;
            case 1:
                runnable.run();
                break;
            case 2:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
