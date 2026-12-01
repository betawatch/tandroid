// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wfd extends m9d {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wfd(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // m9d
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                q5f.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // m9d
    public final void R(Status status, c68 c68Var) {
        switch (this.b) {
            case 0:
                int i = x70.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(qwd.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(c68Var);
                    break;
                }
        }
    }

    @Override // m9d
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                q5f.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
