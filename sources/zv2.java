// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zv2 extends tfe {
    public final /* synthetic */ byte e0 = 1;
    public final /* synthetic */ Object f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv2(bw2 bw2Var, Context context, wie wieVar) {
        super(context, wieVar);
        this.f0 = bw2Var;
    }

    @Override // tfe, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = nm.M(21.0f);
                bw2 bw2Var = (bw2) obj;
                int measuredHeight = (getMeasuredHeight() - bw2Var.Y.getMeasuredHeight()) / 2;
                cg0 cg0Var = bw2Var.Y;
                cg0Var.layout(M, measuredHeight, cg0Var.getMeasuredWidth() + M, bw2Var.Y.getMeasuredHeight() + measuredHeight);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = nm.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((aw8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.A0.getMeasuredHeight()) / 2;
                cg0 cg0Var2 = privacyControlActivity.A0;
                cg0Var2.layout(M2, measuredHeight3, cg0Var2.getMeasuredWidth() + M2, privacyControlActivity.A0.getMeasuredHeight() + measuredHeight3);
                break;
        }
    }

    @Override // tfe, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                bw2 bw2Var = (bw2) obj;
                bw2Var.Y.measure(View.MeasureSpec.makeMeasureSpec(nm.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(30.0f), TLObject.FLAG_30));
                bw2Var.Y.setRoundRadius(nm.M(30.0f));
                break;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((aw8) obj).d;
                privacyControlActivity.A0.measure(View.MeasureSpec.makeMeasureSpec(nm.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(30.0f), TLObject.FLAG_30));
                privacyControlActivity.A0.setRoundRadius(nm.M(30.0f));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv2(aw8 aw8Var, Activity activity) {
        super(activity);
        this.f0 = aw8Var;
    }
}
