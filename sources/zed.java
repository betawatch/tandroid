// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zed extends bp5 {
    public final /* synthetic */ TaskCompletionSource b;

    public zed(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // bp5
    public final void T(Status status) {
        q6f.a(status, null, this.b);
    }
}
