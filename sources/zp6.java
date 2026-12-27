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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zp6 extends FrameLayout {
    public static ht4 y;
    public final ip a;
    public final ip b;
    public final vg0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final bqd f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public zp6(Context context, bqd bqdVar) {
        super(context);
        this.w = 0.0f;
        this.f = bqdVar;
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        ShapeDrawable I = fqd.I(an.M(42.0f), -1);
        this.d = I;
        vg0Var.setBackground(I);
        vg0Var.u(an.M(30.0f), an.M(30.0f));
        boolean z = oo6.a0;
        addView(vg0Var, hyg.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 11.0f, z ? 15.0f : 0.0f, 0.0f));
        ip ipVar = new ip(context, true, true, true);
        this.a = ipVar;
        c93 c93Var = c93.h;
        ipVar.b(0.4f, 350L, c93Var);
        ipVar.setScaleProperty(0.6f);
        ipVar.setTextSize(an.M(16.0f));
        ipVar.setEllipsizeByGradient(true);
        hrd.U(ipVar, fqd.A6, bqdVar);
        ipVar.setTypeface(an.o());
        ipVar.setGravity(oo6.a0 ? 5 : 3);
        ipVar.getDrawable().N = an.q.x;
        q28.i(ipVar);
        boolean z2 = oo6.a0;
        addView(ipVar, hyg.d(-1, 22.0f, (z2 ? 5 : 3) | 48, z2 ? 16 : 73, 10.0f, z2 ? 73 : 16, 0.0f));
        ip ipVar2 = new ip(context, true, true, true);
        this.b = ipVar2;
        ipVar2.setScaleProperty(0.6f);
        ipVar2.b(0.4f, 350L, c93Var);
        ipVar2.setTextSize(an.M(14.0f));
        ipVar2.setEllipsizeByGradient(true);
        hrd.U(ipVar2, fqd.u6, bqdVar);
        ipVar2.setGravity(oo6.a0 ? 5 : 3);
        boolean z3 = oo6.a0;
        addView(ipVar2, hyg.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 16 : 73, 35.0f, z3 ? 73 : 16, 0.0f));
        vg0Var.setAlpha(this.w);
        ipVar.setAlpha(this.w);
        ipVar2.setAlpha(this.w);
    }

    public final void a(TLRPC.TL_messageMediaVenue tL_messageMediaVenue, int i, boolean z, boolean z2) {
        String str;
        CharSequence charSequence;
        this.e = z;
        ip ipVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = o24.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), ipVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            ipVar.c(charSequence, this.h && !oo6.a0 && z2, true);
        }
        ip ipVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            ipVar2.c(tL_messageMediaVenue.address, this.h && !oo6.a0 && z2, true);
        }
        int i2 = i % 7;
        int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? -1285237 : -12338729 : -7900675 : -13187226 : -12214795 : -868277 : -1351584;
        vg0 vg0Var = this.c;
        if (tL_messageMediaVenue != null && (str = tL_messageMediaVenue.icon) != null) {
            if ("pin".equals(str) || "city".equals(tL_messageMediaVenue.icon) || "country".equals(tL_messageMediaVenue.icon) || tL_messageMediaVenue.icon.startsWith("emoji")) {
                Drawable mutate = getResources().getDrawable("city".equals(tL_messageMediaVenue.icon) ? R.drawable.location_city : "country".equals(tL_messageMediaVenue.icon) ? R.drawable.location_country : R.drawable.pin).mutate();
                hrd.x(this, mutate, fqd.Wi, this.f, PorterDuff.Mode.MULTIPLY);
                jr2 jr2Var = new jr2(fqd.I(an.M(42.0f), 0), mutate);
                int M = an.M(42.0f);
                int M2 = an.M(42.0f);
                jr2Var.h = M;
                jr2Var.n = M2;
                int M3 = an.M(24.0f);
                int M4 = an.M(24.0f);
                jr2Var.e = M3;
                jr2Var.f = M4;
                vg0Var.setImageDrawable(jr2Var);
            } else {
                vg0Var.p(tL_messageMediaVenue.icon, null, null);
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
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: yp6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                long j = abs;
                float V1 = an.V1(f, f2, j > 0 ? Math.min(Math.max(elapsedRealtime2 / j, 0.0f), 1.0f) : 1.0f);
                zp6 zp6Var = zp6.this;
                zp6Var.w = V1;
                zp6Var.c.setAlpha(V1);
                zp6Var.a.setAlpha(zp6Var.w);
                zp6Var.b.setAlpha(zp6Var.w);
                zp6Var.invalidate();
            }
        });
        this.x.setDuration(z3 ? Long.MAX_VALUE : abs);
        this.x.start();
        vg0Var.setAlpha(f);
        ipVar.setAlpha(f);
        ipVar2.setAlpha(f);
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

    public vg0 getImageView() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ht4 ht4Var = y;
        bqd bqdVar = this.f;
        if (ht4Var == null) {
            ht4 ht4Var2 = new ht4(getContext(), bqdVar);
            y = ht4Var2;
            ht4Var2.setIsSingleCell(true);
        }
        int indexOfChild = getParent() instanceof ViewGroup ? ((ViewGroup) getParent()).indexOfChild(this) : 0;
        ht4 ht4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int M = an.M(56.0f);
        ht4Var3.S = measuredWidth;
        ht4Var3.T = measuredHeight;
        ht4Var3.U = M * (-indexOfChild);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(an.M(2.0f), g09.E(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            Paint c = bqdVar == null ? null : bqdVar.c("paintDivider");
            if (c == null) {
                c = fqd.h0;
            }
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(72.0f), getHeight() - 1, oo6.a0 ? getWidth() - an.M(72.0f) : getWidth(), getHeight() - 1, c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(64.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
