// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b42 b;

    public /* synthetic */ z32(b42 b42Var, byte b) {
        this.a = b;
        this.b = b42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b42 b42Var = this.b;
        switch (b) {
            case 0:
                if (b42Var.f != null) {
                    b42Var.w = yqb.k(new StringBuilder("+"), b42Var.f.phone, o98.f());
                    b42Var.s = b42Var.f;
                    hm.c3(new z32(b42Var, (byte) 1));
                    break;
                }
                break;
            default:
                b42Var.c.l(b42Var.w, false);
                break;
        }
    }
}
