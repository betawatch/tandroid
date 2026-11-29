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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xe6 extends FrameLayout {
    public static xl4 y;
    public final jo a;
    public final jo b;
    public final df0 c;
    public final ShapeDrawable d;
    public boolean e;
    public final wqb f;
    public boolean h;
    public CharSequence n;
    public String r;
    public String s;
    public float w;
    public ValueAnimator x;

    public xe6(Context context, wqb wqbVar) {
        super(context);
        this.w = 0.0f;
        this.f = wqbVar;
        df0 df0Var = new df0(context);
        this.c = df0Var;
        ShapeDrawable K = brb.K(hm.L(42.0f), -1);
        this.d = K;
        df0Var.setBackground(K);
        df0Var.u(hm.L(30.0f), hm.L(30.0f));
        boolean z = nd6.a0;
        addView(df0Var, dve.d(42, 42.0f, (z ? 5 : 3) | 48, z ? 0.0f : 15.0f, 11.0f, z ? 15.0f : 0.0f, 0.0f));
        jo joVar = new jo(context, true, true, true);
        this.a = joVar;
        r53 r53Var = r53.h;
        joVar.b(0.4f, 350L, r53Var);
        joVar.setScaleProperty(0.6f);
        joVar.setTextSize(hm.L(16.0f));
        joVar.setEllipsizeByGradient(true);
        asb.U(joVar, brb.G6, wqbVar);
        joVar.setTypeface(hm.o());
        joVar.setGravity(nd6.a0 ? 5 : 3);
        joVar.getDrawable().N = hm.q.x;
        op7.i(joVar);
        boolean z2 = nd6.a0;
        addView(joVar, dve.d(-1, 22.0f, (z2 ? 5 : 3) | 48, z2 ? 16 : 73, 10.0f, z2 ? 73 : 16, 0.0f));
        jo joVar2 = new jo(context, true, true, true);
        this.b = joVar2;
        joVar2.setScaleProperty(0.6f);
        joVar2.b(0.4f, 350L, r53Var);
        joVar2.setTextSize(hm.L(14.0f));
        joVar2.setEllipsizeByGradient(true);
        asb.U(joVar2, brb.A6, wqbVar);
        joVar2.setGravity(nd6.a0 ? 5 : 3);
        boolean z3 = nd6.a0;
        addView(joVar2, dve.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 16 : 73, 35.0f, z3 ? 73 : 16, 0.0f));
        df0Var.setAlpha(this.w);
        joVar.setAlpha(this.w);
        joVar2.setAlpha(this.w);
    }

    public final void a(TLRPC.TL_messageMediaVenue tL_messageMediaVenue, int i, boolean z, boolean z2) {
        String str;
        CharSequence charSequence;
        this.e = z;
        jo joVar = this.a;
        if (tL_messageMediaVenue != null) {
            if (TextUtils.equals(this.r, tL_messageMediaVenue.emoji) && TextUtils.equals(this.s, tL_messageMediaVenue.title)) {
                charSequence = this.n;
            } else {
                charSequence = tL_messageMediaVenue.title;
                if (!TextUtils.isEmpty(tL_messageMediaVenue.emoji)) {
                    charSequence = uw3.m(tL_messageMediaVenue.emoji + " " + ((Object) charSequence), joVar.getPaint().getFontMetricsInt(), false, null, 0);
                }
                this.r = tL_messageMediaVenue.emoji;
                this.s = tL_messageMediaVenue.title;
                this.n = charSequence;
            }
            joVar.c(charSequence, this.h && !nd6.a0 && z2, true);
        }
        jo joVar2 = this.b;
        if (tL_messageMediaVenue != null) {
            joVar2.c(tL_messageMediaVenue.address, this.h && !nd6.a0 && z2, true);
        }
        int i2 = i % 7;
        int i3 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? -1285237 : -12338729 : -7900675 : -13187226 : -12214795 : -868277 : -1351584;
        df0 df0Var = this.c;
        if (tL_messageMediaVenue != null && (str = tL_messageMediaVenue.icon) != null) {
            if ("pin".equals(str) || "city".equals(tL_messageMediaVenue.icon) || "country".equals(tL_messageMediaVenue.icon) || tL_messageMediaVenue.icon.startsWith("emoji")) {
                Drawable mutate = getResources().getDrawable("city".equals(tL_messageMediaVenue.icon) ? R.drawable.location_city : "country".equals(tL_messageMediaVenue.icon) ? R.drawable.location_country : R.drawable.pin).mutate();
                asb.x(this, mutate, brb.ej, this.f, PorterDuff.Mode.MULTIPLY);
                go2 go2Var = new go2(brb.K(hm.L(42.0f), 0), mutate);
                int L = hm.L(42.0f);
                int L2 = hm.L(42.0f);
                go2Var.h = L;
                go2Var.n = L2;
                int L3 = hm.L(24.0f);
                int L4 = hm.L(24.0f);
                go2Var.e = L3;
                go2Var.f = L4;
                df0Var.setImageDrawable(go2Var);
            } else {
                df0Var.p(tL_messageMediaVenue.icon, null, null);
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
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: we6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                long j = abs;
                float R1 = hm.R1(f, f2, j > 0 ? Math.min(Math.max(elapsedRealtime2 / j, 0.0f), 1.0f) : 1.0f);
                xe6 xe6Var = xe6.this;
                xe6Var.w = R1;
                xe6Var.c.setAlpha(R1);
                xe6Var.a.setAlpha(xe6Var.w);
                xe6Var.b.setAlpha(xe6Var.w);
                xe6Var.invalidate();
            }
        });
        this.x.setDuration(z3 ? Long.MAX_VALUE : abs);
        this.x.start();
        df0Var.setAlpha(f);
        joVar.setAlpha(f);
        joVar2.setAlpha(f);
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

    public df0 getImageView() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xl4 xl4Var = y;
        wqb wqbVar = this.f;
        if (xl4Var == null) {
            xl4 xl4Var2 = new xl4(getContext(), wqbVar);
            y = xl4Var2;
            xl4Var2.setIsSingleCell(true);
        }
        int indexOfChild = getParent() instanceof ViewGroup ? ((ViewGroup) getParent()).indexOfChild(this) : 0;
        xl4 xl4Var3 = y;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int L = hm.L(56.0f);
        xl4Var3.P = measuredWidth;
        xl4Var3.Q = measuredHeight;
        xl4Var3.R = L * (-indexOfChild);
        y.setViewType(4);
        y.updateColors();
        y.f();
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.w) * 255.0f), 31);
        canvas.translate(hm.L(2.0f), um8.D(56.0f, getMeasuredHeight(), 2));
        y.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        if (this.e) {
            Paint d = wqbVar == null ? null : wqbVar.d("paintDivider");
            if (d == null) {
                d = brb.j0;
            }
            canvas.drawLine(nd6.a0 ? 0.0f : hm.L(72.0f), getHeight() - 1, nd6.a0 ? getWidth() - hm.L(72.0f) : getWidth(), getHeight() - 1, d);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(64.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }

    public void setAllowTextAnimation(boolean z) {
        this.h = z;
    }
}
