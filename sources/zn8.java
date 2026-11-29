// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zn8 extends g4a {
    public final /* synthetic */ yb7 f2;
    public final /* synthetic */ w3a[] g2;
    public final /* synthetic */ PremiumPreviewFragment h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, wqb wqbVar, int i2, yb7 yb7Var, w3a[] w3aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, wqbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = yb7Var;
        this.g2 = w3aVarArr;
    }

    @Override // g4a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // g4a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        w3a w3aVar = this.g2[0];
        if (w3aVar != null) {
            this.h2.v0 = null;
            w3aVar.dismiss();
        }
    }
}
