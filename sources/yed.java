// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yed extends ap5 {
    public final /* synthetic */ TaskCompletionSource b;

    public yed(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // ap5
    public final void T(Status status) {
        p6f.a(status, null, this.b);
    }
}
