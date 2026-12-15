// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vkd extends ked {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vkd(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // ked
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                taf.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // ked
    public final void R(Status status, ha8 ha8Var) {
        switch (this.b) {
            case 0:
                int i = w80.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(p1e.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(ha8Var);
                    break;
                }
        }
    }

    @Override // ked
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                taf.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
