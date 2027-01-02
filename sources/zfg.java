// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zfg extends cre {
    public final /* synthetic */ bre d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zfg(bre breVar, a94[] a94VarArr, boolean z, int i) {
        super(a94VarArr, z, i);
        this.d = breVar;
    }

    @Override // cre
    public final void c(a35 a35Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(a35Var, taskCompletionSource);
    }
}
