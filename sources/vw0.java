// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vw0 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ox3 b;

    public /* synthetic */ vw0(ox3 ox3Var, byte b) {
        this.a = b;
        this.b = ox3Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        ox3 ox3Var = this.b;
        switch (b) {
            case 0:
                nm.x1(ox3Var);
                nm.i3((Runnable) obj, 80L);
                break;
            default:
                ox3Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
