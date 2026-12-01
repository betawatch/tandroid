// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z45 implements qhc {
    public final /* synthetic */ c a;
    public final /* synthetic */ po1 b;
    public final /* synthetic */ oca c;
    public final /* synthetic */ z77 d;
    public final /* synthetic */ TL_wallet.walletTransaction e;
    public final /* synthetic */ String f;
    public final /* synthetic */ b g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.User i;
    public final /* synthetic */ p55 j;

    public /* synthetic */ z45(c cVar, po1 po1Var, oca ocaVar, z77 z77Var, TL_wallet.walletTransaction wallettransaction, String str, b bVar, long j, TLRPC.User user, p55 p55Var) {
        this.a = cVar;
        this.b = po1Var;
        this.c = ocaVar;
        this.d = z77Var;
        this.e = wallettransaction;
        this.f = str;
        this.g = bVar;
        this.h = j;
        this.i = user;
        this.j = p55Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    @Override // qhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        c cVar = this.a;
        po1 po1Var = this.b;
        oca ocaVar = this.c;
        z77 z77Var = this.d;
        TL_wallet.walletTransaction wallettransaction = this.e;
        String str = this.f;
        b bVar = this.g;
        long j = this.h;
        TLRPC.User user = this.i;
        p55 p55Var = this.j;
        TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        if (sendtransfer == null) {
            po1Var.run();
            ocaVar.k(z77Var, null, false);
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
        if (z77Var != null) {
            TLRPC.MessageAction messageAction = z77Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageAction;
                tL_messageActionGramTransfer.comment = str4;
                tL_messageActionGramTransfer.comment_encrypted = z2;
                tL_messageActionGramTransfer.comment_encrypted_preparing = false;
                z77Var.M1 = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(z77Var.k);
                ocaVar.getMessagesStorage().k1(arrayList, false, true, false, 0, false, 0, 0L);
                z = false;
                ocaVar.getNotificationCenter().k(or7.m0, Long.valueOf(z77.B0(z77Var.k)), nf4.u(z77Var));
                wallettransaction.gasless = sendtransfer.data_gasless == null ? true : z;
                wallettransaction.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
                wallettransaction.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
                bVar.l();
                bVar.j();
                sendtransfer.random_id = j;
                sendtransfer.user_id = fg7.s1(cVar.a).q1(user);
                cVar.d0();
                c.S("prepared sendTransfer, sending");
                if (p55Var != null) {
                    p55Var.m = true;
                }
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(sendtransfer, new hc(z ? (byte) 1 : (byte) 0), new dn1(cVar, wallettransaction, ocaVar, z77Var, po1Var, (byte) 4));
            }
        }
        z = false;
        wallettransaction.gasless = sendtransfer.data_gasless == null ? true : z;
        wallettransaction.gaslessMessageBodyHash = sendtransfer.gaslessMessageBodyHash;
        wallettransaction.normalMessageBodyHash = sendtransfer.normalMessageBodyHash;
        bVar.l();
        bVar.j();
        sendtransfer.random_id = j;
        sendtransfer.user_id = fg7.s1(cVar.a).q1(user);
        cVar.d0();
        c.S("prepared sendTransfer, sending");
        if (p55Var != null) {
        }
        ConnectionsManager.getInstance(cVar.a).sendRequestTyped(sendtransfer, new hc(z ? (byte) 1 : (byte) 0), new dn1(cVar, wallettransaction, ocaVar, z77Var, po1Var, (byte) 4));
    }
}
