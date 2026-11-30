// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vm1 implements yt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;

    public /* synthetic */ vm1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override // yt2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                cv1 cv1Var = this.b;
                if (intValue != 0) {
                    cv1Var.id(true);
                    cv1Var.I(num.intValue(), 0, 0, 0, false, true);
                    break;
                } else {
                    cv1Var.A1 = 0;
                    cv1Var.id(true);
                    cv1Var.getMessagesController().B3(cv1Var.l6, cv1Var.c());
                    break;
                }
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                cv1 cv1Var2 = this.b;
                if (intValue2 != 0) {
                    int i = cv1Var2.B1 - 1;
                    cv1Var2.B1 = i;
                    if (i <= 0) {
                        cv1Var2.getMessagesController().A3(cv1Var2.l6, cv1Var2.c());
                    }
                    cv1Var2.hd(true);
                    cv1Var2.I(num2.intValue(), 0, 0, 0, false, true);
                    break;
                } else {
                    cv1Var2.B1 = 0;
                    cv1Var2.hd(true);
                    cv1Var2.getMessagesController().A3(cv1Var2.l6, cv1Var2.c());
                    break;
                }
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                cv1 cv1Var3 = this.b;
                cv1Var3.x7 = booleanValue;
                if (!booleanValue) {
                    cv1Var3.M6();
                    break;
                }
                break;
        }
    }
}
