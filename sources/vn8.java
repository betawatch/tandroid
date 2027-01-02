// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vn8 extends u0a {
    public final /* synthetic */ PremiumPreviewFragment e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vn8(PremiumPreviewFragment premiumPreviewFragment, wh1 wh1Var) {
        super(wh1Var);
        this.e = premiumPreviewFragment;
    }

    @Override // u0a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.y0 = null;
    }
}
