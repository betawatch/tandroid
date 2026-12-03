// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class z05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b15 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ z05(b15 b15Var, boolean z, byte b) {
        this.a = b;
        this.b = b15Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        b15 b15Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    b15Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    b15Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
