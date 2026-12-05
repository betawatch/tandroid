// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class vb1 implements lv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vb1(ko7 ko7Var, jo7 jo7Var) {
        this.a = (byte) 1;
        this.b = ko7Var;
    }

    @Override // lv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((a2) obj4).invoke((Throwable) obj);
                break;
            case 1:
                ko7 ko7Var = (ko7) obj4;
                ko7.h.set(ko7Var, null);
                ko7Var.f(null);
                break;
            default:
                ((dba) obj4).b();
                break;
        }
        return vgcVar;
    }

    public /* synthetic */ vb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
