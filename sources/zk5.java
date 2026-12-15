// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zk5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public zk5(Looper looper) {
        this.a = (byte) 0;
        this.b = new di9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((di9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new p1a(runnable, (byte) 0));
                break;
            default:
                ((di9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ zk5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
