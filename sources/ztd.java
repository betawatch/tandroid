// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ztd extends kw5 {
    public final /* synthetic */ TaskCompletionSource b;

    public ztd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // kw5
    public final void T(Status status) {
        amf.a(status, null, this.b);
    }
}
