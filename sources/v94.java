// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class v94 implements af6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fa4 b;

    public /* synthetic */ v94(fa4 fa4Var, byte b) {
        this.a = b;
        this.b = fa4Var;
    }

    @Override // af6
    public final void invoke(Object obj) {
        byte b = this.a;
        fa4 fa4Var = this.b;
        fq8 fq8Var = (fq8) obj;
        switch (b) {
            case 2:
                fq8Var.L(fa4Var.P);
                break;
            default:
                fq8Var.D(fa4Var.R);
                break;
        }
    }
}
