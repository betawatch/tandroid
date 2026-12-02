// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
