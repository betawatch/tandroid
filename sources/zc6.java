// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class zc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt5 b;
    public final /* synthetic */ id6 c;

    public /* synthetic */ zc6(vt5 vt5Var, id6 id6Var, byte b) {
        this.a = b;
        this.b = vt5Var;
        this.c = id6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        id6 id6Var = this.c;
        vt5 vt5Var = this.b;
        switch (b) {
            case 0:
                vt5Var.run();
                id6Var.a();
                break;
            default:
                vt5Var.run();
                id6Var.a();
                break;
        }
    }
}
