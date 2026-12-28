// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class w7g extends n1g {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w7g(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // n1g
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                wzh.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // n1g
    public final void R(Status status, na8 na8Var) {
        switch (this.b) {
            case 0:
                int i = p90.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(bpg.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(na8Var);
                    break;
                }
        }
    }

    @Override // n1g
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                wzh.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
