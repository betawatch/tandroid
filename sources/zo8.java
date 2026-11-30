// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zo8 extends f5a {
    public final /* synthetic */ sc7 f2;
    public final /* synthetic */ v4a[] g2;
    public final /* synthetic */ PremiumPreviewFragment h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, trb trbVar, int i2, sc7 sc7Var, v4a[] v4aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, trbVar, i2);
        this.h2 = premiumPreviewFragment;
        this.f2 = sc7Var;
        this.g2 = v4aVarArr;
    }

    @Override // f5a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // f5a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        this.f2.a(l, num);
        v4a v4aVar = this.g2[0];
        if (v4aVar != null) {
            this.h2.v0 = null;
            v4aVar.dismiss();
        }
    }
}
