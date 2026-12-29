// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class x43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d43 b;
    public final /* synthetic */ r05 c;

    public /* synthetic */ x43(d43 d43Var, r05 r05Var, byte b) {
        this.a = b;
        this.b = d43Var;
        this.c = r05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        d43 d43Var = this.b;
        switch (b) {
            case 0:
                d43Var.r(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new q05("No provider data returned", (byte) 2);
                }
                d43Var.r(obj);
                break;
            default:
                d43Var.r(obj);
                break;
        }
    }
}
