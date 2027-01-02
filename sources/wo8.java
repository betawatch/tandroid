// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class wo8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp8 b;

    public /* synthetic */ wo8(cp8 cp8Var, byte b) {
        this.a = b;
        this.b = cp8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cp8 cp8Var = this.b;
        switch (b) {
            case 0:
                oj2 oj2Var = cp8Var.h;
                if (oj2Var != null) {
                    oj2Var.close();
                    break;
                }
                break;
            default:
                cp8Var.a();
                break;
        }
    }
}
