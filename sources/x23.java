// default package

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class x23 extends x33 {
    public final Context e;
    public o33 f;
    public Executor g;
    public CancellationSignal h;
    public final w23 i;

    public x23(Context context) {
        context.getClass();
        this.e = context;
        this.i = new w23(this, new Handler(Looper.getMainLooper()), (byte) 0);
    }
}
