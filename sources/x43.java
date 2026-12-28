// default package

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class x43 extends m43 {
    public final Context e;
    public c43 f;
    public Executor g;
    public CancellationSignal h;
    public final l33 i;

    public x43(Context context) {
        context.getClass();
        this.e = context;
        this.i = new l33(this, new Handler(Looper.getMainLooper()), (byte) 3);
    }
}
