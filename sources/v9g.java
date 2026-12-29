// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class v9g extends vr5 {
    public final /* synthetic */ TaskCompletionSource b;

    public v9g(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // vr5
    public final void T(Status status) {
        o3i.a(status, null, this.b);
    }
}
