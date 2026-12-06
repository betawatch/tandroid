// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wi5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public wi5(Looper looper) {
        this.a = (byte) 0;
        this.b = new ag9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ag9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new rz9(runnable, (byte) 0));
                break;
            default:
                ((ag9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ wi5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
