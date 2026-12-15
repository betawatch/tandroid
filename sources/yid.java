// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yid extends nr5 {
    public final /* synthetic */ TaskCompletionSource b;

    public yid(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // nr5
    public final void T(Status status) {
        taf.a(status, null, this.b);
    }
}
