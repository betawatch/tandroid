// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class w17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n27 b;

    public /* synthetic */ w17(n27 n27Var, byte b) {
        this.a = b;
        this.b = n27Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n27 n27Var = this.b;
        switch (b) {
            case 0:
                n27Var.m0(new w17(n27Var, (byte) 1));
                break;
            default:
                n27Var.p0();
                break;
        }
    }
}
