// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
