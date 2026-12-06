// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn1 implements pv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ zn1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // pv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                gw1 gw1Var = this.b;
                if (intValue != 0) {
                    gw1Var.ld(true);
                    gw1Var.k(num.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    gw1Var.A1 = 0;
                    gw1Var.ld(true);
                    gw1Var.getMessagesController().B3(gw1Var.l6, gw1Var.c());
                    break;
                }
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                gw1 gw1Var2 = this.b;
                if (intValue2 != 0) {
                    int i = gw1Var2.B1 - 1;
                    gw1Var2.B1 = i;
                    if (i <= 0) {
                        gw1Var2.getMessagesController().A3(gw1Var2.l6, gw1Var2.c());
                    }
                    gw1Var2.kd(true);
                    gw1Var2.k(num2.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    gw1Var2.B1 = 0;
                    gw1Var2.kd(true);
                    gw1Var2.getMessagesController().A3(gw1Var2.l6, gw1Var2.c());
                    break;
                }
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                gw1 gw1Var3 = this.b;
                gw1Var3.x7 = booleanValue;
                if (!booleanValue) {
                    gw1Var3.N6();
                    break;
                }
                break;
        }
    }
}
