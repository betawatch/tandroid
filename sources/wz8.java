// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wz8 extends View {
    public static final /* synthetic */ int r = 0;
    public final RectF a;
    public final TextPaint b;
    public final Paint c;
    public final ValueAnimator d;
    public final float[] e;
    public final b28 f;
    public boolean h;
    public final /* synthetic */ ProfileActivity n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.n = profileActivity;
        this.a = new RectF();
        this.e = new float[]{0.0f, 1.0f};
        b28 adapter = profileActivity.o0.getAdapter();
        this.f = adapter;
        setVisibility(8);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        textPaint.setColor(-1);
        textPaint.setTypeface(Typeface.SANS_SERIF);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(am.O(15.0f));
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(637534208);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.setInterpolator(r63.j);
        ofFloat.addUpdateListener(new ue6(this, (byte) 28));
        ofFloat.addListener(new ri4((byte) 25, this, profileActivity.n1));
        profileActivity.o0.b(new dk2(this, (byte) 1));
        adapter.a.registerObserver(new b73(this, (byte) 2));
    }

    public final void a(boolean z) {
        a aVar;
        int i;
        a aVar2;
        ProfileActivity profileActivity = this.n;
        if (z) {
            vz8 vz8Var = profileActivity.N;
            vz8Var.K = vz8Var.M;
            vz8Var.L = vz8Var.N;
            vz8Var.O = 0.0f;
            vz8Var.P = 1;
        }
        profileActivity.N.invalidate();
        float measureText = this.b.measureText(((String) this.f.d(profileActivity.o0.getCurrentItem())).toString());
        float measuredWidth = getMeasuredWidth() - am.M(54.0f);
        RectF rectF = this.a;
        rectF.right = measuredWidth;
        rectF.left = measuredWidth - (am.O(16.0f) + measureText);
        aVar = ((e) profileActivity).actionBar;
        if (aVar != null) {
            aVar2 = ((e) profileActivity).actionBar;
            if (aVar2.getOccupyStatusBar()) {
                i = am.m;
                float M = am.M(15.0f) + i;
                rectF.top = M;
                rectF.bottom = M + am.M(26.0f);
                setPivotX(rectF.centerX());
                setPivotY(rectF.centerY());
                invalidate();
            }
        }
        i = 0;
        float M2 = am.M(15.0f) + i;
        rectF.top = M2;
        rectF.bottom = M2 + am.M(26.0f);
        setPivotX(rectF.centerX());
        setPivotY(rectF.centerY());
        invalidate();
    }

    public final void b(float f) {
        ProfileActivity profileActivity = this.n;
        boolean z = profileActivity.q2 && profileActivity.o0.getRealCount() > 20;
        if (z != this.h) {
            this.h = z;
            ValueAnimator valueAnimator = this.d;
            valueAnimator.cancel();
            float animatedFraction = valueAnimator.getAnimatedFraction();
            float[] fArr = this.e;
            float V1 = am.V1(animatedFraction, fArr);
            if (f <= 0.0f) {
                valueAnimator.setDuration(0L);
            } else if (z) {
                valueAnimator.setDuration((long) (((1.0f - V1) * 250.0f) / f));
            } else {
                valueAnimator.setDuration((long) ((250.0f * V1) / f));
            }
            fArr[0] = V1;
            fArr[1] = z ? 1.0f : 0.0f;
            valueAnimator.start();
        }
    }

    public final void c() {
        ey8 ey8Var;
        ProfileActivity profileActivity = this.n;
        if (profileActivity.T0 == null || (ey8Var = profileActivity.o0) == null || !profileActivity.q2) {
            return;
        }
        int realPosition = ey8Var.getRealPosition();
        xta xtaVar = profileActivity.T0;
        if (realPosition == 0) {
            xtaVar.u(33);
            profileActivity.T0.S(36);
        } else {
            xtaVar.S(33);
            profileActivity.T0.u(36);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float O = am.O(12.0f);
        Paint paint = this.c;
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, O, O, paint);
        canvas.drawText(((String) this.f.d(this.n.o0.getCurrentItem())).toString(), rectF.centerX(), am.O(18.5f) + rectF.top, this.b);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        a(false);
    }
}
