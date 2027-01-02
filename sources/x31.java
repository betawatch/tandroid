// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e31 b;

    public /* synthetic */ x31(e31 e31Var, byte b) {
        this.a = b;
        this.b = e31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e31 e31Var = this.b;
        switch (b) {
            case 0:
                e31Var.performHapticFeedback(3, 2);
                break;
            default:
                e31Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
