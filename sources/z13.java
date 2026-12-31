// default package

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class z13 extends y23 {
    public final Context e;
    public p23 f;
    public Executor g;
    public CancellationSignal h;
    public final y13 i;

    public z13(Context context) {
        context.getClass();
        this.e = context;
        this.i = new y13(this, new Handler(Looper.getMainLooper()), (byte) 0);
    }
}
