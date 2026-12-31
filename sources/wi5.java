// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.method.LinkMovementMethod;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wi5 extends FrameLayout {
    public final ya4 a;
    public final ui5 b;
    public final TextView c;
    public final aa6 d;
    public final wue e;
    public final x96 f;
    public final Paint[] h;
    public ValueAnimator n;

    public wi5(Context context, wue wueVar) {
        super(context);
        this.e = wueVar;
        LinearLayout j = dd8.j(context, 1);
        ya4 ya4Var = new ya4(context, 1, 0, (byte) 1);
        this.a = ya4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i = ave.vk;
        canvas.drawColor(en2.f(0.5f, ave.u0(i, wueVar), ave.u0(ave.b5, wueVar)));
        ya4Var.setBackgroundBitmap(createBitmap);
        lv4 lv4Var = ya4Var.b;
        lv4Var.z = i;
        lv4Var.A = ave.uk;
        lv4Var.b();
        j.addView(ya4Var, g2i.r(ws7.p2, ws7.p2, 1));
        ui5 ui5Var = new ui5(this, context);
        this.b = ui5Var;
        this.h = new Paint[20];
        a(0.0f);
        fya fyaVar = ui5Var.a;
        fyaVar.q = false;
        fyaVar.J = false;
        fyaVar.K = true;
        fyaVar.H = true;
        fyaVar.l = new u12(this, (byte) 3);
        fyaVar.c();
        ya4Var.setStarParticlesView(ui5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        qp8.w(textView, 1, 22.0f);
        int i2 = ave.A6;
        bwe.X(textView, i2, wueVar);
        textView.setGravity(1);
        j.addView(textView, g2i.t(-2, -2, 1, 24, -8, 24, 0));
        x96 x96Var = new x96(this);
        this.f = x96Var;
        aa6 aa6Var = new aa6(context, x96Var, wueVar);
        this.d = aa6Var;
        aa6Var.setTextSize(1, 15.0f);
        aa6Var.setGravity(17);
        bwe.X(aa6Var, i2, wueVar);
        aa6Var.setMovementMethod(LinkMovementMethod.getInstance());
        bwe.G(aa6Var, ave.D6, wueVar);
        aa6Var.setImportantForAccessibility(2);
        j.addView(aa6Var, g2i.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(ui5Var, g2i.e(-1, 234, 48));
        addView(j);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = ave.uk;
        wue wueVar = this.e;
        int u0 = ave.u0(i, wueVar);
        int u02 = ave.u0(ave.vk, wueVar);
        int f2 = en2.f(f, u0, -371690);
        int f3 = en2.f(f, u02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 >= paintArr.length) {
                return;
            }
            paintArr[i2] = new Paint(1);
            paintArr[i2].setColorFilter(new PorterDuffColorFilter(en2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
            i2++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        x96 x96Var = this.f;
        if (x96Var != null) {
            canvas.save();
            aa6 aa6Var = this.d;
            canvas.translate(aa6Var.getLeft(), aa6Var.getTop());
            if (x96Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ya4 ya4Var = this.a;
        ui5 ui5Var = this.b;
        ui5Var.setTranslationY(((ya4Var.getMeasuredHeight() / 2.0f) + ya4Var.getTop()) - (ui5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(iqb iqbVar) {
        setOutlineProvider(new jk((byte) 5));
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -pm.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i = ave.U6;
        wue wueVar = this.e;
        bwe.h(i, wueVar, this);
        this.c.setText(rf6.a0("BoostingBoostsViaGifts", null, 2131753517, new Object[0]));
        String a0 = rf6.a0(null, null, gd2.V(iqbVar) ? 2131753465 : 2131753460, new Object[0]);
        aa6 aa6Var = this.d;
        aa6Var.setText(a0);
        bwe.X(aa6Var, ave.l5, wueVar);
    }

    public void setPaused(boolean z) {
        this.a.setPaused(z);
        this.b.setPaused(z);
    }

    public void setStars(final boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ya4 ya4Var = this.a;
        final float f = ya4Var.b.l;
        final float f2 = z ? 1.0f : 0.0f;
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        pm.r(ya4Var.i0);
        ya4Var.a();
        ya4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: si5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                wi5 wi5Var = wi5.this;
                float[] fArr2 = fArr;
                float f3 = f;
                float f4 = f2;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                wi5Var.a.b.l = pm.V1(f3, f4, floatValue);
                lv4 lv4Var = wi5Var.a.b;
                lv4Var.f = (f5 * 360.0f * (z2 ? 1 : -1)) + lv4Var.f;
                wi5Var.a.b.b();
                wi5Var.a(wi5Var.a.b.l);
            }
        });
        this.n.addListener(new vi5(this, fArr, f, f2, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(t43.h);
        this.n.start();
    }
}
