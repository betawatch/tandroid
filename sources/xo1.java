// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo1 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ fx0 d;

    public /* synthetic */ xo1(byte b, fx0 fx0Var, yv1 yv1Var, String str) {
        this.a = b;
        this.b = yv1Var;
        this.c = str;
        this.d = fx0Var;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        fx0 fx0Var = this.d;
        String str = this.c;
        yv1 yv1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        yv1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        yv1Var.getMessagesController().m(str, false);
                    }
                    fx0Var.run();
                    yv1Var.getParentActivity();
                    e21.p(str);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        yv1Var.getMessagesController().m(str, true);
                    }
                    fx0Var.run();
                    e21.o(yv1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
        }
    }
}
