// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
