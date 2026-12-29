// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class v68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q78 b;
    public final /* synthetic */ uz9 c;

    public /* synthetic */ v68(q78 q78Var, uz9 uz9Var, byte b) {
        this.a = b;
        this.b = q78Var;
        this.c = uz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uz9 uz9Var = this.c;
        q78 q78Var = this.b;
        switch (b) {
            case 0:
                q78Var.x0(uz9Var, true);
                break;
            default:
                q78Var.v0(uz9Var);
                break;
        }
    }
}
