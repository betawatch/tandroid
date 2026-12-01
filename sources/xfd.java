// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class xfd extends n9d {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xfd(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // n9d
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                r5f.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // n9d
    public final void R(Status status, e68 e68Var) {
        switch (this.b) {
            case 0:
                int i = x70.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(rwd.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(e68Var);
                    break;
                }
        }
    }

    @Override // n9d
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                r5f.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
