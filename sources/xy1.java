// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xy1 implements zfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xy1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // zfe
    public final void a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        Object obj7 = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj7;
                boolean[] zArr = (boolean[]) obj6;
                nse nseVar = (nse) obj5;
                String str = (String) obj4;
                Boolean bool = (Boolean) obj;
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                float f = ChatActivityEnterView.s9;
                ey1 ey1Var = chatActivityEnterView.r6;
                if (!zArr[0]) {
                    zArr[0] = true;
                    chatActivityEnterView.Q0 = System.currentTimeMillis();
                    nseVar.run();
                    long p3 = chatActivityEnterView.p3(str, new wq1(chatActivityEnterView, bool, num, num2, (byte) 4));
                    chatActivityEnterView.q6 = num.intValue() == 0;
                    an.r(ey1Var);
                    an.i3(ey1Var, p3 + 500);
                    break;
                }
                break;
            case 1:
                c cVar = (c) obj7;
                ege egeVar = (ege) obj6;
                byte[] bArr = (byte[]) obj5;
                qe5 qe5Var = (qe5) obj4;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                int i = cVar.a;
                if (tL_error == null) {
                    cVar.G0(walletState);
                    new ff5(i, c.E(), cVar.A()).q(aee.h(i).e(), bArr, qe5Var, egeVar);
                    cVar.f0();
                    break;
                } else if (!"WALLET_PROOF_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    String str2 = tL_error.text;
                    if (str2 == null) {
                        str2 = "NULL_ERROR";
                    }
                    egeVar.a(str2);
                    break;
                }
                break;
            default:
                vze vzeVar = (vze) obj7;
                c cVar2 = (c) obj6;
                TLRPC.User user = (TLRPC.User) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj;
                ege egeVar2 = (ege) obj3;
                if (!c.b(vzeVar.f, cVar2.A())) {
                    egeVar2.a("WALLET_CHANGED");
                    break;
                } else {
                    cVar2.u0(user, str3, 0L, str4, null, vzeVar.e, null, new jye(vzeVar, egeVar2, (byte) 2), null);
                    break;
                }
        }
    }
}
