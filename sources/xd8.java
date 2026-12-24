// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xd8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ he8 b;

    public /* synthetic */ xd8(he8 he8Var, byte b) {
        this.a = b;
        this.b = he8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        he8 he8Var = this.b;
        switch (b) {
            case 0:
                if (he8Var.H) {
                    he8Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                he8Var.h();
                break;
            default:
                int i = he8.r0;
                he8Var.h();
                break;
        }
    }
}
