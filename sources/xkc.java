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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xkc extends FrameLayout implements w6c {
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
    public ao6 U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final z6c b;
    public float b0;
    public rua c;
    public boolean c0;
    public final h7 d;
    public ValueAnimator d0;
    public final FrameLayout.LayoutParams e;
    public final jp f;
    public final db1 h;
    public final yg0 n;
    public qkc r;
    public final le0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public xkc(int i, z6c z6cVar, Context context) {
        super(context);
        this.H = false;
        this.I = false;
        this.J = d7c.O8;
        this.P = 1.0f;
        this.R = 0L;
        this.S = false;
        this.T = false;
        this.a = i;
        this.b = z6cVar;
        h7 h7Var = new h7(this, context);
        this.d = h7Var;
        h7Var.setWillNotDraw(false);
        h7Var.setOrientation(1);
        addView(h7Var, eff.d(-1, -1.0f, v28.D1, 1.0f, 0.0f, 0.0f, 0.0f));
        slf.a(h7Var);
        jp jpVar = new jp(false, false, false);
        this.f = jpVar;
        jpVar.w(cn.M(11.0f));
        jpVar.x(cn.o());
        jpVar.u(d7c.u0(d7c.Q8, z6cVar));
        jpVar.N = cn.q.x;
        jpVar.b = 17;
        db1 db1Var = new db1(this, context, z6cVar);
        this.h = db1Var;
        db1Var.setWillNotDraw(false);
        db1Var.setPadding(0, cn.M(4.0f), 0, 0);
        h7Var.addView(db1Var, eff.r(-1, -2, 17));
        yg0 yg0Var = new yg0(context);
        this.n = yg0Var;
        FrameLayout.LayoutParams e = eff.e(34, 34, 17);
        this.e = e;
        db1Var.addView(yg0Var, e);
        this.s = new le0((z6c) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int u0 = d7c.u0(d7c.t6, z6cVar);
        int i2 = d7c.xi;
        textView.setTextColor(mr2.f(this.b0, u0, d7c.u0(i2, z6cVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(cn.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        h7Var.addView(textView, eff.t(-1, -2, 17, 4, 0, 4, 0));
        h7Var.setPadding(0, 0, 0, cn.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable Z = d7c.Z(cn.M(2.33f), d7c.u0(i2, z6cVar));
        b8c M = f8c.M(i2);
        imageView.setBackground(Z);
        f8c.j(imageView, Z, M, null, z6cVar);
        addView(imageView, eff.d(6, -1.0f, v28.z1, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-cn.M(3.0f));
        imageView.setVisibility(8);
    }

    private void setLayout(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        this.n.setRoundRadius(cn.M(z ? 36.0f : 3.0f));
        this.h.setPadding(0, cn.M(z ? 7.0f : 4.0f), 0, 0);
        int M = z ? cn.M(28.0f) : cn.M(30.0f);
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        layoutParams.height = z ? cn.M(28.0f) : cn.M(30.0f);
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
        yg0 yg0Var = this.n;
        if (i == 1) {
            this.T = true;
            yg0Var.c();
            yg0Var.setAnimatedEmojiDrawable(null);
            yg0Var.setImageResource(R.drawable.msg_filled_general);
            yg0Var.setScaleX(0.66f);
            yg0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            yg0Var.c();
            yg0Var.setAnimatedEmojiDrawable(rn.m(yuc.w0, tL_forumTopic.icon_emoji_id, null, 3));
            yg0Var.setScaleX(1.0f);
            yg0Var.setScaleY(1.0f);
        } else {
            yg0Var.setAnimatedEmojiDrawable(null);
            yg0Var.setImageDrawable(nx4.e(tL_forumTopic));
            yg0Var.setScaleX(1.0f);
            yg0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        d(tL_forumTopic.unread_count, cq7.w1(this.a).t2(j, tL_forumTopic.id, null), tL_forumTopic.unread_mentions_count > 0, tL_forumTopic.unread_reactions_count > 0, z2);
        boolean z3 = tL_forumTopic.pinned;
        if (this.I != z3) {
            this.I = z3;
        }
        h();
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.t6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.T = true;
        this.S = true;
        String M0 = uo6.M0(2131747885, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        yg0 yg0Var = this.n;
        yg0Var.c();
        yg0Var.setAnimatedEmojiDrawable(null);
        yg0Var.setImageResource(R.drawable.emoji_tabs_new3);
        yg0Var.setScaleX(1.0f);
        yg0Var.setScaleY(1.0f);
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
        String M0 = uo6.M0(z ? 2131753019 : 2131754241, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(z ? 8 : 0);
        yg0 yg0Var = this.n;
        yg0Var.c();
        yg0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            qkc qkcVar = new qkc(getContext());
            qkcVar.b.setColor(d7c.u0(d7c.xi, this.b));
            yg0Var.setImageDrawable(qkcVar);
            this.r = qkcVar;
        } else {
            yg0Var.setImageResource(R.drawable.other_chats);
            this.r = null;
        }
        yg0Var.setScaleX(1.0f);
        yg0Var.setScaleY(1.0f);
        setSelected(z3);
        g();
        h();
        d(0, true, false, false, false);
        if (this.I) {
            this.I = false;
        }
    }

    public final void d(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        jp jpVar = this.f;
        byte b = 1;
        if (z3) {
            this.J = d7c.T5;
            SpannableStringBuilder spannableStringBuilder = this.L;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                nr2 nr2Var = new nr2(R.drawable.mini_like_filled, 0);
                nr2Var.L = 0.8f;
                nr2Var.M = 0.8f;
                nr2Var.K = 0.5f;
                nr2Var.r = -cn.M(3.0f);
                nr2Var.s = 0.0f;
                spannableStringBuilder.setSpan(nr2Var, 0, spannableStringBuilder.length(), 33);
                this.L = spannableStringBuilder;
            }
            jpVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            this.J = z ? d7c.P8 : d7c.O8;
            SpannableStringBuilder spannableStringBuilder2 = this.K;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                nr2 nr2Var2 = new nr2(R.drawable.mini_mention_filled_16, 0);
                nr2Var2.L = 0.8f;
                nr2Var2.M = 0.8f;
                nr2Var2.K = 0.5f;
                nr2Var2.r = -cn.M(3.0f);
                nr2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(nr2Var2, 0, 1, 33);
                this.K = spannableStringBuilder2;
            }
            jpVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            this.J = z ? d7c.P8 : d7c.O8;
            jpVar.t(uo6.E(i, ','), z4, true);
        } else {
            this.J = d7c.P8;
            jpVar.t("", z4, true);
        }
        if (z4 && (this.M < i || ((!this.N && z2) || (!this.O && z3)))) {
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new vkc(this, b));
            this.Q.addListener(new rhb(this, (byte) 19));
            y50.p(2.0f, this.Q);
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
        int M = cn.M(38.0f);
        TextView textView = this.w;
        do6 do6Var = new do6(M, textView);
        do6Var.e = 0.75f;
        spannableStringBuilder.setSpan(do6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        yg0 yg0Var = this.n;
        yg0Var.c();
        yg0Var.setAnimatedEmojiDrawable(null);
        ao6 ao6Var = this.U;
        if (ao6Var == null) {
            z6c z6cVar = this.b;
            ao6 ao6Var2 = new ao6(z6cVar);
            this.U = ao6Var2;
            ao6Var2.k(38.0f);
            this.U.setCallback(yg0Var);
            int u0 = d7c.u0(d7c.t6, z6cVar);
            this.U.h(d7c.q1(0.15f, u0), d7c.q1(0.5f, u0), d7c.q1(0.6f, u0), d7c.q1(0.15f, u0));
            ao6Var = this.U;
            ao6Var.n = false;
        }
        yg0Var.setImageDrawable(ao6Var);
        yg0Var.setScaleX(1.0f);
        yg0Var.setScaleY(1.0f);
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
        long n = im3.n(tL_forumTopic.from_id);
        boolean z2 = n == this.R;
        this.R = n;
        String k = im3.k(yuc.w0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        yg0 yg0Var = this.n;
        le0 le0Var = this.s;
        int i = this.a;
        if (n >= 0) {
            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(n));
            le0Var.q(b2);
            yg0Var.g(b2, le0Var);
        } else {
            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-n));
            le0Var.p(O0);
            yg0Var.g(O0, le0Var);
        }
        yg0Var.setScaleX(1.0f);
        yg0Var.setScaleY(1.0f);
        h();
        setSelected(z);
        d(tL_forumTopic.unread_count, false, false, tL_forumTopic.unread_reactions_count > 0, z2);
        if (this.I) {
            this.I = false;
        }
    }

    public final void g() {
        int i = d7c.t6;
        z6c z6cVar = this.b;
        int f = mr2.f(this.S ? 1.0f : this.b0, d7c.u0(i, z6cVar), d7c.u0(d7c.xi, z6cVar));
        this.V = true;
        this.a0 = f;
        boolean z = this.T;
        this.W = z;
        yg0 yg0Var = this.n;
        if (z) {
            yg0Var.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        } else {
            yg0Var.setColorFilter(null);
        }
        yg0Var.setEmojiColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
        yg0Var.invalidate();
    }

    public final void h() {
        float f = (1.0f - this.b0) * (-cn.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f);
        imageView.setVisibility(this.b0 <= 0.0f ? 8 : 0);
        int i = d7c.t6;
        z6c z6cVar = this.b;
        this.w.setTextColor(mr2.f(this.S ? 1.0f : this.b0, d7c.u0(i, z6cVar), d7c.u0(d7c.xi, z6cVar)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(64.0f), TLObject.FLAG_30), i2);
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
        ofFloat.addUpdateListener(new vkc(this, (byte) 0));
        this.d0.addListener(new kta((byte) 10, this, z));
        this.d0.setInterpolator(k93.h);
        this.d0.setDuration(320L);
        this.d0.start();
    }

    @Override // w6c
    public final void updateColors() {
        try {
            TextView textView = this.w;
            z6c z6cVar = this.b;
            if (textView != null) {
                textView.setTextColor(mr2.f(this.S ? 1.0f : this.b0, d7c.u0(d7c.t6, z6cVar), d7c.u0(d7c.xi, z6cVar)));
            }
            yg0 yg0Var = this.n;
            if (yg0Var != null) {
                int f = mr2.f(this.S ? 1.0f : this.b0, d7c.u0(d7c.t6, z6cVar), d7c.u0(d7c.xi, z6cVar));
                if (!this.V || f != this.a0 || this.T != this.W) {
                    g();
                }
            }
            qkc qkcVar = this.r;
            if (qkcVar != null) {
                qkcVar.b.setColor(d7c.u0(d7c.xi, z6cVar));
                if (yg0Var != null) {
                    yg0Var.invalidate();
                }
            }
            if (this.U != null) {
                int u0 = d7c.u0(d7c.t6, z6cVar);
                this.U.h(d7c.q1(0.15f, u0), d7c.q1(0.5f, u0), d7c.q1(0.6f, u0), d7c.q1(0.15f, u0));
                this.U.n = false;
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
