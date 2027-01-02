// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class vz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q08 b;
    public final /* synthetic */ np9 c;

    public /* synthetic */ vz7(q08 q08Var, np9 np9Var, byte b) {
        this.a = b;
        this.b = q08Var;
        this.c = np9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        np9 np9Var = this.c;
        q08 q08Var = this.b;
        switch (b) {
            case 0:
                q08Var.x0(np9Var, true);
                break;
            default:
                q08Var.v0(np9Var);
                break;
        }
    }
}
