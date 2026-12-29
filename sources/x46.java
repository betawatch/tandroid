// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class x46 implements pv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm8 b;

    public /* synthetic */ x46(jm8 jm8Var, byte b) {
        this.a = b;
        this.b = jm8Var;
    }

    @Override // pv2
    public final void accept(Object obj) {
        byte b = this.a;
        jm8 jm8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                jm8Var.g0(num);
                break;
            default:
                jm8Var.f0(num);
                break;
        }
    }
}
