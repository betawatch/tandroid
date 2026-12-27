// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wd5 implements zfe {
    public final /* synthetic */ c a;
    public final /* synthetic */ wq1 b;
    public final /* synthetic */ xoa c;
    public final /* synthetic */ hh7 d;
    public final /* synthetic */ TL_wallet.walletTransaction e;
    public final /* synthetic */ String f;
    public final /* synthetic */ b g;
    public final /* synthetic */ long h;
    public final /* synthetic */ TLRPC.User i;
    public final /* synthetic */ oe5 j;

    public /* synthetic */ wd5(c cVar, wq1 wq1Var, xoa xoaVar, hh7 hh7Var, TL_wallet.walletTransaction wallettransaction, String str, b bVar, long j, TLRPC.User user, oe5 oe5Var) {
        this.a = cVar;
        this.b = wq1Var;
        this.c = xoaVar;
        this.d = hh7Var;
        this.e = wallettransaction;
        this.f = str;
        this.g = bVar;
        this.h = j;
        this.i = user;
        this.j = oe5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    @Override // zfe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        c cVar = this.a;
        wq1 wq1Var = this.b;
        xoa xoaVar = this.c;
        hh7 hh7Var = this.d;
        TL_wallet.walletTransaction wallettransaction = this.e;
        String str = this.f;
        b bVar = this.g;
        long j = this.h;
        TLRPC.User user = this.i;
        oe5 oe5Var = this.j;
        bjd bjdVar = (bjd) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        if (bjdVar == null) {
            wq1Var.run();
            xoaVar.k(hh7Var, null, false);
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
            bjdVar.data_gasless = null;
        }
        wallettransaction.comment_encrypted_preparing = false;
        String str4 = wallettransaction.comment;
        boolean z2 = wallettransaction.comment_encrypted;
        if (hh7Var != null) {
            TLRPC.MessageAction messageAction = hh7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) messageAction;
                tL_messageActionGramTransfer.comment = str4;
                tL_messageActionGramTransfer.comment_encrypted = z2;
                tL_messageActionGramTransfer.comment_encrypted_preparing = false;
                hh7Var.M1 = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(hh7Var.k);
                xoaVar.getMessagesStorage().o1(arrayList, false, true, false, 0, false, 0, 0L);
                z = false;
                xoaVar.getNotificationCenter().k(q28.o0, Long.valueOf(hh7.E0(hh7Var.k)), cz6.s(hh7Var));
                wallettransaction.gasless = bjdVar.data_gasless == null ? true : z;
                wallettransaction.gaslessMessageBodyHash = bjdVar.gaslessMessageBodyHash;
                wallettransaction.normalMessageBodyHash = bjdVar.normalMessageBodyHash;
                bVar.l();
                bVar.j();
                bjdVar.random_id = j;
                bjdVar.user_id = wp7.w1(cVar.a).u1(user);
                cVar.g0();
                c.V("prepared sendTransfer, sending");
                if (oe5Var != null) {
                    oe5Var.m = true;
                }
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(bjdVar, new oc(z ? (byte) 1 : (byte) 0), new jp1(cVar, wallettransaction, xoaVar, hh7Var, wq1Var, (byte) 4));
            }
        }
        z = false;
        wallettransaction.gasless = bjdVar.data_gasless == null ? true : z;
        wallettransaction.gaslessMessageBodyHash = bjdVar.gaslessMessageBodyHash;
        wallettransaction.normalMessageBodyHash = bjdVar.normalMessageBodyHash;
        bVar.l();
        bVar.j();
        bjdVar.random_id = j;
        bjdVar.user_id = wp7.w1(cVar.a).u1(user);
        cVar.g0();
        c.V("prepared sendTransfer, sending");
        if (oe5Var != null) {
        }
        ConnectionsManager.getInstance(cVar.a).sendRequestTyped(bjdVar, new oc(z ? (byte) 1 : (byte) 0), new jp1(cVar, wallettransaction, xoaVar, hh7Var, wq1Var, (byte) 4));
    }
}
