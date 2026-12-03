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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wv extends View implements ptb {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public wv(Activity activity, sm5 sm5Var) {
        super(activity);
        this.b = sm5Var;
        po2 po2Var = new po2(new ColorDrawable(xtb.w0(null, xtb.Hl, false)), xtb.V0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = po2Var;
        po2Var.x = true;
        setBackgroundDrawable(po2Var);
        setImportantForAccessibility(2);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                hashSet.add(Integer.valueOf(xtb.Hl));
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
                hq8.d().f(-ol.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - ol.M(2.0f), hq8.d().e());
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
                sm5 sm5Var = (sm5) this.b;
                int i3 = xtb.Hl;
                ((o) sm5Var).getClass();
                xtb.z1(po2Var, xtb.u0(i3), false);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // ptb
    public final void updateColors() {
        switch (this.a) {
            case 0:
                try {
                    po2 po2Var = (po2) this.c;
                    if (po2Var != null && ((sm5) this.b) != null) {
                        xtb.z1(po2Var, xtb.w0(null, xtb.Hl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
                break;
            default:
                ((Paint) this.b).setColor(xtb.w0(null, xtb.h5, false));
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
