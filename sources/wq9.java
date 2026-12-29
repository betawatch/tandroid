// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class wq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ wq9(fs9 fs9Var, int i, byte b) {
        this.a = b;
        this.b = fs9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                fs9Var.n4(i);
                break;
            case 1:
                fs9Var.m4(i);
                break;
            case 2:
                fs9Var.o4(i);
                break;
            default:
                fs9Var.scrollBy(0, i);
                break;
        }
    }
}
