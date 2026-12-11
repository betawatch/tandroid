// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vgd implements ce8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ de8 c;

    public vgd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, de8 de8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = de8Var;
    }

    @Override // ce8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(wzd.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        f5f.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        f5f.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.B(basePendingResult.j()));
    }
}
