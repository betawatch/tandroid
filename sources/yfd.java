// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class yfd extends fsb {
    public final /* synthetic */ esb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yfd(esb esbVar, hb4[] hb4VarArr, boolean z, int i) {
        super(hb4VarArr, z, i);
        this.d = esbVar;
    }

    @Override // fsb
    public final void c(h55 h55Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(h55Var, taskCompletionSource);
    }
}
