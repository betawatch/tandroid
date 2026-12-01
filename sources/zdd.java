// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class zdd extends go5 {
    public final /* synthetic */ TaskCompletionSource b;

    public zdd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // go5
    public final void T(Status status) {
        r5f.a(status, null, this.b);
    }
}
