// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn1 implements dw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ wn1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // dw2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                zv1 zv1Var = this.b;
                if (intValue != 0) {
                    zv1Var.od(true);
                    zv1Var.k(num.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    zv1Var.B1 = 0;
                    zv1Var.od(true);
                    zv1Var.getMessagesController().D3(zv1Var.m6, zv1Var.c());
                    break;
                }
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                zv1 zv1Var2 = this.b;
                if (intValue2 != 0) {
                    int i = zv1Var2.C1 - 1;
                    zv1Var2.C1 = i;
                    if (i <= 0) {
                        zv1Var2.getMessagesController().C3(zv1Var2.m6, zv1Var2.c());
                    }
                    zv1Var2.nd(true);
                    zv1Var2.k(num2.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    zv1Var2.C1 = 0;
                    zv1Var2.nd(true);
                    zv1Var2.getMessagesController().C3(zv1Var2.m6, zv1Var2.c());
                    break;
                }
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                zv1 zv1Var3 = this.b;
                zv1Var3.y7 = booleanValue;
                if (!booleanValue) {
                    zv1Var3.M6();
                    break;
                }
                break;
        }
    }
}
