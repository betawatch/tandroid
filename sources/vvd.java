// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vvd extends jpd {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vvd(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // jpd
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                amf.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // jpd
    public final void R(Status status, eh8 eh8Var) {
        switch (this.b) {
            case 0:
                int i = h90.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(nce.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(eh8Var);
                    break;
                }
        }
    }

    @Override // jpd
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                amf.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
