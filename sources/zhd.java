// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zhd extends ytb {
    public final /* synthetic */ xtb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zhd(xtb xtbVar, xb4[] xb4VarArr, boolean z, int i) {
        super(xb4VarArr, z, i);
        this.d = xtbVar;
    }

    @Override // ytb
    public final void c(y55 y55Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(y55Var, taskCompletionSource);
    }
}
