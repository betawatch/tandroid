// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class z8f extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new z8f());
    }

    public static aff i(TL_wallet.walletTransaction wallettransaction, a9f a9fVar) {
        aff M = aff.M(z8f.class);
        y8f y8fVar = new y8f(wallettransaction);
        y8fVar.set(wallettransaction);
        y8fVar.id = wallettransaction.id;
        y8fVar.random_id = wallettransaction.random_id;
        y8fVar.gasless = wallettransaction.gasless;
        y8fVar.gaslessMessageBodyHash = wallettransaction.gaslessMessageBodyHash;
        y8fVar.normalMessageBodyHash = wallettransaction.normalMessageBodyHash;
        y8fVar.nft = wallettransaction.nft;
        M.H = y8fVar;
        M.I = a9fVar;
        dcd dcdVar = wallettransaction.peer;
        M.m = dcdVar == null ? null : a9fVar.a(dcdVar.address);
        return M;
    }

    public static boolean j(TL_wallet.walletTransaction wallettransaction, TL_wallet.walletTransaction wallettransaction2) {
        TL_wallet.walletTransaction wallettransaction3 = wallettransaction instanceof y8f ? ((y8f) wallettransaction).a : wallettransaction;
        TL_wallet.walletTransaction wallettransaction4 = wallettransaction2 instanceof y8f ? ((y8f) wallettransaction2).a : wallettransaction2;
        return wallettransaction3 == wallettransaction4 || c.D0(wallettransaction, wallettransaction2) || c.D0(wallettransaction3, wallettransaction4);
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ((b9f) view).h((TL_wallet.walletTransaction) affVar.H, (a9f) affVar.I, z);
    }

    @Override // zef
    public final boolean c(aff affVar, aff affVar2) {
        Object obj = affVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = affVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return ((TL_wallet.walletTransaction) obj).equals((TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new b9f(i, wueVar, context);
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        Object obj = affVar.H;
        if (!(obj instanceof TL_wallet.walletTransaction)) {
            return false;
        }
        Object obj2 = affVar2.H;
        if (obj2 instanceof TL_wallet.walletTransaction) {
            return j((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
        }
        return false;
    }

    @Override // zef
    public final boolean f() {
        return true;
    }
}
