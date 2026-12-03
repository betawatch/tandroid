// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xe7 implements iic {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ zr7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xe7(yg7 yg7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = yg7Var;
        this.c = j;
        this.e = eVar;
        this.f = tL_messages_editChatDefaultBannedRights;
        this.b = z;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        zr7 zr7Var = this.d;
        switch (b) {
            case 0:
                yg7 yg7Var = (yg7) zr7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    qj.c0(yg7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                    break;
                } else {
                    yg7Var.getClass();
                    ol.e3(new vb7(yg7Var, this.c, (byte) 18), 1000L);
                    break;
                }
            default:
                j0d j0dVar = (j0d) zr7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 == null) {
                    wallettransaction.peer = c.h(j0dVar.f, j0dVar.h, j0dVar.n);
                    wallettransaction.comment = str;
                    wallettransaction.comment_encrypted = z;
                    wallettransaction.date = j0dVar.getConnectionsManager().getCurrentTime();
                    ol.u1(j0dVar.I);
                    xwc.L0(j0dVar.getParentActivity(), j0dVar.getCurrentAccount(), wallettransaction, new a0d(j0dVar, cVar, this.c, (byte) 1), new yzc(j0dVar, (byte) 4), j0dVar.n0(), null, j0dVar.getResourceProvider());
                    ol.e3(new wzc(j0dVar, (byte) 3), 1000L);
                    break;
                } else {
                    j0dVar.e0.setLoading(false);
                    b41.b0(j0dVar).f0(str2, false);
                    break;
                }
        }
    }

    public /* synthetic */ xe7(j0d j0dVar, String str, boolean z, c cVar, long j) {
        this.d = j0dVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
