// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zj5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public zj5(Looper looper) {
        this.a = (byte) 0;
        this.b = new vg9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vg9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new d0a(runnable, (byte) 0));
                break;
            default:
                ((vg9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ zj5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
