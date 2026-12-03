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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yg6 extends FrameLayout {
    public static kn4 y;
    public final un a;
    public final un b;
    public final af0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final rtb f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public yg6(Context context, rtb rtbVar) {
        super(context);
        this.w = 0.0f;
        this.f = rtbVar;
        af0 af0Var = new af0(context);
        this.c = af0Var;
        ShapeDrawable K = wtb.K(ol.M(42.0f), -1);
        this.d = K;
        af0Var.setBackground(K);
        af0Var.u(ol.M(30.0f), ol.M(30.0f));
        boolean z = of6.a0;
        addView(af0Var, sye.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 11.0f, z ? 15.0f : 0.0f, 0.0f));
        un unVar = new un(context, true, true, true);
        this.a = unVar;
        j63 j63Var = j63.h;
        unVar.b(0.4f, 350L, j63Var);
        unVar.setScaleProperty(0.6f);
        unVar.setTextSize(ol.M(16.0f));
        unVar.setEllipsizeByGradient(true);
        uub.U(unVar, wtb.G6, rtbVar);
        unVar.setTypeface(ol.o());
        unVar.setGravity(of6.a0 ? 5 : 3);
        unVar.getDrawable().N = ol.q.x;
        ds7.i(unVar);
        boolean z2 = of6.a0;
        addView(unVar, sye.d(-1, 22.0f, (z2 ? 5 : 3) | 48, z2 ? 16 : 73, 10.0f, z2 ? 73 : 16, 0.0f));
        un unVar2 = new un(context, true, true, true);
        this.b = unVar2;
        unVar2.setScaleProperty(0.6f);
        unVar2.b(0.4f, 350L, j63Var);
        unVar2.setTextSize(ol.M(14.0f));
        unVar2.setEllipsizeByGradient(true);
        uub.U(unVar2, wtb.A6, rtbVar);
        unVar2.setGravity(of6.a0 ? 5 : 3);
        boolean z3 = of6.a0;
        addView(unVar2, sye.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 16 : 73, 35.0f, z3 ? 73 : 16, 0.0f));
        af0Var.setAlpha(this.w);
        unVar.setAlpha(this.w);
        unVar2.setAlpha(this.w);
    }

    public final void a(TLRPC.TL_messageMediaVenue tL_messageMediaVenue, int i, boolean z, boolean z2) {
        String str;
        CharSequence charSequence;
        this.e = z;
        un unVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = sx3.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), unVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            unVar.c(charSequence, this.h && !of6.a0 && z2, true);
        }
        un unVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            unVar2.c(tL_messageMediaVenue.address, this.h && !of6.a0 && z2, true);
        }
        int i2 = i % 7;
        int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? -1285237 : -12338729 : -7900675 : -13187226 : -12214795 : -868277 : -1351584;
        af0 af0Var = this.c;
        if (tL_messageMediaVenue != null && (str = tL_messageMediaVenue.icon) != null) {
            if ("pin".equals(str) || "city".equals(tL_messageMediaVenue.icon) || "country".equals(tL_messageMediaVenue.icon) || tL_messageMediaVenue.icon.startsWith("emoji")) {
                Drawable mutate = getResources().getDrawable("city".equals(tL_messageMediaVenue.icon) ? R.drawable.location_city : "country".equals(tL_messageMediaVenue.icon) ? R.drawable.location_country : R.drawable.pin).mutate();
                uub.x(this, mutate, wtb.ej, this.f, PorterDuff.Mode.MULTIPLY);
                po2 po2Var = new po2(wtb.K(ol.M(42.0f), 0), mutate);
                int M = ol.M(42.0f);
                int M2 = ol.M(42.0f);
                po2Var.h = M;
                po2Var.n = M2;
                int M3 = ol.M(24.0f);
                int M4 = ol.M(24.0f);
                po2Var.e = M3;
                po2Var.f = M4;
                af0Var.setImageDrawable(po2Var);
            } else {
                af0Var.p(tL_messageMediaVenue.icon, null, null);
            }
        }
        this.d.getPaint().setColor(i3);
        setWillNotDraw(false);
        setClickable(tL_messageMediaVenue == null);
        ValueAnimator valueAnimator = this.x;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z3 = tL_messageMediaVenue == null;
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
                float S1 = ol.S1(f, f2, j > 0 ? Math.min(Math.max(elapsedRealtime2 / j, 0.0f), 1.0f) : 1.0f);
                yg6 yg6Var = yg6.this;
                yg6Var.w = S1;
                yg6Var.c.setAlpha(S1);
                yg6Var.a.setAlpha(yg6Var.w);
                yg6Var.b.setAlpha(yg6Var.w);
                yg6Var.invalidate();
            }
        });
        this.x.setDuration(z3 ? Long.MAX_VALUE : abs);
        this.x.start();
        af0Var.setAlpha(f);
        unVar.setAlpha(f);
        unVar2.setAlpha(f);
        try {
            try {
                if (tL_messageMediaVenue == null) {
                    setContentDescription(null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (tL_messageMediaVenue != null && !TextUtils.isEmpty(tL_messageMediaVenue.title)) {
                        sb.append(tL_messageMediaVenue.title);
                    }
                    String str2 = tL_messageMediaVenue != null ? tL_messageMediaVenue.address : null;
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

    public af0 getImageView() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        kn4 kn4Var = y;
        rtb rtbVar = this.f;
        if (kn4Var == null) {
            kn4 kn4Var2 = new kn4(getContext(), rtbVar);
            y = kn4Var2;
            kn4Var2.setIsSingleCell(true);
        }
        int indexOfChild = getParent() instanceof ViewGroup ? ((ViewGroup) getParent()).indexOfChild(this) : 0;
        kn4 kn4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M = ol.M(56.0f);
        kn4Var3.P = measuredWidth;
        kn4Var3.Q = measuredHeight;
        kn4Var3.R = M * (-indexOfChild);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(ol.M(2.0f), np8.D(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            Paint e = rtbVar == null ? null : rtbVar.e("paintDivider");
            if (e == null) {
                e = wtb.j0;
            }
            canvas.drawLine(of6.a0 ? 0.0f : ol.M(72.0f), getHeight() - 1, of6.a0 ? getWidth() - ol.M(72.0f) : getWidth(), getHeight() - 1, e);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(64.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
