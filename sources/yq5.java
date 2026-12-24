// default package

import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yq5 implements Executor {
    public final /* synthetic */ byte a;
    public final Object b;

    public yq5(Looper looper) {
        this.a = (byte) 0;
        this.b = new rq9(looper, (byte) 4);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((rq9) obj).post(runnable);
                break;
            case 1:
                ((ExecutorService) obj).execute(new paa(runnable, (byte) 0));
                break;
            default:
                ((rq9) obj).post(runnable);
                break;
        }
    }

    public /* synthetic */ yq5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
