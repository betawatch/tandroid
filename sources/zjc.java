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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zjc extends FrameLayout implements c6c {
    public boolean H;
    public ae0 I;
    public float J;
    public boolean K;
    public ValueAnimator L;
    public int M;
    public int N;
    public ValueAnimator O;
    public int P;
    public final int a;
    public final f6c b;
    public bua c;
    public final mi6 d;
    public final jo e;
    public final dt1 f;
    public final ImageView h;
    public boolean n;
    public final hn r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public zjc(int i, f6c f6cVar, Context context) {
        super(context);
        this.r = new hn(360L, this, i83.h);
        this.s = false;
        this.y = false;
        this.H = false;
        this.M = j6c.O8;
        this.P = 0;
        this.a = i;
        this.b = f6cVar;
        setClipChildren(false);
        setClipToPadding(false);
        mi6 mi6Var = new mi6(context, f6cVar);
        this.d = mi6Var;
        mi6Var.setTextSize(1, 14.0f);
        mi6Var.setTypeface(cm.o());
        addView(mi6Var, zdf.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        nkf.a(mi6Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, zdf.e(34, 34, 17));
        jo joVar = new jo(false, false, false);
        this.e = joVar;
        joVar.w(cm.M(11.0f));
        joVar.x(cm.o());
        joVar.N = cm.q.x;
        joVar.b = 17;
        dt1 dt1Var = new dt1(this, context, f6cVar);
        this.f = dt1Var;
        addView(dt1Var, zdf.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        nkf.a(dt1Var);
        h();
    }

    private int getMeasuringWidth() {
        float M = cm.M(16.66f);
        jo joVar = this.e;
        return cm.M(11.0f) + this.d.getMeasuredWidth() + cm.M(11.0f) + (joVar.d > 0.0f ? cm.M(4.66f) + ((int) Math.max(M, joVar.d + cm.M(10.0f))) : 0) + this.P;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        int i = j6c.t6;
        f6c f6cVar = this.b;
        return lq2.f(this.y ? 1.0f : this.J, j6c.u0(i, f6cVar), j6c.u0(j6c.xi, f6cVar));
    }

    private void setLayout(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.xi));
    }

    public final void b(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(false);
        long j2 = this.x;
        long j3 = tL_forumTopic.id;
        boolean z2 = j2 == j3;
        this.x = j3;
        this.h.setVisibility(8);
        mi6 mi6Var = this.d;
        mi6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            spannableStringBuilder.append((CharSequence) (tL_forumTopic.hidden ? "\u200b" : " "));
            mq2 mq2Var = new mq2(R.drawable.msg_filled_general, 0);
            mq2Var.L = 0.66f;
            mq2Var.M = 0.66f;
            spannableStringBuilder.setSpan(mq2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new cn(tL_forumTopic.icon_emoji_id, mi6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        mi6Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, ep7.s1(this.a).p2(j, this.x, null), z2);
        boolean z3 = tL_forumTopic.pinned;
        if (this.s != z3) {
            this.s = z3;
        }
    }

    public final void c() {
        setLayout(false);
        this.x = 0L;
        this.y = true;
        this.h.setVisibility(8);
        mi6 mi6Var = this.d;
        mi6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new mq2(R.drawable.menu_topic_add, 0), 0, 1, 33);
        mi6Var.setText(spannableStringBuilder);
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
            wjc wjcVar = new wjc(getContext());
            wjcVar.b.setColor(j6c.u0(j6c.xi, this.b));
            imageView.setImageDrawable(wjcVar);
            i = 2131753051;
        } else {
            i = 2131754274;
        }
        String M0 = on6.M0(i, null);
        mi6 mi6Var = this.d;
        mi6Var.setText(M0);
        mi6Var.setVisibility(z ? 8 : 0);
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
        float d = this.r.d(this.n);
        if (d > 0.0f) {
            if (this.c == null) {
                this.c = new bua(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.c.a(canvas, d);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e(int i, boolean z, boolean z2) {
        jo joVar = this.e;
        if (i > 0) {
            this.M = z ? j6c.P8 : j6c.O8;
            joVar.t(on6.E(i, ','), z2, true);
        } else {
            this.M = j6c.P8;
            joVar.t("", z2, true);
        }
        if (z2 && this.N < i) {
            ValueAnimator valueAnimator = this.O;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.O = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.O = ofFloat;
            ofFloat.addUpdateListener(new xjc(this, (byte) 0));
            this.O.addListener(new ckb(this, (byte) 16));
            y40.p(2.0f, this.O);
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
        mi6 mi6Var = this.d;
        mi6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        xm6 xm6Var = new xm6(cm.M(42.0f), mi6Var);
        xm6Var.e = 0.95f;
        spannableStringBuilder.setSpan(xm6Var, 0, 1, 33);
        mi6Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void g(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(true);
        long n = gl3.n(tL_forumTopic.from_id);
        boolean z2 = this.x == n;
        this.x = n;
        this.h.setVisibility(8);
        mi6 mi6Var = this.d;
        mi6Var.setVisibility(0);
        ae0 ae0Var = this.I;
        int i = this.a;
        if (ae0Var == null) {
            ae0 ae0Var2 = new ae0(18.0f, i, mi6Var);
            this.I = ae0Var2;
            ae0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject b2 = ep7.s1(i).b2(n);
        if (b2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            ae0 ae0Var3 = this.I;
            ld0 ld0Var = ae0Var3.c;
            ld0Var.o(b2);
            ae0Var3.b.T(b2, ld0Var, null);
            spannableStringBuilder.setSpan(this.I, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) gl3.k(ztc.w0, n));
        mi6Var.setText(TextUtils.ellipsize(spannableStringBuilder, mi6Var.getPaint(), cm.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, ep7.s1(i).p2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        mi6 mi6Var = this.d;
        mi6Var.setTextColor(textColor);
        mi6Var.setEmojiColor(textColor);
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
        int M = cm.M(11.0f);
        int i7 = i6 / 2;
        mi6 mi6Var = this.d;
        mi6Var.layout(M, i7 - (mi6Var.getMeasuredHeight() / 2), mi6Var.getMeasuredWidth() + cm.M(11.0f), (mi6Var.getMeasuredHeight() / 2) + i7);
        float f = this.e.d;
        dt1 dt1Var = this.f;
        if (f > 0.0f) {
            dt1Var.layout(((i5 - cm.M(11.0f)) - this.P) - dt1Var.getMeasuredWidth(), i7 - (dt1Var.getMeasuredHeight() / 2), (i5 - cm.M(11.0f)) - this.P, (dt1Var.getMeasuredHeight() / 2) + i7);
        } else {
            dt1Var.layout(cm.M(4.66f) + mi6Var.getMeasuredWidth() + cm.M(11.0f), i7 - (dt1Var.getMeasuredHeight() / 2), dt1Var.getMeasuredWidth() + cm.M(4.66f) + mi6Var.getMeasuredWidth() + cm.M(11.0f), (dt1Var.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && dt1Var.getLeft() != this.w) {
            dt1Var.setTranslationX((-dt1Var.getLeft()) + this.w);
            dt1Var.animate().translationX(0.0f).setDuration(320L).setInterpolator(i83.h).start();
        }
        this.w = dt1Var.getLeft();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(36.0f), TLObject.FLAG_30));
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
        ofFloat.addUpdateListener(new xjc(this, (byte) 1));
        this.L.addListener(new tsa((byte) 9, this, z));
        this.L.setInterpolator(i83.h);
        this.L.setDuration(320L);
        this.L.start();
    }

    @Override // c6c
    public final void updateColors() {
        try {
            if (this.d != null && this.f != null) {
                h();
            }
            ImageView imageView = this.h;
            if (imageView == null || !(imageView.getDrawable() instanceof wjc)) {
                return;
            }
            wjc wjcVar = (wjc) imageView.getDrawable();
            wjcVar.b.setColor(j6c.u0(j6c.xi, this.b));
            imageView.invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
