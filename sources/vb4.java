// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class vb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ vb4(dc4 dc4Var, int i, byte b) {
        this.a = b;
        this.b = dc4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        dc4 dc4Var = this.b;
        switch (b) {
            case 0:
                qc4 qc4Var = dc4Var.f0;
                if (qc4Var != null) {
                    qc4Var.b(dc4Var, i);
                }
                dc4Var.i();
                break;
            case 1:
                dc4Var.C0.add(Integer.valueOf(i));
                break;
            case 2:
                dc4Var.C0.remove(Integer.valueOf(i));
                break;
            default:
                dc4Var.C0.remove(Integer.valueOf(i));
                break;
        }
    }
}
