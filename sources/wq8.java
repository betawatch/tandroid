// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wq8 extends h5a {
    public final /* synthetic */ PremiumPreviewFragment e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq8(PremiumPreviewFragment premiumPreviewFragment, vq8 vq8Var) {
        super(vq8Var);
        this.e = premiumPreviewFragment;
    }

    @Override // h5a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.y0 = null;
    }
}
