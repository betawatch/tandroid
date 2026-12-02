// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
