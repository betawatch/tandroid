// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
    public final void R(Status status, u68 u68Var) {
        switch (this.b) {
            case 0:
                int i = l80.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(qxd.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(u68Var);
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
