// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vy4 implements s7b {
    public final TaskCompletionSource a;

    public vy4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // s7b
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // s7b
    public final boolean b(gb0 gb0Var) {
        int i = gb0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(gb0Var.a);
        return true;
    }
}
