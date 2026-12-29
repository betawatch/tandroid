// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class xf1 implements lef {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m55 b;

    public /* synthetic */ xf1(m55 m55Var, byte b) {
        this.a = b;
        this.b = m55Var;
    }

    @Override // lef
    public final void run() {
        byte b = this.a;
        m55 m55Var = this.b;
        switch (b) {
            case 0:
                m55Var.flush();
                break;
            default:
                m55Var.b();
                break;
        }
    }
}
