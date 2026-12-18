// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wc5 implements tvc {
    public final /* synthetic */ c a;
    public final /* synthetic */ eq1 b;
    public final /* synthetic */ noa c;
    public final /* synthetic */ ug7 d;
    public final /* synthetic */ TL_wallet.walletTransaction e;
    public final /* synthetic */ String f;
    public final /* synthetic */ b g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.User i;
    public final /* synthetic */ nd5 j;

    public /* synthetic */ wc5(c cVar, eq1 eq1Var, noa noaVar, ug7 ug7Var, TL_wallet.walletTransaction wallettransaction, String str, b bVar, long j, TLRPC.User user, nd5 nd5Var) {
        this.a = cVar;
        this.b = eq1Var;
        this.c = noaVar;
        this.d = ug7Var;
        this.e = wallettransaction;
        this.f = str;
        this.g = bVar;
        this.h = j;
        this.i = user;
        this.j = nd5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    @Override // tvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        c cVar = this.a;
        eq1 eq1Var = this.b;
        noa noaVar = this.c;
        ug7 ug7Var = this.d;
        TL_wallet.walletTransaction wallettransaction = this.e;
        String str = this.f;
        b bVar = this.g;
        long j = this.h;
        TLRPC.User user = this.i;
        nd5 nd5Var = this.j;
        TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        if (sendtransfer == null) {
            eq1Var.run();
            noaVar.k(ug7Var, null, false);
            if (str3 == null) {
                str3 = "NULL_ERROR";
            }
            c.m("failed sending: ".concat(str3));
            return;
        }
        if (str2 != null) {
            wallettransaction.comment = str2;
            wallettransaction.comment_encrypted = true;
        }
        if (c.b(cVar.y(), str)) {
            sendtransfer.data_gasless = null;
        }
        wallettransaction.comment_encrypted_preparing = false;
        String str4 = wallettransaction.comment;
        boolean z2 = wallettransaction.comment_encrypted;
        if (ug7Var != null) {
            TLRPC.MessageAction messageAction = ug7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageAction;
                tL_messageActionGramTransfer.comment = str4;
                tL_messageActionGramTransfer.comment_encrypted = z2;
                tL_messageActionGramTransfer.comment_encrypted_preparing = false;
                ug7Var.M1 = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(ug7Var.k);
                noaVar.getMessagesStorage().n1(arrayList, false, true, false, 0, false, 0, 0L);
                z = false;
                noaVar.getNotificationCenter().k(v18.o0, Long.valueOf(ug7.B0(ug7Var.k)), ny6.r(ug7Var));
                wallettransaction.gasless = sendtransfer.data_gasless == null ? true : z;
                wallettransaction.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
                wallettransaction.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
                bVar.l();
                bVar.j();
                sendtransfer.random_id = j;
                sendtransfer.user_id = ep7.s1(cVar.a).q1(user);
                cVar.d0();
                c.S("prepared sendTransfer, sending");
                if (nd5Var != null) {
                    nd5Var.m = true;
                }
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(sendtransfer, new tc(z ? (byte) 1 : (byte) 0), new so1(cVar, wallettransaction, noaVar, ug7Var, eq1Var, (byte) 4));
            }
        }
        z = false;
        wallettransaction.gasless = sendtransfer.data_gasless == null ? true : z;
        wallettransaction.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
        wallettransaction.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
        bVar.l();
        bVar.j();
        sendtransfer.random_id = j;
        sendtransfer.user_id = ep7.s1(cVar.a).q1(user);
        cVar.d0();
        c.S("prepared sendTransfer, sending");
        if (nd5Var != null) {
        }
        ConnectionsManager.getInstance(cVar.a).sendRequestTyped(sendtransfer, new tc(z ? (byte) 1 : (byte) 0), new so1(cVar, wallettransaction, noaVar, ug7Var, eq1Var, (byte) 4));
    }
}
