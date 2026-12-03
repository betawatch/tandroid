// default package

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class z43 extends o43 {
    public final Context e;
    public e43 f;
    public Executor g;
    public CancellationSignal h;
    public final n33 i;

    public z43(Context context) {
        context.getClass();
        this.e = context;
        this.i = new n33(this, new Handler(Looper.getMainLooper()), (byte) 3);
    }
}
