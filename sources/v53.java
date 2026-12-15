// default package

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class v53 extends k53 {
    public final Context e;
    public a53 f;
    public Executor g;
    public CancellationSignal h;
    public final j43 i;

    public v53(Context context) {
        context.getClass();
        this.e = context;
        this.i = new j43(this, new Handler(Looper.getMainLooper()), (byte) 3);
    }
}
