// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vh2 b;

    public /* synthetic */ wg2(vh2 vh2Var, byte b) {
        this.a = b;
        this.b = vh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vh2 vh2Var = this.b;
        switch (b) {
            case 0:
                vh2Var.C0();
                break;
            default:
                vh2Var.getMessagesController().h3(0, vh2Var.Q, true);
                break;
        }
    }
}
