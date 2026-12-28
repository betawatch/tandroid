// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w46 implements ov2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rk8 b;

    public /* synthetic */ w46(rk8 rk8Var, byte b) {
        this.a = b;
        this.b = rk8Var;
    }

    @Override // ov2
    public final void accept(Object obj) {
        byte b = this.a;
        rk8 rk8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                rk8Var.g0(num);
                break;
            default:
                rk8Var.f0(num);
                break;
        }
    }
}
