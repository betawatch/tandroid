// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yc7 implements kfc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ kp7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yc7(ye7 ye7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = ye7Var;
        this.c = j;
        this.e = eVar;
        this.f = tL_messages_editChatDefaultBannedRights;
        this.b = z;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        kp7 kp7Var = this.d;
        switch (b) {
            case 0:
                ye7 ye7Var = (ye7) kp7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    jk.c0(ye7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                    break;
                } else {
                    ye7Var.getClass();
                    hm.d3(new w97(ye7Var, this.c, (byte) 18), 1000L);
                    break;
                }
            default:
                jxc jxcVar = (jxc) kp7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 == null) {
                    wallettransaction.peer = c.h(jxcVar.f, jxcVar.h, jxcVar.n);
                    wallettransaction.comment = str;
                    wallettransaction.comment_encrypted = z;
                    wallettransaction.date = jxcVar.getConnectionsManager().getCurrentTime();
                    hm.t1(jxcVar.I);
                    ytc.I0(jxcVar.getParentActivity(), jxcVar.getCurrentAccount(), wallettransaction, new bxc(jxcVar, cVar, this.c, (byte) 1), new zwc(jxcVar, (byte) 4), jxcVar.n0(), null, jxcVar.getResourceProvider());
                    hm.d3(new xwc(jxcVar, (byte) 3), 1000L);
                    break;
                } else {
                    jxcVar.e0.setLoading(false);
                    d41.b0(jxcVar).f0(str2, false);
                    break;
                }
        }
    }

    public /* synthetic */ yc7(jxc jxcVar, String str, boolean z, c cVar, long j) {
        this.d = jxcVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
