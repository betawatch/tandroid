// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x7f extends FrameLayout implements xue {
    public boolean H;
    public zd0 I;
    public float J;
    public boolean K;
    public ValueAnimator L;
    public int M;
    public int N;
    public ValueAnimator O;
    public int P;
    public final int a;
    public final ave b;
    public vba c;
    public final x76 d;
    public final wo e;
    public final bd f;
    public final ImageView h;
    public boolean n;
    public final un r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public x7f(int i, ave aveVar, Context context) {
        super(context);
        this.r = new un(360L, this, q33.h);
        this.s = false;
        this.y = false;
        this.H = false;
        this.M = eve.O8;
        this.P = 0;
        this.a = i;
        this.b = aveVar;
        setClipChildren(false);
        setClipToPadding(false);
        x76 x76Var = new x76(context, aveVar);
        this.d = x76Var;
        x76Var.setTextSize(1, 14.0f);
        x76Var.setTypeface(pm.o());
        addView(x76Var, f2i.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        bai.a(x76Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, f2i.e(34, 34, 17));
        wo woVar = new wo(false, false, false);
        this.e = woVar;
        woVar.w(pm.M(11.0f));
        woVar.x(pm.o());
        woVar.N = pm.q.x;
        woVar.b = 17;
        bd bdVar = new bd(this, context, aveVar);
        this.f = bdVar;
        addView(bdVar, f2i.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        bai.a(bdVar);
        h();
    }

    private int getMeasuringWidth() {
        float M = pm.M(16.66f);
        wo woVar = this.e;
        return pm.M(11.0f) + this.d.getMeasuredWidth() + pm.M(11.0f) + (woVar.d > 0.0f ? pm.M(4.66f) + ((int) Math.max(M, woVar.d + pm.M(10.0f))) : 0) + this.P;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        int i = eve.t6;
        ave aveVar = this.b;
        return im2.f(this.y ? 1.0f : this.J, eve.u0(i, aveVar), eve.u0(eve.xi, aveVar));
    }

    private void setLayout(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.xi));
    }

    public final void b(long j, xvb xvbVar, boolean z) {
        setLayout(false);
        long j2 = this.x;
        long j3 = xvbVar.id;
        boolean z2 = j2 == j3;
        this.x = j3;
        this.h.setVisibility(8);
        x76 x76Var = this.d;
        x76Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (xvbVar.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            spannableStringBuilder.append((CharSequence) (xvbVar.hidden ? "\u200b" : " "));
            jm2 jm2Var = new jm2(R.drawable.msg_filled_general, 0);
            jm2Var.L = 0.66f;
            jm2Var.M = 0.66f;
            spannableStringBuilder.setSpan(jm2Var, 0, 1, 18);
        } else if (xvbVar.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new pn(xvbVar.icon_emoji_id, x76Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!xvbVar.hidden) {
            spannableStringBuilder.append((CharSequence) xvbVar.title);
        }
        x76Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(xvbVar.unread_count, rd7.w1(this.a).t2(j, this.x, null), z2);
        boolean z3 = xvbVar.pinned;
        if (this.s != z3) {
            this.s = z3;
        }
    }

    public final void c() {
        setLayout(false);
        this.x = 0L;
        this.y = true;
        this.h.setVisibility(8);
        x76 x76Var = this.d;
        x76Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new jm2(R.drawable.menu_topic_add, 0), 0, 1, 33);
        x76Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void d(boolean z, boolean z2, boolean z3) {
        int i;
        setLayout(z2);
        this.x = 0L;
        this.y = false;
        int i2 = z ? 0 : 8;
        ImageView imageView = this.h;
        imageView.setVisibility(i2);
        if (z) {
            u7f u7fVar = new u7f(getContext());
            u7fVar.b.setColor(eve.u0(eve.xi, this.b));
            imageView.setImageDrawable(u7fVar);
            i = 2131753019;
        } else {
            i = 2131754242;
        }
        String M0 = md6.M0(i, null);
        x76 x76Var = this.d;
        x76Var.setText(M0);
        x76Var.setVisibility(z ? 8 : 0);
        setSelected(z3);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float e = this.r.e(this.n);
        if (e > 0.0f) {
            if (this.c == null) {
                this.c = new vba(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.c.a(canvas, e);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e(int i, boolean z, boolean z2) {
        wo woVar = this.e;
        if (i > 0) {
            this.M = z ? eve.P8 : eve.O8;
            woVar.t(md6.E(i, ','), z2, true);
        } else {
            this.M = eve.P8;
            woVar.t("", z2, true);
        }
        if (z2 && this.N < i) {
            ValueAnimator valueAnimator = this.O;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.O = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.O = ofFloat;
            ofFloat.addUpdateListener(new v7f(this, (byte) 0));
            this.O.addListener(new qna(this, (byte) 20));
            b50.p(2.0f, this.O);
            this.O.setDuration(200L);
            this.O.start();
        }
        this.N = i;
        this.f.invalidate();
        if (getMeasuringWidth() != getMeasuredWidth()) {
            requestLayout();
        }
    }

    public final void f() {
        setLayout(false);
        this.x = -1L;
        this.h.setVisibility(8);
        x76 x76Var = this.d;
        x76Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        hc6 hc6Var = new hc6(pm.M(42.0f), x76Var);
        hc6Var.e = 0.95f;
        spannableStringBuilder.setSpan(hc6Var, 0, 1, 33);
        x76Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void g(long j, xvb xvbVar, boolean z) {
        setLayout(true);
        long n = pth.n(xvbVar.from_id);
        boolean z2 = this.x == n;
        this.x = n;
        this.h.setVisibility(8);
        x76 x76Var = this.d;
        x76Var.setVisibility(0);
        zd0 zd0Var = this.I;
        int i = this.a;
        if (zd0Var == null) {
            zd0 zd0Var2 = new zd0(18.0f, i, x76Var);
            this.I = zd0Var2;
            zd0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject f2 = rd7.w1(i).f2(n);
        if (f2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            zd0 zd0Var3 = this.I;
            md0 md0Var = zd0Var3.c;
            md0Var.q(f2);
            zd0Var3.b.S(f2, md0Var, null);
            spannableStringBuilder.setSpan(this.I, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) pth.k(yhf.w0, n));
        x76Var.setText(TextUtils.ellipsize(spannableStringBuilder, x76Var.getPaint(), pm.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(xvbVar.unread_count, rd7.w1(i).t2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        x76 x76Var = this.d;
        x76Var.setTextColor(textColor);
        x76Var.setEmojiColor(textColor);
        this.f.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        ImageView imageView = this.h;
        int measuredWidth = (i5 - imageView.getMeasuredWidth()) / 2;
        int measuredHeight = (i6 - imageView.getMeasuredHeight()) / 2;
        imageView.layout(measuredWidth, measuredHeight, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + measuredHeight);
        int M = pm.M(11.0f);
        int i7 = i6 / 2;
        x76 x76Var = this.d;
        x76Var.layout(M, i7 - (x76Var.getMeasuredHeight() / 2), x76Var.getMeasuredWidth() + pm.M(11.0f), (x76Var.getMeasuredHeight() / 2) + i7);
        float f = this.e.d;
        bd bdVar = this.f;
        if (f > 0.0f) {
            bdVar.layout(((i5 - pm.M(11.0f)) - this.P) - bdVar.getMeasuredWidth(), i7 - (bdVar.getMeasuredHeight() / 2), (i5 - pm.M(11.0f)) - this.P, (bdVar.getMeasuredHeight() / 2) + i7);
        } else {
            bdVar.layout(pm.M(4.66f) + x76Var.getMeasuredWidth() + pm.M(11.0f), i7 - (bdVar.getMeasuredHeight() / 2), bdVar.getMeasuredWidth() + pm.M(4.66f) + x76Var.getMeasuredWidth() + pm.M(11.0f), (bdVar.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && bdVar.getLeft() != this.w) {
            bdVar.setTranslationX((-bdVar.getLeft()) + this.w);
            bdVar.animate().translationX(0.0f).setDuration(320L).setInterpolator(q33.h).start();
        }
        this.w = bdVar.getLeft();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(36.0f), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.n = z;
        invalidate();
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        if (this.K == z) {
            return;
        }
        this.K = z;
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z ? 1.0f : 0.0f);
        this.L = ofFloat;
        ofFloat.addUpdateListener(new v7f(this, (byte) 1));
        this.L.addListener(new qfa(this, z, (byte) 8));
        this.L.setInterpolator(q33.h);
        this.L.setDuration(320L);
        this.L.start();
    }

    @Override // xue
    public final void updateColors() {
        try {
            if (this.d != null && this.f != null) {
                h();
            }
            ImageView imageView = this.h;
            if (imageView == null || !(imageView.getDrawable() instanceof u7f)) {
                return;
            }
            u7f u7fVar = (u7f) imageView.getDrawable();
            u7fVar.b.setColor(eve.u0(eve.xi, this.b));
            imageView.invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
