// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class v9c extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new v9c());
    }

    public static rfc i(TL_wallet.walletTransaction wallettransaction, w9c w9cVar) {
        rfc L = rfc.L(v9c.class);
        u9c u9cVar = new u9c(wallettransaction);
        u9cVar.set(wallettransaction);
        u9cVar.id = wallettransaction.id;
        u9cVar.random_id = wallettransaction.random_id;
        u9cVar.gasless = wallettransaction.gasless;
        u9cVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        u9cVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        u9cVar.nft = wallettransaction.nft;
        L.H = u9cVar;
        L.I = w9cVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        L.m = walletTransactionPeer == null ? null : w9cVar.a(walletTransactionPeer.address);
        return L;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof u9c ? ((u9c) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof u9c ? ((u9c) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.z0(wallettransaction, wallettransaction2) || c.z0(wallettransaction3, wallettransaction4);
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((x9c) view).h((TL_wallet.walletTransaction) rfcVar.H, (w9c) rfcVar.I, z);
    }

    @Override // qfc
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        Object obj = rfcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = rfcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new x9c(i, hvbVar, context);
    }

    @Override // qfc
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        Object obj = rfcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = rfcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // qfc
    public final boolean f() {
        return true;
    }
}
