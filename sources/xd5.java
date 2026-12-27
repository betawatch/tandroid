// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xd5 implements lhe {
    public final /* synthetic */ c a;
    public final /* synthetic */ xq1 b;
    public final /* synthetic */ wpa c;
    public final /* synthetic */ vh7 d;
    public final /* synthetic */ TL_wallet.walletTransaction e;
    public final /* synthetic */ String f;
    public final /* synthetic */ b g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.User i;
    public final /* synthetic */ pe5 j;

    public /* synthetic */ xd5(c cVar, xq1 xq1Var, wpa wpaVar, vh7 vh7Var, TL_wallet.walletTransaction wallettransaction, String str, b bVar, long j, TLRPC.User user, pe5 pe5Var) {
        this.a = cVar;
        this.b = xq1Var;
        this.c = wpaVar;
        this.d = vh7Var;
        this.e = wallettransaction;
        this.f = str;
        this.g = bVar;
        this.h = j;
        this.i = user;
        this.j = pe5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    @Override // lhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        c cVar = this.a;
        xq1 xq1Var = this.b;
        wpa wpaVar = this.c;
        vh7 vh7Var = this.d;
        TL_wallet.walletTransaction wallettransaction = this.e;
        String str = this.f;
        b bVar = this.g;
        long j = this.h;
        TLRPC.User user = this.i;
        pe5 pe5Var = this.j;
        lkd lkdVar = (lkd) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        if (lkdVar == null) {
            xq1Var.run();
            wpaVar.k(vh7Var, null, false);
            if (str3 == null) {
                str3 = "NULL_ERROR";
            }
            c.o("failed sending: ".concat(str3));
            return;
        }
        if (str2 != null) {
            wallettransaction.comment = str2;
            wallettransaction.comment_encrypted = true;
        }
        if (c.b(cVar.A(), str)) {
            lkdVar.data_gasless = null;
        }
        wallettransaction.comment_encrypted_preparing = false;
        String str4 = wallettransaction.comment;
        boolean z2 = wallettransaction.comment_encrypted;
        if (vh7Var != null) {
            TLRPC.MessageAction messageAction = vh7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageAction;
                tL_messageActionGramTransfer.comment = str4;
                tL_messageActionGramTransfer.comment_encrypted = z2;
                tL_messageActionGramTransfer.comment_encrypted_preparing = false;
                vh7Var.M1 = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(vh7Var.k);
                wpaVar.getMessagesStorage().o1(arrayList, false, true, false, 0, false, 0, 0L);
                z = false;
                wpaVar.getNotificationCenter().k(e38.o0, Long.valueOf(vh7.E0(vh7Var.k)), qz6.s(vh7Var));
                wallettransaction.gasless = lkdVar.data_gasless == null ? true : z;
                wallettransaction.gaslessMessageBodyHash = lkdVar.gaslessMessageBodyHash;
                wallettransaction.normalMessageBodyHash = lkdVar.normalMessageBodyHash;
                bVar.l();
                bVar.j();
                lkdVar.random_id = j;
                lkdVar.user_id = kq7.w1(cVar.a).u1(user);
                cVar.g0();
                c.V("prepared sendTransfer, sending");
                if (pe5Var != null) {
                    pe5Var.m = true;
                }
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(lkdVar, new oc(z ? (byte) 1 : (byte) 0), new kp1(cVar, wallettransaction, wpaVar, vh7Var, xq1Var, (byte) 4));
            }
        }
        z = false;
        wallettransaction.gasless = lkdVar.data_gasless == null ? true : z;
        wallettransaction.gaslessMessageBodyHash = lkdVar.gaslessMessageBodyHash;
        wallettransaction.normalMessageBodyHash = lkdVar.normalMessageBodyHash;
        bVar.l();
        bVar.j();
        lkdVar.random_id = j;
        lkdVar.user_id = kq7.w1(cVar.a).u1(user);
        cVar.g0();
        c.V("prepared sendTransfer, sending");
        if (pe5Var != null) {
        }
        ConnectionsManager.getInstance(cVar.a).sendRequestTyped(lkdVar, new oc(z ? (byte) 1 : (byte) 0), new kp1(cVar, wallettransaction, wpaVar, vh7Var, xq1Var, (byte) 4));
    }
}
