// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zid implements if8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ jf8 c;

    public zid(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, jf8 jf8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = jf8Var;
    }

    @Override // if8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(b2e.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        l7f.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        l7f.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.w(basePendingResult.j()));
    }
}
