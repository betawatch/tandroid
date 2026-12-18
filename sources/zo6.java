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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zo6 extends FrameLayout {
    public static js4 y;
    public final ko a;
    public final ko b;
    public final xf0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final f6c f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public zo6(Context context, f6c f6cVar) {
        super(context);
        this.w = 0.0f;
        this.f = f6cVar;
        xf0 xf0Var = new xf0(context);
        this.c = xf0Var;
        ShapeDrawable H = j6c.H(cm.M(42.0f), -1);
        this.d = H;
        xf0Var.setBackground(H);
        xf0Var.u(cm.M(30.0f), cm.M(30.0f));
        boolean z = on6.a0;
        addView(xf0Var, zdf.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 11.0f, z ? 15.0f : 0.0f, 0.0f));
        ko koVar = new ko(context, true, true, true);
        this.a = koVar;
        i83 i83Var = i83.h;
        koVar.b(0.4f, 350L, i83Var);
        koVar.setScaleProperty(0.6f);
        koVar.setTextSize(cm.M(16.0f));
        koVar.setEllipsizeByGradient(true);
        m7c.U(koVar, j6c.A6, f6cVar);
        koVar.setTypeface(cm.o());
        koVar.setGravity(on6.a0 ? 5 : 3);
        koVar.getDrawable().N = cm.q.x;
        v18.i(koVar);
        boolean z2 = on6.a0;
        addView(koVar, zdf.d(-1, 22.0f, (z2 ? 5 : 3) | 48, z2 ? 16 : 73, 10.0f, z2 ? 73 : 16, 0.0f));
        ko koVar2 = new ko(context, true, true, true);
        this.b = koVar2;
        koVar2.setScaleProperty(0.6f);
        koVar2.b(0.4f, 350L, i83Var);
        koVar2.setTextSize(cm.M(14.0f));
        koVar2.setEllipsizeByGradient(true);
        m7c.U(koVar2, j6c.u6, f6cVar);
        koVar2.setGravity(on6.a0 ? 5 : 3);
        boolean z3 = on6.a0;
        addView(koVar2, zdf.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 16 : 73, 35.0f, z3 ? 73 : 16, 0.0f));
        xf0Var.setAlpha(this.w);
        koVar.setAlpha(this.w);
        koVar2.setAlpha(this.w);
    }

    public final void a(TLRPC.TL_messageMediaVenue tL_messageMediaVenue, int i, boolean z, boolean z2) {
        String str;
        CharSequence charSequence;
        this.e = z;
        ko koVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = m14.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), koVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            koVar.c(charSequence, this.h && !on6.a0 && z2, true);
        }
        ko koVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            koVar2.c(tL_messageMediaVenue.address, this.h && !on6.a0 && z2, true);
        }
        int i2 = i % 7;
        int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? -1285237 : -12338729 : -7900675 : -13187226 : -12214795 : -868277 : -1351584;
        xf0 xf0Var = this.c;
        if (tL_messageMediaVenue != null && (str = tL_messageMediaVenue.icon) != null) {
            if ("pin".equals(str) || "city".equals(tL_messageMediaVenue.icon) || "country".equals(tL_messageMediaVenue.icon) || tL_messageMediaVenue.icon.startsWith("emoji")) {
                Drawable mutate = getResources().getDrawable("city".equals(tL_messageMediaVenue.icon) ? R.drawable.location_city : "country".equals(tL_messageMediaVenue.icon) ? R.drawable.location_country : R.drawable.pin).mutate();
                m7c.x(this, mutate, j6c.Wi, this.f, PorterDuff.Mode.MULTIPLY);
                pq2 pq2Var = new pq2(j6c.H(cm.M(42.0f), 0), mutate);
                int M = cm.M(42.0f);
                int M2 = cm.M(42.0f);
                pq2Var.h = M;
                pq2Var.n = M2;
                int M3 = cm.M(24.0f);
                int M4 = cm.M(24.0f);
                pq2Var.e = M3;
                pq2Var.f = M4;
                xf0Var.setImageDrawable(pq2Var);
            } else {
                xf0Var.p(tL_messageMediaVenue.icon, null, null);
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
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: yo6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                long j = abs;
                float U1 = cm.U1(f, f2, j > 0 ? Math.min(Math.max(elapsedRealtime2 / j, 0.0f), 1.0f) : 1.0f);
                zo6 zo6Var = zo6.this;
                zo6Var.w = U1;
                zo6Var.c.setAlpha(U1);
                zo6Var.a.setAlpha(zo6Var.w);
                zo6Var.b.setAlpha(zo6Var.w);
                zo6Var.invalidate();
            }
        });
        this.x.setDuration(z3 ? Long.MAX_VALUE : abs);
        this.x.start();
        xf0Var.setAlpha(f);
        koVar.setAlpha(f);
        koVar2.setAlpha(f);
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

    public xf0 getImageView() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        js4 js4Var = y;
        f6c f6cVar = this.f;
        if (js4Var == null) {
            js4 js4Var2 = new js4(getContext(), f6cVar);
            y = js4Var2;
            js4Var2.setIsSingleCell(true);
        }
        int indexOfChild = getParent() instanceof ViewGroup ? ((ViewGroup) getParent()).indexOfChild(this) : 0;
        js4 js4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M = cm.M(56.0f);
        js4Var3.S = measuredWidth;
        js4Var3.T = measuredHeight;
        js4Var3.U = M * (-indexOfChild);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(cm.M(2.0f), wz8.E(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            Paint c = f6cVar == null ? null : f6cVar.c("paintDivider");
            if (c == null) {
                c = j6c.h0;
            }
            canvas.drawLine(on6.a0 ? 0.0f : cm.M(72.0f), getHeight() - 1, on6.a0 ? getWidth() - cm.M(72.0f) : getWidth(), getHeight() - 1, c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(64.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
