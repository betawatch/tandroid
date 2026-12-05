// default package

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class z43 extends p43 {
    public final Context e;
    public f43 f;
    public Executor g;
    public CancellationSignal h;
    public final n33 i;

    public z43(Context context) {
        context.getClass();
        this.e = context;
        this.i = new n33(this, new Handler(Looper.getMainLooper()), (byte) 3);
    }
}
