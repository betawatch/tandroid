// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class vac extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new vac());
    }

    public static sgc i(TL_wallet.walletTransaction wallettransaction, wac wacVar) {
        sgc L = sgc.L(vac.class);
        uac uacVar = new uac(wallettransaction);
        uacVar.set(wallettransaction);
        uacVar.id = wallettransaction.id;
        uacVar.random_id = wallettransaction.random_id;
        uacVar.gasless = wallettransaction.gasless;
        uacVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        uacVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        uacVar.nft = wallettransaction.nft;
        L.H = uacVar;
        L.I = wacVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        L.m = walletTransactionPeer == null ? null : wacVar.a(walletTransactionPeer.address);
        return L;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof uac ? ((uac) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof uac ? ((uac) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.z0(wallettransaction, wallettransaction2) || c.z0(wallettransaction3, wallettransaction4);
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ((xac) view).h((TL_wallet.walletTransaction) sgcVar.H, (wac) sgcVar.I, z);
    }

    @Override // rgc
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        Object obj = sgcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = sgcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new xac(i, iwbVar, context);
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        Object obj = sgcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = sgcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // rgc
    public final boolean f() {
        return true;
    }
}
