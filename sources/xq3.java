// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xq3 implements Executor {
    public static final xq3 b = new xq3(0);
    public static final /* synthetic */ xq3 c = new xq3(1);
    public static final /* synthetic */ xq3 d = new xq3(2);
    public static final /* synthetic */ xq3 e = new xq3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ xq3(byte b2) {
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
