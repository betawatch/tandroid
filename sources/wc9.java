// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fq0 b;
    public final /* synthetic */ lc9 c;

    public /* synthetic */ wc9(fq0 fq0Var, lc9 lc9Var, byte b) {
        this.a = b;
        this.b = fq0Var;
        this.c = lc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lc9 lc9Var = this.c;
        fq0 fq0Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new wc9(fq0Var, lc9Var, (byte) 1));
                break;
            default:
                fq0Var.removeView(lc9Var);
                break;
        }
    }
}
