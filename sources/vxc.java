// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class vxc extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new vxc());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        wxc wxcVar = (wxc) view;
        iyc iycVar = wxcVar.y0;
        if (iycVar != null) {
            iycVar.h.remove(wxcVar);
        }
        ValueAnimator valueAnimator = wxcVar.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        wxcVar.z0 = 1.0f;
        wxcVar.E.setAlpha(1.0f);
        wxcVar.x0 = (TL_wallet.nftItem) hdcVar.H;
        wxcVar.y0 = (iyc) hdcVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = wxcVar.x0.gift;
        wxcVar.k(false, true, 0.0f);
        wxcVar.i(savedStarGift, true, false);
        iyc iycVar2 = wxcVar.y0;
        if (iycVar2 != null) {
            iycVar2.i(wxcVar);
        }
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        wxc wxcVar = new wxc(i, atbVar, context);
        wxcVar.z0 = 1.0f;
        wxcVar.setStateListAnimator(null);
        wxcVar.setWillNotDraw(false);
        return wxcVar;
    }

    @Override // gdc
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) hdcVar.H).address, ((TL_wallet.nftItem) hdcVar2.H).address);
    }

    @Override // gdc
    public final boolean f() {
        return true;
    }
}
