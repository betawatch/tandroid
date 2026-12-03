// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vgd extends lad {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vgd(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // lad
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                p6f.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // lad
    public final void R(Status status, t68 t68Var) {
        switch (this.b) {
            case 0:
                int i = k80.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(qxd.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(t68Var);
                    break;
                }
        }
    }

    @Override // lad
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                p6f.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
