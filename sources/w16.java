// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class w16 implements lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh8 b;

    public /* synthetic */ w16(kh8 kh8Var, byte b) {
        this.a = b;
        this.b = kh8Var;
    }

    @Override // lv2
    public final void accept(Object obj) {
        byte b = this.a;
        kh8 kh8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                kh8Var.o0(num);
                break;
            default:
                kh8Var.n0(num);
                break;
        }
    }
}
