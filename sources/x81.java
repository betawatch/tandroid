// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x81 implements ea6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a91 b;
    public final /* synthetic */ r81 c;

    public /* synthetic */ x81(a91 a91Var, r81 r81Var, byte b) {
        this.a = b;
        this.b = a91Var;
        this.c = r81Var;
    }

    @Override // ea6
    public final void a(int i) {
        byte b = this.a;
        r81 r81Var = this.c;
        a91 a91Var = this.b;
        switch (b) {
            case 0:
                r81Var.b = i;
                a91Var.getMessagesController().n4.h(a91Var.e, a91Var.d);
                an.a4(a91Var.b);
                break;
            default:
                if (i == 4) {
                    a91Var.d.remove(r81Var);
                    a91Var.h0();
                } else {
                    r81Var.b = i;
                    an.a4(a91Var.b);
                }
                a91Var.getMessagesController().n4.h(a91Var.e, a91Var.d);
                break;
        }
    }
}
