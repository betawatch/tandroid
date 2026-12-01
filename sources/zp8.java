// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zp8 extends op8 {
    public final /* synthetic */ byte r = 1;
    public final /* synthetic */ sb9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp8(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override // op8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ysb ysbVar;
        boolean o;
        ysb ysbVar2;
        byte b = this.r;
        sb9 sb9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = gl.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                aq8 aq8Var = (aq8) ((zx0) sb9Var).d;
                aq8Var.g2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, aq8Var.V1);
                canvas.drawRoundRect(rectF, gl.M(8.0f), gl.M(8.0f), aq8Var.g2.f);
                super.dispatchDraw(canvas);
                break;
            default:
                float M = gl.M(10.0f);
                RectF rectF2 = gl.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) sb9Var).c;
                premiumPreviewFragment.T.reset();
                premiumPreviewFragment.T.postScale(1.0f, premiumPreviewFragment.O / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.T.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.S.setLocalMatrix(premiumPreviewFragment.T);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.U);
                ysbVar = ((e) premiumPreviewFragment).resourceProvider;
                if (ysbVar != null) {
                    ysbVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = ysbVar2.b();
                } else {
                    o = ctb.I.o();
                }
                if (o) {
                    float M2 = gl.M(1.0f);
                    premiumPreviewFragment.R.setStrokeWidth(M2);
                    canvas.save();
                    canvas.translate(rectF2.left, rectF2.top);
                    rectF2.offset(-rectF2.left, -rectF2.top);
                    float f = M2 / 2.0f;
                    rectF2.inset(f, f);
                    canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.R);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp8(zx0 zx0Var, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.s = zx0Var;
    }
}
