// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wx2 extends b3c {
    public final /* synthetic */ byte e0 = 1;
    public final /* synthetic */ Object f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx2(yx2 yx2Var, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.f0 = yx2Var;
    }

    @Override // b3c, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = cm.M(21.0f);
                yx2 yx2Var = (yx2) obj;
                int measuredHeight = (getMeasuredHeight() - yx2Var.Y.getMeasuredHeight()) / 2;
                xf0 xf0Var = yx2Var.Y;
                xf0Var.layout(M, measuredHeight, xf0Var.getMeasuredWidth() + M, yx2Var.Y.getMeasuredHeight() + measuredHeight);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = cm.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((d39) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.A0.getMeasuredHeight()) / 2;
                xf0 xf0Var2 = privacyControlActivity.A0;
                xf0Var2.layout(M2, measuredHeight3, xf0Var2.getMeasuredWidth() + M2, privacyControlActivity.A0.getMeasuredHeight() + measuredHeight3);
                break;
        }
    }

    @Override // b3c, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                yx2 yx2Var = (yx2) obj;
                yx2Var.Y.measure(View.MeasureSpec.makeMeasureSpec(cm.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(30.0f), TLObject.FLAG_30));
                yx2Var.Y.setRoundRadius(cm.M(30.0f));
                break;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((d39) obj).d;
                privacyControlActivity.A0.measure(View.MeasureSpec.makeMeasureSpec(cm.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(30.0f), TLObject.FLAG_30));
                privacyControlActivity.A0.setRoundRadius(cm.M(30.0f));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx2(d39 d39Var, Activity activity) {
        super(activity);
        this.f0 = d39Var;
    }
}
