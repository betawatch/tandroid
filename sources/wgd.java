// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class wgd extends mad {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wgd(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // mad
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                q6f.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // mad
    public final void R(Status status, u68 u68Var) {
        switch (this.b) {
            case 0:
                int i = k80.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(rxd.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(u68Var);
                    break;
                }
        }
    }

    @Override // mad
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                q6f.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
