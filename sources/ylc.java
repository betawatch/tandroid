// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ylc extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new ylc());
    }

    public static yrc i(TL_wallet.walletTransaction wallettransaction, zlc zlcVar) {
        yrc M = yrc.M(ylc.class);
        xlc xlcVar = new xlc(wallettransaction);
        xlcVar.set(wallettransaction);
        xlcVar.id = wallettransaction.id;
        xlcVar.random_id = wallettransaction.random_id;
        xlcVar.gasless = wallettransaction.gasless;
        xlcVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        xlcVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        xlcVar.nft = wallettransaction.nft;
        M.H = xlcVar;
        M.I = zlcVar;
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        M.m = walletTransactionPeer == null ? null : zlcVar.a(walletTransactionPeer.address);
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof xlc ? ((xlc) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof xlc ? ((xlc) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.D0(wallettransaction, wallettransaction2) || c.D0(wallettransaction3, wallettransaction4);
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((amc) view).h((TL_wallet.walletTransaction) yrcVar.H, (zlc) yrcVar.I, z);
    }

    @Override // xrc
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        Object obj = yrcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = yrcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new amc(i, z6cVar, context);
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        Object obj = yrcVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = yrcVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // xrc
    public final boolean f() {
        return true;
    }
}
