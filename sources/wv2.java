// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wv2 extends qqb {
    public final /* synthetic */ byte a0 = 1;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv2(yv2 yv2Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.b0 = yv2Var;
    }

    @Override // qqb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = ol.M(21.0f);
                yv2 yv2Var = (yv2) obj;
                int measuredHeight = (getMeasuredHeight() - yv2Var.V.getMeasuredHeight()) / 2;
                af0 af0Var = yv2Var.V;
                af0Var.layout(M, measuredHeight, af0Var.getMeasuredWidth() + M, yv2Var.V.getMeasuredHeight() + measuredHeight);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = ol.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((us8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.x0.getMeasuredHeight()) / 2;
                af0 af0Var2 = privacyControlActivity.x0;
                af0Var2.layout(M2, measuredHeight3, af0Var2.getMeasuredWidth() + M2, privacyControlActivity.x0.getMeasuredHeight() + measuredHeight3);
                break;
        }
    }

    @Override // qqb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                yv2 yv2Var = (yv2) obj;
                yv2Var.V.measure(View.MeasureSpec.makeMeasureSpec(ol.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(30.0f), TLObject.FLAG_30));
                yv2Var.V.setRoundRadius(ol.M(30.0f));
                break;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((us8) obj).d;
                privacyControlActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(ol.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(30.0f), TLObject.FLAG_30));
                privacyControlActivity.x0.setRoundRadius(ol.M(30.0f));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv2(us8 us8Var, Activity activity) {
        super(activity);
        this.b0 = us8Var;
    }
}
