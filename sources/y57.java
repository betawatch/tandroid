// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class y57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f67 b;

    public /* synthetic */ y57(f67 f67Var, byte b) {
        this.a = b;
        this.b = f67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f67 f67Var = this.b;
        switch (b) {
            case 0:
                boolean z = f67Var.g0.d.r;
                pv pvVar = f67Var.f;
                if (!z) {
                    pvVar.D0(pvVar.computeVerticalScrollRange() - (pvVar.computeVerticalScrollExtent() + pvVar.computeVerticalScrollOffset()), jq7.Y3, oa2.V);
                    break;
                } else {
                    pvVar.D0(-pvVar.computeVerticalScrollOffset(), jq7.Y3, oa2.V);
                    break;
                }
            default:
                f67Var.g(true, false);
                break;
        }
    }
}
