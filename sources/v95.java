// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class v95 implements pbf {
    public final /* synthetic */ c a;
    public final /* synthetic */ qp1 b;
    public final /* synthetic */ oha c;
    public final /* synthetic */ dc7 d;
    public final /* synthetic */ TL_wallet.walletTransaction e;
    public final /* synthetic */ String f;
    public final /* synthetic */ b g;
    public final /* synthetic */ long h;
    public final /* synthetic */ k2d i;
    public final /* synthetic */ na5 j;

    public /* synthetic */ v95(c cVar, qp1 qp1Var, oha ohaVar, dc7 dc7Var, TL_wallet.walletTransaction wallettransaction, String str, b bVar, long j, k2d k2dVar, na5 na5Var) {
        this.a = cVar;
        this.b = qp1Var;
        this.c = ohaVar;
        this.d = dc7Var;
        this.e = wallettransaction;
        this.f = str;
        this.g = bVar;
        this.h = j;
        this.i = k2dVar;
        this.j = na5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    @Override // pbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3) {
        boolean z;
        c cVar = this.a;
        qp1 qp1Var = this.b;
        oha ohaVar = this.c;
        dc7 dc7Var = this.d;
        TL_wallet.walletTransaction wallettransaction = this.e;
        String str = this.f;
        b bVar = this.g;
        long j = this.h;
        k2d k2dVar = this.i;
        na5 na5Var = this.j;
        bfe bfeVar = (bfe) obj;
        String str2 = (String) obj2;
        String str3 = (String) obj3;
        if (bfeVar == null) {
            qp1Var.run();
            ohaVar.k(dc7Var, null, false);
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
            bfeVar.data_gasless = null;
        }
        wallettransaction.comment_encrypted_preparing = false;
        String str4 = wallettransaction.comment;
        boolean z2 = wallettransaction.comment_encrypted;
        if (dc7Var != null) {
            aec aecVar = dc7Var.k.action;
            if (aecVar instanceof mfc) {
                mfc mfcVar = (mfc) aecVar;
                mfcVar.comment = str4;
                mfcVar.comment_encrypted = z2;
                mfcVar.comment_encrypted_preparing = false;
                dc7Var.M1 = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(dc7Var.k);
                ohaVar.getMessagesStorage().p1(arrayList, false, true, false, 0, false, 0, 0L);
                z = false;
                ohaVar.getNotificationCenter().k(ex7.o0, Long.valueOf(dc7.E0(dc7Var.k)), zt6.t(dc7Var));
                wallettransaction.gasless = bfeVar.data_gasless == null ? true : z;
                wallettransaction.gaslessMessageBodyHash = bfeVar.gaslessMessageBodyHash;
                wallettransaction.normalMessageBodyHash = bfeVar.normalMessageBodyHash;
                bVar.l();
                bVar.j();
                bfeVar.random_id = j;
                bfeVar.user_id = mk7.w1(cVar.a).u1(k2dVar);
                cVar.g0();
                c.V("prepared sendTransfer, sending");
                if (na5Var != null) {
                    na5Var.m = true;
                }
                ConnectionsManager.getInstance(cVar.a).sendRequestTyped(bfeVar, new lc(z ? (byte) 1 : (byte) 0), new ao1(cVar, wallettransaction, ohaVar, dc7Var, qp1Var, (byte) 4));
            }
        }
        z = false;
        wallettransaction.gasless = bfeVar.data_gasless == null ? true : z;
        wallettransaction.gaslessMessageBodyHash = bfeVar.gaslessMessageBodyHash;
        wallettransaction.normalMessageBodyHash = bfeVar.normalMessageBodyHash;
        bVar.l();
        bVar.j();
        bfeVar.random_id = j;
        bfeVar.user_id = mk7.w1(cVar.a).u1(k2dVar);
        cVar.g0();
        c.V("prepared sendTransfer, sending");
        if (na5Var != null) {
        }
        ConnectionsManager.getInstance(cVar.a).sendRequestTyped(bfeVar, new lc(z ? (byte) 1 : (byte) 0), new ao1(cVar, wallettransaction, ohaVar, dc7Var, qp1Var, (byte) 4));
    }
}
