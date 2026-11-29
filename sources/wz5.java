// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz5 implements uu2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re8 b;

    public /* synthetic */ wz5(re8 re8Var, byte b) {
        this.a = b;
        this.b = re8Var;
    }

    @Override // uu2
    public final void accept(Object obj) {
        byte b = this.a;
        re8 re8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                re8Var.m0(num);
                break;
            default:
                re8Var.l0(num);
                break;
        }
    }
}
