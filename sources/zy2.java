// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zy2 extends c5c {
    public final /* synthetic */ byte e0 = 0;
    public final /* synthetic */ Object f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy2(bz2 bz2Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.f0 = bz2Var;
    }

    @Override // c5c, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = cn.M(21.0f);
                bz2 bz2Var = (bz2) obj;
                int measuredHeight = (getMeasuredHeight() - bz2Var.Y.getMeasuredHeight()) / 2;
                yg0 yg0Var = bz2Var.Y;
                yg0Var.layout(M, measuredHeight, yg0Var.getMeasuredWidth() + M, bz2Var.Y.getMeasuredHeight() + measuredHeight);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = cn.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((r49) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.A0.getMeasuredHeight()) / 2;
                yg0 yg0Var2 = privacyControlActivity.A0;
                yg0Var2.layout(M2, measuredHeight3, yg0Var2.getMeasuredWidth() + M2, privacyControlActivity.A0.getMeasuredHeight() + measuredHeight3);
                break;
        }
    }

    @Override // c5c, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                bz2 bz2Var = (bz2) obj;
                bz2Var.Y.measure(View.MeasureSpec.makeMeasureSpec(cn.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(30.0f), TLObject.FLAG_30));
                bz2Var.Y.setRoundRadius(cn.M(30.0f));
                break;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((r49) obj).d;
                privacyControlActivity.A0.measure(View.MeasureSpec.makeMeasureSpec(cn.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(30.0f), TLObject.FLAG_30));
                privacyControlActivity.A0.setRoundRadius(cn.M(30.0f));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy2(r49 r49Var, Activity activity) {
        super(activity);
        this.f0 = r49Var;
    }
}
