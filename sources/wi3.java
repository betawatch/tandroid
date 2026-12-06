// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi3 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl3 b;

    public /* synthetic */ wi3(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                xl3Var.Q1 = (Long) obj;
                xl3Var.q5();
                break;
            default:
                xl3Var.q4((TL_account.TL_birthday) obj);
                break;
        }
    }
}
