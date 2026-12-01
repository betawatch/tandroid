// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh3 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk3 b;

    public /* synthetic */ xh3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3Var.Q1 = (Long) obj;
                yk3Var.q5();
                break;
            default:
                yk3Var.q4((TL_account.TL_birthday) obj);
                break;
        }
    }
}
