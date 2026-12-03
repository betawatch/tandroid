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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class xv extends View implements ptb {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public Drawable c;

    public xv(Activity activity, tm5 tm5Var) {
        super(activity);
        this.b = tm5Var;
        qo2 qo2Var = new qo2(new ColorDrawable(wtb.w0(null, wtb.Hl, false)), wtb.V0(activity, R.drawable.greydivider_bottom, -16777216));
        this.c = qo2Var;
        qo2Var.x = true;
        setBackgroundDrawable(qo2Var);
        setImportantForAccessibility(2);
    }

    @Override // ptb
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
                hq8.d().f(-pl.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - pl.M(2.0f), hq8.d().e());
                float M = pl.M(18.0f) / 2.0f;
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(12.0f));
                qo2 qo2Var = (qo2) this.c;
                tm5 tm5Var = (tm5) this.b;
                int i3 = wtb.Hl;
                ((o) tm5Var).getClass();
                wtb.z1(qo2Var, wtb.u0(i3), false);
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
                    qo2 qo2Var = (qo2) this.c;
                    if (qo2Var != null && ((tm5) this.b) != null) {
                        wtb.z1(qo2Var, wtb.w0(null, wtb.Hl, false), false);
                        invalidate();
                        break;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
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

    public /* synthetic */ xv(Context context) {
        super(context);
    }
}
