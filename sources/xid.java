// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xid implements hf8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ if8 c;

    public xid(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, if8 if8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = if8Var;
    }

    @Override // hf8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(z1e.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        j7f.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        j7f.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.w(basePendingResult.j()));
    }
}
