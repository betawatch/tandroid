// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class yb2 extends LinearLayout implements h0c {
    public static final /* synthetic */ int J = 0;
    public boolean E;
    public boolean F;
    public AnimatorSet G;
    public boolean H;
    public boolean I;
    public TLRPC.Document a;
    public final TextView b;
    public final TextView c;
    public xb2 d;
    public final int e;
    public final FrameLayout f;
    public mf0 h;
    public mf0 n;
    public final k0c r;
    public boolean s;
    public fd9 w;
    public TextView x;
    public vb2 y;

    public yb2(Context context, int i, TLRPC.Document document, k0c k0cVar) {
        super(context);
        setOrientation(1);
        this.e = i;
        this.r = k0cVar;
        setPadding(0, bm.M(8.0f), 0, 0);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setTextAlignment(4);
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextAlignment(4);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        mf0 mf0Var = new mf0(context);
        this.h = mf0Var;
        mf0Var.getImageReceiver().S0 = true;
        frameLayout.addView(this.h, o6f.c(112.0f, xw7.w1));
        cdf.a(this.h);
        mf0 mf0Var2 = new mf0(context);
        this.n = mf0Var2;
        mf0Var2.getImageReceiver().S0 = true;
        frameLayout.addView(this.n, o6f.c(112.0f, xw7.w1));
        this.n.setVisibility(8);
        this.n.setAlpha(0.0f);
        cdf.a(this.n);
        e();
        updateColors();
        String M0 = wi6.M0(2131747790, null);
        String M02 = wi6.M0(2131747788, null);
        textView.setText(M0);
        textView2.setText(M02);
        textView2.setMaxWidth(in5.a(textView2.getText(), textView2.getPaint()));
        this.h.setContentDescription(textView2.getText());
        this.a = document;
        if (document == null) {
            uz6 e0 = uz6.e0(i);
            TLRPC.Document document2 = e0.z0;
            e0.q1();
            this.a = document2;
        }
    }

    public static String a(TLRPC.Document document) {
        float min;
        float f;
        int i;
        if (bm.S1()) {
            min = bm.S0();
            f = 0.4f;
        } else {
            Point point = bm.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        float f2 = min * f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= document.attributes.size()) {
                i = 0;
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                i2 = documentAttribute.w;
                i = documentAttribute.h;
                break;
            }
            i3++;
        }
        if (fc7.Q2(document, true) && i2 == 0 && i == 0) {
            i2 = 512;
            i = 512;
        }
        if (i2 == 0) {
            i = (int) f2;
            i2 = bm.M(100.0f) + i;
        }
        int i4 = (int) ((f2 / i2) * i);
        int i5 = (int) f2;
        float f3 = i4;
        if (f3 > f2) {
            i5 = (int) ((f2 / f3) * i5);
            i4 = i5;
        }
        float f4 = i5;
        float f5 = bm.p;
        int i6 = (int) (f4 / f5);
        int i7 = (int) (i4 / f5);
        Locale locale = Locale.US;
        return ho4.m(i6, i7, "_");
    }

    public final void b(boolean z, boolean z2, SpannableStringBuilder spannableStringBuilder, String str, View.OnClickListener onClickListener) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        this.F = z2;
        if (z) {
            if (this.w == null) {
                fd9 fd9Var = new fd9(getContext());
                this.w = fd9Var;
                fd9Var.setScaleType(ImageView.ScaleType.CENTER);
                this.w.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                this.w.setBackground(p0c.I(bm.M(78.0f), 469762048));
                fd9 fd9Var2 = this.w;
                if (z2) {
                    fd9Var2.setImageResource(R.drawable.filled_chatlist2);
                } else {
                    fd9Var2.f(R.raw.large_message_lock, 80, 80, null);
                    this.w.setOnClickListener(new u81(this, (byte) 14));
                }
            }
            this.w.d();
            if (this.x == null) {
                TextView textView = new TextView(getContext());
                this.x = textView;
                textView.setTextAlignment(4);
                this.x.setGravity(17);
                this.x.setTextSize(1, 13.0f);
            }
            this.x.setText(spannableStringBuilder);
            TextView textView2 = this.x;
            textView2.setMaxWidth(in5.a(textView2.getText(), this.x.getPaint()));
            TextView textView3 = this.x;
            int i = p0c.Tc;
            k0c k0cVar = this.r;
            r1c.X(textView3, i, k0cVar);
            this.x.setLineSpacing(bm.M(2.0f), 1.0f);
            if (this.y == null) {
                vb2 vb2Var = new vb2(getContext());
                this.y = vb2Var;
                vb2Var.setTextAlignment(4);
                this.y.setGravity(17);
                this.y.setTypeface(bm.o());
                this.y.setTextSize(1, 14.0f);
                this.y.setPadding(bm.M(13.0f), bm.M(5.0f), bm.M(13.0f), bm.M(8.0f));
                vb2 vb2Var2 = this.y;
                int M = bm.M(15.0f);
                vb2Var2.setBackground(p0c.h0(M, M, M, M, 503316480, 855638016, 855638016));
                cdf.a(this.y);
            }
            this.y.setText(str);
            r1c.X(this.y, i, k0cVar);
            this.y.setOnClickListener(onClickListener);
        }
        e();
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2) {
        this.I = true;
        if (TextUtils.isEmpty(charSequence == null ? null : charSequence.toString().trim())) {
            charSequence = wi6.M0(2131747790, null);
        }
        this.b.setText(charSequence);
        if (TextUtils.isEmpty(charSequence2 == null ? null : charSequence2.toString().trim())) {
            charSequence2 = wi6.M0(2131747788, null);
        }
        TextView textView = this.c;
        textView.setText(charSequence2);
        textView.setMaxWidth(textView.getText().length() > 60 ? Math.min((int) (bm.q.x * 0.5f), in5.a(textView.getText(), textView.getPaint())) : (int) (bm.q.x * 0.5f));
    }

    public final void d() {
        AnimatorSet animatorSet = this.G;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.n.setVisibility(0);
        this.h.setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.G = animatorSet2;
        animatorSet2.setDuration(420L);
        this.G.setInterpolator(a73.h);
        this.G.addListener(new a8(this));
        AnimatorSet animatorSet3 = this.G;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.n, (Property<mf0, Float>) property, 0.0f, 1.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.n, (Property<mf0, Float>) property2, 0.7f, 1.0f);
        Property property3 = View.SCALE_Y;
        Property property4 = View.TRANSLATION_Y;
        animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(this.n, (Property<mf0, Float>) property3, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<mf0, Float>) property4, -bm.M(24.0f), 0.0f), ObjectAnimator.ofFloat(this.h, (Property<mf0, Float>) property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.h, (Property<mf0, Float>) property2, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, (Property<mf0, Float>) property3, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, (Property<mf0, Float>) property4, 0.0f, bm.M(24.0f)));
        this.G.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!this.s) {
            this.s = true;
            setSticker(this.a);
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        removeAllViews();
        if (!this.E) {
            addView(this.b, o6f.t(-2, -2, 1, 20, 6, 20, 6));
            addView(this.c, o6f.t(-2, -2, 1, 20, 6, 20, 6));
            addView(this.f, o6f.t(xw7.w1, xw7.w1, 1, 16, 10, 16, 16));
            return;
        }
        addView(this.w, o6f.t(78, 78, 49, 20, 9, 20, 9));
        boolean P3 = pk7.u1(this.e).P3();
        addView(this.x, o6f.t(-2, -2, 49, 20, 0, 20, P3 ? 13 : 9));
        if (P3) {
            return;
        }
        vb2 vb2Var = this.y;
        if ((vb2Var == null || TextUtils.isEmpty(vb2Var.getText())) && this.F) {
            return;
        }
        addView(this.y, o6f.t(-2, 30, 49, 20, 2, 20, 13));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == null) {
            uz6 e0 = uz6.e0(this.e);
            TLRPC.Document document = e0.z0;
            e0.q1();
            this.a = document;
            if (this.s) {
                setSticker(document);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        this.H = true;
        boolean z = this.I;
        TextView textView = this.c;
        if (!z) {
            textView.setVisibility(0);
        }
        this.h.setVisibility(0);
        super.onMeasure(i, i2);
        if (getMeasuredHeight() <= View.MeasureSpec.getSize(i2) || this.I) {
            if (!this.I) {
                textView.setVisibility(0);
            }
            this.h.setVisibility(0);
        } else {
            textView.setVisibility(8);
            this.h.setVisibility(8);
        }
        this.H = false;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.H) {
            return;
        }
        super.requestLayout();
    }

    public void setListener(xb2 xb2Var) {
        this.d = xb2Var;
    }

    public void setSticker(TLRPC.Document document) {
        TLRPC.Document document2;
        if (document == null) {
            return;
        }
        this.s = true;
        this.n.c();
        tsb f = os3.f(document, p0c.Wc, 1.0f, null);
        if (f != null) {
            this.h.q(gu5.b(document), a(document), f, document);
            document2 = document;
        } else {
            document2 = document;
            this.h.j(gu5.b(document), a(document), gu5.c(uf4.y(document.thumbs, 90, false, null, false), document), null, 0, document2);
        }
        this.h.setOnClickListener(new cd1((Object) this, (Object) document2, (byte) 17));
    }

    @Override // h0c
    public final void updateColors() {
        k0c k0cVar = this.r;
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(p0c.u0(p0c.Tc, k0cVar));
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setTextColor(p0c.u0(p0c.Tc, k0cVar));
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setSticker(String str) {
        if (str == null) {
            return;
        }
        this.s = true;
        this.n.c();
        this.h.j(gu5.g(str), "256_256", null, null, 0, null);
    }
}
