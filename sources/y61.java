// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class y61 implements h16 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b71 b;
    public final /* synthetic */ s61 c;

    public /* synthetic */ y61(b71 b71Var, s61 s61Var, byte b) {
        this.a = b;
        this.b = b71Var;
        this.c = s61Var;
    }

    @Override // h16
    public final void a(int i) {
        byte b = this.a;
        s61 s61Var = this.c;
        b71 b71Var = this.b;
        switch (b) {
            case 0:
                s61Var.b = i;
                b71Var.getMessagesController().i4.h(b71Var.e, b71Var.d);
                ol.W3(b71Var.b);
                break;
            default:
                if (i == 4) {
                    b71Var.d.remove(s61Var);
                    b71Var.Z();
                } else {
                    s61Var.b = i;
                    ol.W3(b71Var.b);
                }
                b71Var.getMessagesController().i4.h(b71Var.e, b71Var.d);
                break;
        }
    }
}
