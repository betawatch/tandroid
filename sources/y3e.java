// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y3e extends FrameLayout implements ypd {
    public boolean H;
    public boolean I;
    public int J;
    public SpannableStringBuilder K;
    public SpannableStringBuilder L;
    public int M;
    public boolean N;
    public boolean O;
    public float P;
    public ValueAnimator Q;
    public long R;
    public boolean S;
    public boolean T;
    public un6 U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final bqd b;
    public float b0;
    public jua c;
    public boolean c0;
    public final h7 d;
    public ValueAnimator d0;
    public final FrameLayout.LayoutParams e;
    public final hp f;
    public final ya1 h;
    public final vg0 n;
    public r3e r;
    public final je0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public y3e(int i, bqd bqdVar, Context context) {
        super(context);
        this.H = false;
        this.I = false;
        this.J = fqd.O8;
        this.P = 1.0f;
        this.R = 0L;
        this.S = false;
        this.T = false;
        this.a = i;
        this.b = bqdVar;
        h7 h7Var = new h7(this, context);
        this.d = h7Var;
        h7Var.setWillNotDraw(false);
        h7Var.setOrientation(1);
        addView(h7Var, hyg.d(-1, -1.0f, q28.D1, 1.0f, 0.0f, 0.0f, 0.0f));
        y4h.a(h7Var);
        hp hpVar = new hp(false, false, false);
        this.f = hpVar;
        hpVar.w(an.M(11.0f));
        hpVar.x(an.o());
        hpVar.u(fqd.u0(fqd.Q8, bqdVar));
        hpVar.N = an.q.x;
        hpVar.b = 17;
        ya1 ya1Var = new ya1(this, context, bqdVar);
        this.h = ya1Var;
        ya1Var.setWillNotDraw(false);
        ya1Var.setPadding(0, an.M(4.0f), 0, 0);
        h7Var.addView(ya1Var, hyg.r(-1, -2, 17));
        vg0 vg0Var = new vg0(context);
        this.n = vg0Var;
        FrameLayout.LayoutParams e = hyg.e(34, 34, 17);
        this.e = e;
        ya1Var.addView(vg0Var, e);
        this.s = new je0((bqd) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int u0 = fqd.u0(fqd.t6, bqdVar);
        int i2 = fqd.xi;
        textView.setTextColor(fr2.f(this.b0, u0, fqd.u0(i2, bqdVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(an.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        h7Var.addView(textView, hyg.t(-1, -2, 17, 4, 0, 4, 0));
        h7Var.setPadding(0, 0, 0, an.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable Z = fqd.Z(an.M(2.33f), fqd.u0(i2, bqdVar));
        drd M = hrd.M(i2);
        imageView.setBackground(Z);
        hrd.j(imageView, Z, M, null, bqdVar);
        addView(imageView, hyg.d(6, -1.0f, q28.z1, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-an.M(3.0f));
        imageView.setVisibility(8);
    }

    private void setLayout(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        this.n.setRoundRadius(an.M(z ? 36.0f : 3.0f));
        this.h.setPadding(0, an.M(z ? 7.0f : 4.0f), 0, 0);
        int M = z ? an.M(28.0f) : an.M(30.0f);
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        layoutParams.height = z ? an.M(28.0f) : an.M(30.0f);
    }

    public final void a(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(false);
        long j2 = this.R;
        long j3 = tL_forumTopic.id;
        boolean z2 = j2 == j3;
        this.T = false;
        this.R = j3;
        this.S = false;
        String str = tL_forumTopic.title;
        TextView textView = this.w;
        textView.setText(str);
        textView.setVisibility(0);
        int i = tL_forumTopic.id;
        vg0 vg0Var = this.n;
        if (i == 1) {
            this.T = true;
            vg0Var.c();
            vg0Var.setAnimatedEmojiDrawable(null);
            vg0Var.setImageResource(R.drawable.msg_filled_general);
            vg0Var.setScaleX(0.66f);
            vg0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            vg0Var.c();
            vg0Var.setAnimatedEmojiDrawable(pn.m(aee.w0, tL_forumTopic.icon_emoji_id, null, 3));
            vg0Var.setScaleX(1.0f);
            vg0Var.setScaleY(1.0f);
        } else {
            vg0Var.setAnimatedEmojiDrawable(null);
            vg0Var.setImageDrawable(ix4.e(tL_forumTopic));
            vg0Var.setScaleX(1.0f);
            vg0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        d(tL_forumTopic.unread_count, wp7.w1(this.a).t2(j, tL_forumTopic.id, null), tL_forumTopic.unread_mentions_count > 0, tL_forumTopic.unread_reactions_count > 0, z2);
        boolean z3 = tL_forumTopic.pinned;
        if (this.I != z3) {
            this.I = z3;
        }
        h();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.t6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.T = true;
        this.S = true;
        String M0 = oo6.M0(2131747885, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        vg0 vg0Var = this.n;
        vg0Var.c();
        vg0Var.setAnimatedEmojiDrawable(null);
        vg0Var.setImageResource(R.drawable.emoji_tabs_new3);
        vg0Var.setScaleX(1.0f);
        vg0Var.setScaleY(1.0f);
        setSelected(z2);
        g();
        h();
        d(0, true, false, false, false);
        if (this.I) {
            this.I = false;
        }
    }

    public final void c(boolean z, boolean z2, boolean z3) {
        setLayout(z2);
        this.R = -1L;
        this.T = true;
        this.S = false;
        String M0 = oo6.M0(z ? 2131753019 : 2131754241, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(z ? 8 : 0);
        vg0 vg0Var = this.n;
        vg0Var.c();
        vg0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            r3e r3eVar = new r3e(getContext());
            r3eVar.b.setColor(fqd.u0(fqd.xi, this.b));
            vg0Var.setImageDrawable(r3eVar);
            this.r = r3eVar;
        } else {
            vg0Var.setImageResource(R.drawable.other_chats);
            this.r = null;
        }
        vg0Var.setScaleX(1.0f);
        vg0Var.setScaleY(1.0f);
        setSelected(z3);
        g();
        h();
        d(0, true, false, false, false);
        if (this.I) {
            this.I = false;
        }
    }

    public final void d(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        hp hpVar = this.f;
        byte b = 1;
        if (z3) {
            this.J = fqd.T5;
            SpannableStringBuilder spannableStringBuilder = this.L;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                gr2 gr2Var = new gr2(R.drawable.mini_like_filled, 0);
                gr2Var.L = 0.8f;
                gr2Var.M = 0.8f;
                gr2Var.K = 0.5f;
                gr2Var.r = -an.M(3.0f);
                gr2Var.s = 0.0f;
                spannableStringBuilder.setSpan(gr2Var, 0, spannableStringBuilder.length(), 33);
                this.L = spannableStringBuilder;
            }
            hpVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            this.J = z ? fqd.P8 : fqd.O8;
            SpannableStringBuilder spannableStringBuilder2 = this.K;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                gr2 gr2Var2 = new gr2(R.drawable.mini_mention_filled_16, 0);
                gr2Var2.L = 0.8f;
                gr2Var2.M = 0.8f;
                gr2Var2.K = 0.5f;
                gr2Var2.r = -an.M(3.0f);
                gr2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(gr2Var2, 0, 1, 33);
                this.K = spannableStringBuilder2;
            }
            hpVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            this.J = z ? fqd.P8 : fqd.O8;
            hpVar.t(oo6.E(i, ','), z4, true);
        } else {
            this.J = fqd.P8;
            hpVar.t("", z4, true);
        }
        if (z4 && (this.M < i || ((!this.N && z2) || (!this.O && z3)))) {
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new w3e(this, b));
            this.Q.addListener(new xbb(this, (byte) 20));
            w50.p(2.0f, this.Q);
            this.Q.setDuration(200L);
            this.Q.start();
        }
        this.M = i;
        this.N = z2;
        this.O = z3;
        this.h.invalidate();
    }

    public final void e() {
        setLayout(false);
        this.R = -1L;
        this.T = true;
        this.S = false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        int M = an.M(38.0f);
        TextView textView = this.w;
        xn6 xn6Var = new xn6(M, textView);
        xn6Var.e = 0.75f;
        spannableStringBuilder.setSpan(xn6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        vg0 vg0Var = this.n;
        vg0Var.c();
        vg0Var.setAnimatedEmojiDrawable(null);
        un6 un6Var = this.U;
        if (un6Var == null) {
            bqd bqdVar = this.b;
            un6 un6Var2 = new un6(bqdVar);
            this.U = un6Var2;
            un6Var2.k(38.0f);
            this.U.setCallback(vg0Var);
            int u0 = fqd.u0(fqd.t6, bqdVar);
            this.U.h(fqd.q1(0.15f, u0), fqd.q1(0.5f, u0), fqd.q1(0.6f, u0), fqd.q1(0.15f, u0));
            un6Var = this.U;
            un6Var.n = false;
        }
        vg0Var.setImageDrawable(un6Var);
        vg0Var.setScaleX(1.0f);
        vg0Var.setScaleY(1.0f);
        setSelected(false);
        g();
        d(0, true, false, false, false);
        if (this.I) {
            this.I = false;
        }
        h();
    }

    public final void f(TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(true);
        this.S = false;
        this.T = false;
        long n = cm3.n(tL_forumTopic.from_id);
        boolean z2 = n == this.R;
        this.R = n;
        String k = cm3.k(aee.w0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        vg0 vg0Var = this.n;
        je0 je0Var = this.s;
        int i = this.a;
        if (n >= 0) {
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(n));
            je0Var.q(b2);
            vg0Var.g(b2, je0Var);
        } else {
            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-n));
            je0Var.p(O0);
            vg0Var.g(O0, je0Var);
        }
        vg0Var.setScaleX(1.0f);
        vg0Var.setScaleY(1.0f);
        h();
        setSelected(z);
        d(tL_forumTopic.unread_count, false, false, tL_forumTopic.unread_reactions_count > 0, z2);
        if (this.I) {
            this.I = false;
        }
    }

    public final void g() {
        int i = fqd.t6;
        bqd bqdVar = this.b;
        int f = fr2.f(this.S ? 1.0f : this.b0, fqd.u0(i, bqdVar), fqd.u0(fqd.xi, bqdVar));
        this.V = true;
        this.a0 = f;
        boolean z = this.T;
        this.W = z;
        vg0 vg0Var = this.n;
        if (z) {
            vg0Var.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        } else {
            vg0Var.setColorFilter(null);
        }
        vg0Var.setEmojiColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        vg0Var.invalidate();
    }

    public final void h() {
        float f = (1.0f - this.b0) * (-an.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f);
        imageView.setVisibility(this.b0 <= 0.0f ? 8 : 0);
        int i = fqd.t6;
        bqd bqdVar = this.b;
        this.w.setTextColor(fr2.f(this.S ? 1.0f : this.b0, fqd.u0(i, bqdVar), fqd.u0(fqd.xi, bqdVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(64.0f), TLObject.FLAG_30), i2);
    }

    public void setReorder(boolean z) {
        this.y = z;
        this.d.invalidate();
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 1.0f : 0.0f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new w3e(this, (byte) 0));
        this.d0.addListener(new tya((byte) 9, this, z));
        this.d0.setInterpolator(c93.h);
        this.d0.setDuration(320L);
        this.d0.start();
    }

    @Override // ypd
    public final void updateColors() {
        try {
            TextView textView = this.w;
            bqd bqdVar = this.b;
            if (textView != null) {
                textView.setTextColor(fr2.f(this.S ? 1.0f : this.b0, fqd.u0(fqd.t6, bqdVar), fqd.u0(fqd.xi, bqdVar)));
            }
            vg0 vg0Var = this.n;
            if (vg0Var != null) {
                int f = fr2.f(this.S ? 1.0f : this.b0, fqd.u0(fqd.t6, bqdVar), fqd.u0(fqd.xi, bqdVar));
                if (!this.V || f != this.a0 || this.T != this.W) {
                    g();
                }
            }
            r3e r3eVar = this.r;
            if (r3eVar != null) {
                r3eVar.b.setColor(fqd.u0(fqd.xi, bqdVar));
                if (vg0Var != null) {
                    vg0Var.invalidate();
                }
            }
            if (this.U != null) {
                int u0 = fqd.u0(fqd.t6, bqdVar);
                this.U.h(fqd.q1(0.15f, u0), fqd.q1(0.5f, u0), fqd.q1(0.6f, u0), fqd.q1(0.15f, u0));
                this.U.n = false;
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
