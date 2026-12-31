// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yg6 extends FrameLayout {
    public static zm4 y;
    public final xo a;
    public final xo b;
    public final wf0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final wue f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public yg6(Context context, wue wueVar) {
        super(context);
        this.w = 0.0f;
        this.f = wueVar;
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        ShapeDrawable I = ave.I(pm.M(42.0f), -1);
        this.d = I;
        wf0Var.setBackground(I);
        wf0Var.u(pm.M(30.0f), pm.M(30.0f));
        boolean z = rf6.a0;
        addView(wf0Var, g2i.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 11.0f, z ? 15.0f : 0.0f, 0.0f));
        xo xoVar = new xo(context, true, true, true);
        this.a = xoVar;
        t43 t43Var = t43.h;
        xoVar.b(0.4f, 350L, t43Var);
        xoVar.setScaleProperty(0.6f);
        xoVar.setTextSize(pm.M(16.0f));
        xoVar.setEllipsizeByGradient(true);
        bwe.U(xoVar, ave.A6, wueVar);
        xoVar.setTypeface(pm.o());
        xoVar.setGravity(rf6.a0 ? 5 : 3);
        xoVar.getDrawable().N = pm.q.x;
        ws7.i(xoVar);
        boolean z2 = rf6.a0;
        addView(xoVar, g2i.d(-1, 22.0f, (z2 ? 5 : 3) | 48, z2 ? 16 : 73, 10.0f, z2 ? 73 : 16, 0.0f));
        xo xoVar2 = new xo(context, true, true, true);
        this.b = xoVar2;
        xoVar2.setScaleProperty(0.6f);
        xoVar2.b(0.4f, 350L, t43Var);
        xoVar2.setTextSize(pm.M(14.0f));
        xoVar2.setEllipsizeByGradient(true);
        bwe.U(xoVar2, ave.u6, wueVar);
        xoVar2.setGravity(rf6.a0 ? 5 : 3);
        boolean z3 = rf6.a0;
        addView(xoVar2, g2i.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 16 : 73, 35.0f, z3 ? 73 : 16, 0.0f));
        wf0Var.setAlpha(this.w);
        xoVar.setAlpha(this.w);
        xoVar2.setAlpha(this.w);
    }

    public final void a(mgc mgcVar, int i, boolean z, boolean z2) {
        String str;
        CharSequence charSequence;
        this.e = z;
        xo xoVar = this.a;
        if (mgcVar != null) {
            if (TextUtils.equals(this.r, mgcVar.emoji) && TextUtils.equals(this.s, mgcVar.title)) {
                charSequence = this.n;
            } else {
                charSequence = mgcVar.title;
                if (!TextUtils.isEmpty(mgcVar.emoji)) {
                    charSequence = wx3.m(mgcVar.emoji + " " + ((Object) charSequence), xoVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = mgcVar.emoji;
                this.s = mgcVar.title;
                this.n = charSequence;
            }
            xoVar.c(charSequence, this.h && !rf6.a0 && z2, true);
        }
        xo xoVar2 = this.b;
        if (mgcVar != null) {
            xoVar2.c(mgcVar.address, this.h && !rf6.a0 && z2, true);
        }
        int i2 = i % 7;
        int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? -1285237 : -12338729 : -7900675 : -13187226 : -12214795 : -868277 : -1351584;
        wf0 wf0Var = this.c;
        if (mgcVar != null && (str = mgcVar.icon) != null) {
            if ("pin".equals(str) || "city".equals(mgcVar.icon) || "country".equals(mgcVar.icon) || mgcVar.icon.startsWith("emoji")) {
                Drawable mutate = getResources().getDrawable("city".equals(mgcVar.icon) ? R.drawable.location_city : "country".equals(mgcVar.icon) ? R.drawable.location_country : R.drawable.pin).mutate();
                bwe.x(this, mutate, ave.Wi, this.f, PorterDuff.Mode.MULTIPLY);
                in2 in2Var = new in2(ave.I(pm.M(42.0f), 0), mutate);
                int M = pm.M(42.0f);
                int M2 = pm.M(42.0f);
                in2Var.h = M;
                in2Var.n = M2;
                int M3 = pm.M(24.0f);
                int M4 = pm.M(24.0f);
                in2Var.e = M3;
                in2Var.f = M4;
                wf0Var.setImageDrawable(in2Var);
            } else {
                wf0Var.p(mgcVar.icon, null, null);
            }
        }
        this.d.getPaint().setColor(i3);
        setWillNotDraw(false);
        setClickable(mgcVar == null);
        ValueAnimator valueAnimator = this.x;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z3 = mgcVar == null;
        final float f = this.w;
        final float f2 = z3 ? 0.0f : 1.0f;
        final long abs = (long) (Math.abs(f - f2) * 150.0f);
        this.x = ValueAnimator.ofFloat(f, f2);
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xg6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                long j = abs;
                float V1 = pm.V1(f, f2, j > 0 ? Math.min(Math.max(elapsedRealtime2 / j, 0.0f), 1.0f) : 1.0f);
                yg6 yg6Var = yg6.this;
                yg6Var.w = V1;
                yg6Var.c.setAlpha(V1);
                yg6Var.a.setAlpha(yg6Var.w);
                yg6Var.b.setAlpha(yg6Var.w);
                yg6Var.invalidate();
            }
        });
        this.x.setDuration(z3 ? Long.MAX_VALUE : abs);
        this.x.start();
        wf0Var.setAlpha(f);
        xoVar.setAlpha(f);
        xoVar2.setAlpha(f);
        try {
            try {
                if (mgcVar == null) {
                    setContentDescription(null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (mgcVar != null && !TextUtils.isEmpty(mgcVar.title)) {
                        sb.append(mgcVar.title);
                    }
                    String str2 = mgcVar != null ? mgcVar.address : null;
                    if (!TextUtils.isEmpty(str2)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append((CharSequence) str2);
                    }
                    setContentDescription(sb.length() > 0 ? sb.toString() : null);
                }
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            setContentDescription(null);
        }
        invalidate();
    }

    public wf0 getImageView() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        zm4 zm4Var = y;
        wue wueVar = this.f;
        if (zm4Var == null) {
            zm4 zm4Var2 = new zm4(getContext(), wueVar);
            y = zm4Var2;
            zm4Var2.setIsSingleCell(true);
        }
        int indexOfChild = getParent() instanceof ViewGroup ? ((ViewGroup) getParent()).indexOfChild(this) : 0;
        zm4 zm4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M = pm.M(56.0f);
        zm4Var3.S = measuredWidth;
        zm4Var3.T = measuredHeight;
        zm4Var3.U = M * (-indexOfChild);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(pm.M(2.0f), qp8.E(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            Paint c = wueVar == null ? null : wueVar.c("paintDivider");
            if (c == null) {
                c = ave.h0;
            }
            canvas.drawLine(rf6.a0 ? 0.0f : pm.M(72.0f), getHeight() - 1, rf6.a0 ? getWidth() - pm.M(72.0f) : getWidth(), getHeight() - 1, c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(64.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
