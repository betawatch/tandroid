// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ydd extends ho5 {
    public final /* synthetic */ TaskCompletionSource b;

    public ydd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // ho5
    public final void T(Status status) {
        q5f.a(status, null, this.b);
    }
}
