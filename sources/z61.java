// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z61 implements r16 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c71 b;
    public final /* synthetic */ t61 c;

    public /* synthetic */ z61(c71 c71Var, t61 t61Var, byte b) {
        this.a = b;
        this.b = c71Var;
        this.c = t61Var;
    }

    @Override // r16
    public final void a(int i) {
        byte b = this.a;
        t61 t61Var = this.c;
        c71 c71Var = this.b;
        switch (b) {
            case 0:
                t61Var.b = i;
                c71Var.getMessagesController().k4.h(c71Var.e, c71Var.d);
                pl.X3(c71Var.b);
                break;
            default:
                if (i == 4) {
                    c71Var.d.remove(t61Var);
                    c71Var.Z();
                } else {
                    t61Var.b = i;
                    pl.X3(c71Var.b);
                }
                c71Var.getMessagesController().k4.h(c71Var.e, c71Var.d);
                break;
        }
    }
}
