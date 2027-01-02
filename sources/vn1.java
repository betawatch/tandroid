// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn1 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ vv0 d;

    public /* synthetic */ vn1(byte b, vv0 vv0Var, ku1 ku1Var, String str) {
        this.a = b;
        this.b = ku1Var;
        this.c = str;
        this.d = vv0Var;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        vv0 vv0Var = this.d;
        String str = this.c;
        ku1 ku1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        ku1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        ku1Var.getMessagesController().m(str, false);
                    }
                    vv0Var.run();
                    ku1Var.getParentActivity();
                    i4h.p(str);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        ku1Var.getMessagesController().m(str, true);
                    }
                    vv0Var.run();
                    i4h.o(ku1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
        }
    }
}
