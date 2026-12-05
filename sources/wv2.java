// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wv2 extends dsb {
    public final /* synthetic */ byte a0 = 1;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv2(yv2 yv2Var, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.b0 = yv2Var;
    }

    @Override // dsb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = pl.M(21.0f);
                yv2 yv2Var = (yv2) obj;
                int measuredHeight = (getMeasuredHeight() - yv2Var.V.getMeasuredHeight()) / 2;
                bf0 bf0Var = yv2Var.V;
                bf0Var.layout(M, measuredHeight, bf0Var.getMeasuredWidth() + M, yv2Var.V.getMeasuredHeight() + measuredHeight);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = pl.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((eu8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.x0.getMeasuredHeight()) / 2;
                bf0 bf0Var2 = privacyControlActivity.x0;
                bf0Var2.layout(M2, measuredHeight3, bf0Var2.getMeasuredWidth() + M2, privacyControlActivity.x0.getMeasuredHeight() + measuredHeight3);
                break;
        }
    }

    @Override // dsb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                yv2 yv2Var = (yv2) obj;
                yv2Var.V.measure(View.MeasureSpec.makeMeasureSpec(pl.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(30.0f), TLObject.FLAG_30));
                yv2Var.V.setRoundRadius(pl.M(30.0f));
                break;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((eu8) obj).d;
                privacyControlActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(pl.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(30.0f), TLObject.FLAG_30));
                privacyControlActivity.x0.setRoundRadius(pl.M(30.0f));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv2(eu8 eu8Var, Activity activity) {
        super(activity);
        this.b0 = eu8Var;
    }
}
