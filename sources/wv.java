// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wv extends View implements otb {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public wv(Activity activity, rm5 rm5Var) {
        super(activity);
        this.b = rm5Var;
        po2 po2Var = new po2(new ColorDrawable(wtb.w0(null, wtb.Hl, false)), wtb.V0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = po2Var;
        po2Var.x = true;
        setBackgroundDrawable(po2Var);
        setImportantForAccessibility(2);
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(wtb.Hl));
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                float measuredWidth = getMeasuredWidth() / 2.0f;
                float measuredHeight = getMeasuredHeight() / 2.0f;
                canvas.drawCircle(measuredWidth, measuredHeight, getMeasuredWidth() / 2.0f, (Paint) this.b);
                gq8.d().f(-ol.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - ol.M(2.0f), gq8.d().e());
                float M = ol.M(18.0f) / 2.0f;
                Drawable drawable = this.c;
                drawable.setBounds((int) (measuredWidth - M), (int) (measuredHeight - M), (int) (measuredWidth + M), (int) (measuredHeight + M));
                drawable.draw(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ol.M(12.0f));
                po2 po2Var = (po2) this.c;
                rm5 rm5Var = (rm5) this.b;
                int i3 = wtb.Hl;
                ((o) rm5Var).getClass();
                wtb.z1(po2Var, wtb.u0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // otb
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    po2 po2Var = (po2) this.c;
                    if (po2Var != null && ((rm5) this.b) != null) {
                        wtb.z1(po2Var, wtb.w0(null, wtb.Hl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(wtb.w0(null, wtb.h5, false));
                invalidate();
                break;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public /* synthetic */ wv(Context context) {
        super(context);
    }
}
