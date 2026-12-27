// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class y4e extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new y4e());
    }

    public static zae i(TL_wallet.walletTransaction wallettransaction, z4e z4eVar) {
        zae M = zae.M(y4e.class);
        x4e x4eVar = new x4e(wallettransaction);
        x4eVar.set(wallettransaction);
        x4eVar.id = wallettransaction.id;
        x4eVar.random_id = wallettransaction.random_id;
        x4eVar.gasless = wallettransaction.gasless;
        x4eVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        x4eVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        x4eVar.nft = wallettransaction.nft;
        M.H = x4eVar;
        M.I = z4eVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        M.m = walletTransactionPeer == null ? null : z4eVar.a(walletTransactionPeer.address);
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof x4e ? ((x4e) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof x4e ? ((x4e) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.D0(wallettransaction, wallettransaction2) || c.D0(wallettransaction3, wallettransaction4);
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ((a5e) view).h((TL_wallet.walletTransaction) zaeVar.H, (z4e) zaeVar.I, z);
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        Object obj = zaeVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = zaeVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new a5e(i, bqdVar, context);
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        Object obj = zaeVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = zaeVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // yae
    public final boolean f() {
        return true;
    }
}
