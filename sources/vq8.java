// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vq8 extends q5a {
    public final /* synthetic */ cd7 i2;
    public final /* synthetic */ h5a[] j2;
    public final /* synthetic */ PremiumPreviewFragment k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq8(PremiumPreviewFragment premiumPreviewFragment, PremiumPreviewFragment premiumPreviewFragment2, Activity activity, Integer num, int i, wue wueVar, int i2, cd7 cd7Var, h5a[] h5aVarArr) {
        super(premiumPreviewFragment2, activity, true, num, i, true, wueVar, i2);
        this.k2 = premiumPreviewFragment;
        this.i2 = cd7Var;
        this.j2 = h5aVarArr;
    }

    @Override // q5a
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override // q5a
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        this.i2.a(l, num);
        h5a h5aVar = this.j2[0];
        if (h5aVar != null) {
            this.k2.y0 = null;
            h5aVar.dismiss();
        }
    }
}
