// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xy2 extends w3c {
    public final /* synthetic */ byte e0 = 1;
    public final /* synthetic */ Object f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy2(zy2 zy2Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.f0 = zy2Var;
    }

    @Override // w3c, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = cn.M(21.0f);
                zy2 zy2Var = (zy2) obj;
                int measuredHeight = (getMeasuredHeight() - zy2Var.Y.getMeasuredHeight()) / 2;
                yg0 yg0Var = zy2Var.Y;
                yg0Var.layout(M, measuredHeight, yg0Var.getMeasuredWidth() + M, zy2Var.Y.getMeasuredHeight() + measuredHeight);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = cn.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((r39) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.A0.getMeasuredHeight()) / 2;
                yg0 yg0Var2 = privacyControlActivity.A0;
                yg0Var2.layout(M2, measuredHeight3, yg0Var2.getMeasuredWidth() + M2, privacyControlActivity.A0.getMeasuredHeight() + measuredHeight3);
                break;
        }
    }

    @Override // w3c, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                zy2 zy2Var = (zy2) obj;
                zy2Var.Y.measure(View.MeasureSpec.makeMeasureSpec(cn.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(30.0f), TLObject.FLAG_30));
                zy2Var.Y.setRoundRadius(cn.M(30.0f));
                break;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((r39) obj).d;
                privacyControlActivity.A0.measure(View.MeasureSpec.makeMeasureSpec(cn.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(30.0f), TLObject.FLAG_30));
                privacyControlActivity.A0.setRoundRadius(cn.M(30.0f));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy2(r39 r39Var, Activity activity) {
        super(activity);
        this.f0 = r39Var;
    }
}
