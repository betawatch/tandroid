// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b05 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ zz4(b05 b05Var, boolean z, byte b) {
        this.a = b;
        this.b = b05Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        b05 b05Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    b05Var.K.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    b05Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
