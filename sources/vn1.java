// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn1 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ fv0 d;

    public /* synthetic */ vn1(byte b, fv0 fv0Var, ov1 ov1Var, String str) {
        this.a = b;
        this.b = ov1Var;
        this.c = str;
        this.d = fv0Var;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        fv0 fv0Var = this.d;
        String str = this.c;
        ov1 ov1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        ov1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        ov1Var.getMessagesController().m(str, true);
                    }
                    fv0Var.run();
                    y01.o(ov1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        ov1Var.getMessagesController().m(str, false);
                    }
                    fv0Var.run();
                    ov1Var.getParentActivity();
                    y01.p(str);
                    break;
                }
                break;
        }
    }
}
