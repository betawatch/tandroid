// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class x9d extends mmb {
    public final /* synthetic */ lmb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9d(lmb lmbVar, j94[] j94VarArr, boolean z, int i) {
        super(j94VarArr, z, i);
        this.d = lmbVar;
    }

    @Override // mmb
    public final void c(a15 a15Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(a15Var, taskCompletionSource);
    }
}
