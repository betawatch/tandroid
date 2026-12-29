// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z06 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ byte a0 = 0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z06(h16 h16Var, Context context, ule uleVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, uleVar, context);
        this.b0 = h16Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a0) {
            case 1:
                super.onAttachedToWindow();
                qi6.a((axe) ((odf) this.b0).k);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a0) {
            case 1:
                super.onDetachedFromWindow();
                qi6.m.remove((axe) ((odf) this.b0).k);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        switch (this.a0) {
            case 0:
                h16 h16Var = (h16) this.b0;
                if (this == h16Var.H && (i3 = h16Var.p0) > 0) {
                    i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
                }
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z06(odf odfVar, ContextThemeWrapper contextThemeWrapper) {
        super(0, 0, null, contextThemeWrapper);
        this.b0 = odfVar;
    }
}
