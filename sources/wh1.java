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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class wh1 extends FrameLayout implements e8c {
    public final io H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public boolean L;
    public boolean M;
    public final io N;
    public boolean a;
    public final h8c b;
    public final p5b c;
    public final ImageView d;
    public final tm2 e;
    public final kp f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public wh1(Context context, h8c h8cVar) {
        super(context);
        this.a = false;
        this.H = new io(300L, this, m93.f);
        this.I = true;
        this.N = new io(400L, this, m93.h);
        this.b = h8cVar;
        n9c.h(l8c.X5, h8cVar, this);
        p5b p5bVar = new p5b(getContext());
        this.c = p5bVar;
        p5bVar.setTextSize(16);
        n9c.W(p5bVar, l8c.A6, h8cVar);
        p5bVar.setEllipsizeByGradient(true);
        addView(p5bVar, mgf.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        tm2 tm2Var = new tm2(cn.M(7.0f), cn.M(1.35f), l8c.u0(l8c.h6, h8cVar));
        this.e = tm2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(tm2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        tm2Var.setBounds(0, 0, cn.M(14.0f), cn.M(14.0f));
        addView(imageView, mgf.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        kp kpVar = new kp(getContext(), false, true, true);
        this.f = kpVar;
        kpVar.setTextColor(l8c.u0(l8c.t6, h8cVar));
        kpVar.b(0.4f, 120L, m93.g);
        kpVar.setTextSize(cn.M(13.0f));
        addView(kpVar, mgf.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(R.drawable.msg_link_1).mutate(), context.getDrawable(R.drawable.msg_link_2).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        ai1.L.setColor(l8c.u0(l8c.xi, h8cVar));
        ai1.M.setColor(l8c.u0(l8c.P8, h8cVar));
    }

    public final void a(TLRPC.TL_username tL_username, boolean z, boolean z2, long j) {
        this.w = tL_username;
        this.x = z;
        this.y = j;
        invalidate();
        if (this.w == null) {
            this.L = false;
            this.M = false;
            return;
        }
        this.L = tL_username.active;
        byte b = 1;
        this.M = j == 0 && tL_username.editable;
        b(tL_username.username);
        boolean z3 = this.a;
        boolean z4 = this.M;
        kp kpVar = this.f;
        if (z3) {
            kpVar.c(xo6.M0(z4 ? 2131743092 : this.L ? 2131743093 : 2131743091, null), z2, !this.L);
        } else {
            kpVar.c(xo6.M0(z4 ? 2131743096 : this.L ? 2131743097 : 2131743095, null), z2, !this.L);
        }
        boolean z5 = this.L || this.M;
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.K = null;
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z5 ? 1.0f : 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new vh1(this, b));
            this.K.setDuration(120L);
            this.K.setInterpolator(m93.g);
            this.K.start();
            return;
        }
        this.J = z5 ? 1.0f : 0.0f;
        int i = l8c.t6;
        h8c h8cVar = this.b;
        int f = or2.f(this.J, l8c.u0(i, h8cVar), l8c.u0(l8c.h6, h8cVar));
        this.e.b(f);
        kpVar.setTextColor(f);
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.xi));
        hashSet.add(Integer.valueOf(l8c.P8));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.h6));
    }

    public final void b(String str) {
        if (this.M) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        p5b p5bVar = this.c;
        if (!isEmpty) {
            p5bVar.l("@" + str, false);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(xo6.M0(2131743094, null));
            spannableString.setSpan(new fx4(l8c.B6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            p5bVar.l(spannableStringBuilder, false);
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
        float f3 = this.N.f(false, this.L ? 1.0f : 0.0f);
        Drawable[] drawableArr = this.h;
        if (f3 < 1.0f) {
            f2 = 0.0f;
            canvas.drawCircle(cn.M(35.0f), cn.M(29.0f), cn.M(16.0f), ai1.M);
            drawableArr[1].setAlpha((int) ((1.0f - f3) * 255.0f));
            f = 255.0f;
            drawableArr[1].setBounds(ds1.z(2, cn.M(35.0f), drawableArr[1]), ds1.y(2, cn.M(29.0f), drawableArr[1]), ds1.w(2, cn.M(35.0f), drawableArr[1]), ds1.j(2, cn.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f = 255.0f;
            f2 = 0.0f;
        }
        if (f3 > f2) {
            Paint paint = ai1.L;
            int i = (int) (f3 * f);
            paint.setAlpha(i);
            canvas.drawCircle(cn.M(35.0f), cn.M(29.0f), cn.M(16.0f) * f3, paint);
            drawableArr[0].setAlpha(i);
            drawableArr[0].setBounds(ds1.z(2, cn.M(35.0f), drawableArr[0]), ds1.y(2, cn.M(29.0f), drawableArr[0]), ds1.w(2, cn.M(35.0f), drawableArr[0]), ds1.j(2, cn.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        float f4 = this.H.f(false, this.x ? 1.0f : f2);
        if (f4 > f2) {
            int alpha = l8c.h0.getAlpha();
            l8c.h0.setAlpha((int) (alpha * f4));
            canvas.drawRect(cn.M(70.0f), getHeight() - 1, getWidth(), getHeight(), l8c.h0);
            l8c.h0.setAlpha(alpha);
        }
        if (this.I) {
            Paint paint2 = ai1.N;
            paint2.setColor(l8c.v0(null, l8c.Di, false));
            paint2.setAlpha((int) (paint2.getAlpha() * f3));
            RectF rectF = cn.P;
            rectF.set(getWidth() - cn.M(37.0f), cn.M(25.0f), getWidth() - cn.M(21.0f), cn.M(27.0f));
            canvas.drawRoundRect(rectF, cn.M(0.3f), cn.M(0.3f), paint2);
            rectF.set(getWidth() - cn.M(37.0f), cn.M(31.0f), getWidth() - cn.M(21.0f), cn.M(33.0f));
            canvas.drawRoundRect(rectF, cn.M(0.3f), cn.M(0.3f), paint2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(58.0f), TLObject.FLAG_30));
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
            ofFloat.addUpdateListener(new vh1(this, b));
            this.s.addListener(new a8((byte) 11, this, z));
            this.s.setInterpolator(m93.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override // e8c
    public final void updateColors() {
        tm2 tm2Var;
        kp kpVar;
        h8c h8cVar = this.b;
        try {
            ai1.L.setColor(l8c.u0(l8c.xi, h8cVar));
            ai1.M.setColor(l8c.u0(l8c.P8, h8cVar));
            ValueAnimator valueAnimator = this.K;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (tm2Var = this.e) != null && (kpVar = this.f) != null) {
                int f = or2.f(this.J, l8c.u0(l8c.t6, h8cVar), l8c.u0(l8c.h6, h8cVar));
                tm2Var.b(f);
                kpVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
