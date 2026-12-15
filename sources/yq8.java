// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yq8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr8 b;

    public /* synthetic */ yq8(gr8 gr8Var, boolean z) {
        this.a = (byte) 0;
        this.b = gr8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gr8 gr8Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new yq8(gr8Var, (byte) 3));
                yd2 yd2Var = gr8Var.M;
                if (yd2Var != null) {
                    yd2Var.setVisibility(0);
                    yd2 yd2Var2 = gr8Var.M;
                    yd2Var2.g6 = null;
                    yd2Var2.invalidate();
                }
                zu1 zu1Var = gr8Var.f0;
                if (zu1Var != null) {
                    bm.f3(zu1Var);
                    gr8Var.f0 = null;
                    break;
                }
                break;
            case 1:
                gr8Var.b(false);
                break;
            case 2:
                gr8Var.b(false);
                break;
            default:
                gr8Var.c();
                break;
        }
    }

    public /* synthetic */ yq8(gr8 gr8Var, byte b) {
        this.a = b;
        this.b = gr8Var;
    }
}
