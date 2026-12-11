// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wq3 implements Executor {
    public static final wq3 b = new wq3(0);
    public static final /* synthetic */ wq3 c = new wq3(1);
    public static final /* synthetic */ wq3 d = new wq3(2);
    public static final /* synthetic */ wq3 e = new wq3(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ wq3(byte b2) {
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
