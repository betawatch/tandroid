// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wgg implements i98 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ j98 c;

    public wgg(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, j98 j98Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = j98Var;
    }

    @Override // i98
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(c0h.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c7i.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        c7i.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.e(basePendingResult.j()));
    }
}
