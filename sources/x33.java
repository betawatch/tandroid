// default package

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class x33 extends w43 {
    public final Context e;
    public n43 f;
    public Executor g;
    public CancellationSignal h;
    public final w33 i;

    public x33(Context context) {
        context.getClass();
        this.e = context;
        this.i = new w33(this, new Handler(Looper.getMainLooper()), (byte) 0);
    }
}
