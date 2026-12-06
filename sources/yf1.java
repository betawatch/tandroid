// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class yf1 extends FrameLayout implements kvb {
    public final zm E;
    public float F;
    public ValueAnimator G;
    public boolean H;
    public boolean I;
    public final zm J;
    public boolean a;
    public final nvb b;
    public final tta c;
    public final ImageView d;
    public final xj2 e;
    public final ao f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public yf1(Context context, nvb nvbVar) {
        super(context);
        this.a = false;
        this.E = new zm(300L, this, n63.f);
        this.J = new zm(400L, this, n63.h);
        this.b = nvbVar;
        qwb.h(svb.d6, nvbVar, this);
        tta ttaVar = new tta(getContext());
        this.c = ttaVar;
        ttaVar.setTextSize(16);
        qwb.W(ttaVar, svb.G6, nvbVar);
        ttaVar.setEllipsizeByGradient(true);
        addView(ttaVar, n0f.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        xj2 xj2Var = new xj2(ul.M(7.0f), ul.M(1.35f), svb.w0(svb.n6, nvbVar));
        this.e = xj2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(xj2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        xj2Var.setBounds(0, 0, ul.M(14.0f), ul.M(14.0f));
        addView(imageView, n0f.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        ao aoVar = new ao(getContext(), false, true, true);
        this.f = aoVar;
        aoVar.setTextColor(svb.w0(svb.z6, nvbVar));
        aoVar.b(0.4f, 120L, n63.g);
        aoVar.setTextSize(ul.M(13.0f));
        addView(aoVar, n0f.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(R.drawable.msg_link_1).mutate(), context.getDrawable(R.drawable.msg_link_2).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        cg1.I.setColor(svb.w0(svb.Di, nvbVar));
        cg1.J.setColor(svb.w0(svb.V8, nvbVar));
    }

    public final void a(TLRPC.TL_username tL_username, boolean z, boolean z2, long j) {
        this.w = tL_username;
        this.x = z;
        this.y = j;
        invalidate();
        if (this.w == null) {
            this.H = false;
            this.I = false;
            return;
        }
        this.H = tL_username.active;
        byte b = 1;
        this.I = j == 0 && tL_username.editable;
        b(tL_username.username);
        boolean z3 = this.a;
        boolean z4 = this.I;
        ao aoVar = this.f;
        if (z3) {
            aoVar.c(fg6.M0(z4 ? 2131743243 : this.H ? 2131743244 : 2131743242, null), z2, !this.H);
        } else {
            aoVar.c(fg6.M0(z4 ? 2131743247 : this.H ? 2131743248 : 2131743246, null), z2, !this.H);
        }
        boolean z5 = this.H || this.I;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.F, z5 ? 1.0f : 0.0f);
            this.G = ofFloat;
            ofFloat.addUpdateListener(new xf1(this, b));
            this.G.setDuration(120L);
            this.G.setInterpolator(n63.g);
            this.G.start();
            return;
        }
        this.F = z5 ? 1.0f : 0.0f;
        int i = svb.z6;
        nvb nvbVar = this.b;
        int f = qo2.f(this.F, svb.w0(i, nvbVar), svb.w0(svb.n6, nvbVar));
        this.e.b(f);
        aoVar.setTextColor(f);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Di));
        hashSet.add(Integer.valueOf(svb.V8));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.n6));
    }

    public final void b(String str) {
        if (this.I) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        tta ttaVar = this.c;
        if (!isEmpty) {
            ttaVar.l("@" + str, false);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(fg6.M0(2131743245, null));
            spannableString.setSpan(new lr4(svb.H6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            ttaVar.l(spannableStringBuilder, false);
        }
    }

    public String getUsernameEditable() {
        return null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        super.onDraw(canvas);
        float e = this.J.e(false, this.H ? 1.0f : 0.0f);
        Drawable[] drawableArr = this.h;
        if (e < 1.0f) {
            f2 = 0.0f;
            canvas.drawCircle(ul.M(35.0f), ul.M(29.0f), ul.M(16.0f), cg1.J);
            drawableArr[1].setAlpha((int) ((1.0f - e) * 255.0f));
            f = 255.0f;
            drawableArr[1].setBounds(iq1.A(2, ul.M(35.0f), drawableArr[1]), iq1.z(2, ul.M(29.0f), drawableArr[1]), iq1.x(2, ul.M(35.0f), drawableArr[1]), iq1.k(2, ul.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f = 255.0f;
            f2 = 0.0f;
        }
        if (e > f2) {
            Paint paint = cg1.I;
            int i = (int) (e * f);
            paint.setAlpha(i);
            canvas.drawCircle(ul.M(35.0f), ul.M(29.0f), ul.M(16.0f) * e, paint);
            drawableArr[0].setAlpha(i);
            drawableArr[0].setBounds(iq1.A(2, ul.M(35.0f), drawableArr[0]), iq1.z(2, ul.M(29.0f), drawableArr[0]), iq1.x(2, ul.M(35.0f), drawableArr[0]), iq1.k(2, ul.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        float e2 = this.E.e(false, this.x ? 1.0f : f2);
        if (e2 > f2) {
            int alpha = svb.j0.getAlpha();
            svb.j0.setAlpha((int) (alpha * e2));
            canvas.drawRect(ul.M(70.0f), getHeight() - 1, getWidth(), getHeight(), svb.j0);
            svb.j0.setAlpha(alpha);
        }
        Paint paint2 = cg1.K;
        paint2.setColor(svb.x0(null, svb.Ji, false));
        paint2.setAlpha((int) (paint2.getAlpha() * e));
        RectF rectF = ul.P;
        rectF.set(getWidth() - ul.M(37.0f), ul.M(25.0f), getWidth() - ul.M(21.0f), ul.M(27.0f));
        canvas.drawRoundRect(rectF, ul.M(0.3f), ul.M(0.3f), paint2);
        rectF.set(getWidth() - ul.M(37.0f), ul.M(31.0f), getWidth() - ul.M(21.0f), ul.M(33.0f));
        canvas.drawRoundRect(rectF, ul.M(0.3f), ul.M(0.3f), paint2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(58.0f), TLObject.FLAG_30));
    }

    public void setLoading(boolean z) {
        if (this.r != z) {
            this.r = z;
            ValueAnimator valueAnimator = this.s;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            byte b = 0;
            this.d.setVisibility(0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, z ? 1.0f : 0.0f);
            this.s = ofFloat;
            ofFloat.addUpdateListener(new xf1(this, b));
            this.s.addListener(new a8((byte) 12, this, z));
            this.s.setInterpolator(n63.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override // kvb
    public final void updateColors() {
        xj2 xj2Var;
        ao aoVar;
        nvb nvbVar = this.b;
        try {
            cg1.I.setColor(svb.w0(svb.Di, nvbVar));
            cg1.J.setColor(svb.w0(svb.V8, nvbVar));
            ValueAnimator valueAnimator = this.G;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (xj2Var = this.e) != null && (aoVar = this.f) != null) {
                int f = qo2.f(this.F, svb.w0(svb.z6, nvbVar), svb.w0(svb.n6, nvbVar));
                xj2Var.b(f);
                aoVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
