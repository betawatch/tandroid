// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x51 b;
    public final /* synthetic */ w51 c;

    public /* synthetic */ v51(x51 x51Var, w51 w51Var, byte b) {
        this.a = b;
        this.b = x51Var;
        this.c = w51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        w51 w51Var = this.c;
        x51 x51Var = this.b;
        switch (b) {
            case 0:
                x51Var.a.post(new v51(x51Var, w51Var, b2));
                break;
            default:
                x51Var.f0 = false;
                b82 b82Var = x51Var.a;
                b82Var.getMessageObject().N0 = true;
                w51Var.f.clear();
                b82Var.invalidate();
                break;
        }
    }
}
