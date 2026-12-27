// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w81 implements ca6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z81 b;
    public final /* synthetic */ q81 c;

    public /* synthetic */ w81(z81 z81Var, q81 q81Var, byte b) {
        this.a = b;
        this.b = z81Var;
        this.c = q81Var;
    }

    @Override // ca6
    public final void a(int i) {
        byte b = this.a;
        q81 q81Var = this.c;
        z81 z81Var = this.b;
        switch (b) {
            case 0:
                q81Var.b = i;
                z81Var.getMessagesController().n4.h(z81Var.e, z81Var.d);
                an.a4(z81Var.b);
                break;
            default:
                if (i == 4) {
                    z81Var.d.remove(q81Var);
                    z81Var.h0();
                } else {
                    q81Var.b = i;
                    an.a4(z81Var.b);
                }
                z81Var.getMessagesController().n4.h(z81Var.e, z81Var.d);
                break;
        }
    }
}
