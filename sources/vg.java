// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yf7 b;

    public /* synthetic */ vg(yf7 yf7Var, byte b) {
        this.a = b;
        this.b = yf7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yf7 yf7Var = this.b;
        switch (b) {
            case 0:
                yf7Var.o(false);
                break;
            case 1:
                yf7Var.o(false);
                break;
            default:
                yf7Var.o(true);
                break;
        }
    }
}
