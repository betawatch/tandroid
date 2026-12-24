// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class zfd extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new zfd());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        agd agdVar = (agd) view;
        mgd mgdVar = agdVar.C0;
        if (mgdVar != null) {
            mgdVar.h.remove(agdVar);
        }
        ValueAnimator valueAnimator = agdVar.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        agdVar.D0 = 1.0f;
        agdVar.H.setAlpha(1.0f);
        agdVar.B0 = (TL_wallet.nftItem) htcVar.H;
        agdVar.C0 = (mgd) htcVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = agdVar.B0.gift;
        agdVar.k(false, true, 0.0f);
        agdVar.i(savedStarGift, true, false);
        mgd mgdVar2 = agdVar.C0;
        if (mgdVar2 != null) {
            mgdVar2.i(agdVar);
        }
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        agd agdVar = new agd(i, h8cVar, context);
        agdVar.D0 = 1.0f;
        agdVar.setStateListAnimator(null);
        agdVar.setWillNotDraw(false);
        return agdVar;
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) htcVar.H).address, ((TL_wallet.nftItem) htcVar2.H).address);
    }

    @Override // gtc
    public final boolean f() {
        return true;
    }
}
