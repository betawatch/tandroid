// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xk5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public xk5(Looper looper) {
        this.a = (byte) 0;
        this.b = new bi9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bi9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new n1a(runnable, (byte) 0));
                break;
            default:
                ((bi9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ xk5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
