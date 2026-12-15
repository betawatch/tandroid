// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class zb2 extends LinearLayout implements xxb {
    public static final /* synthetic */ int N = 0;
    public wb2 E;
    public boolean F;
    public boolean G;
    public AnimatorSet H;
    public boolean I;
    public boolean J;
    public float K;
    public int L;
    public boolean M;
    public TLRPC.Document a;
    public final TextView b;
    public final TextView c;
    public yb2 d;
    public final int e;
    public final FrameLayout f;
    public mf0 h;
    public mf0 n;
    public final ayb r;
    public final yha s;
    public boolean w;
    public hb9 x;
    public TextView y;

    public zb2(Context context, int i, TLRPC.Document document, ayb aybVar) {
        super(context);
        setOrientation(1);
        this.e = i;
        this.r = aybVar;
        this.s = new yha(aybVar);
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
        frameLayout.addView(this.h, j3f.c(112.0f, sv7.w1));
        t9f.a(this.h);
        mf0 mf0Var2 = new mf0(context);
        this.n = mf0Var2;
        mf0Var2.getImageReceiver().S0 = true;
        frameLayout.addView(this.n, j3f.c(112.0f, sv7.w1));
        this.n.setVisibility(8);
        this.n.setAlpha(0.0f);
        t9f.a(this.n);
        e();
        updateColors();
        String M0 = ii6.M0(2131747839, null);
        String M02 = ii6.M0(2131747837, null);
        textView.setText(M0);
        textView2.setText(M02);
        textView2.setMaxWidth(vm5.a(textView2.getText(), textView2.getPaint()));
        this.h.setContentDescription(textView2.getText());
        this.a = document;
        if (document == null) {
            qy6 d0 = qy6.d0(i);
            TLRPC.Document document2 = d0.z0;
            d0.p1();
            this.a = document2;
        }
    }

    public static String a(TLRPC.Document document) {
        float min;
        float f;
        int i;
        if (bm.R1()) {
            min = bm.R0();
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
        if (bb7.M2(document, true) && i2 == 0 && i == 0) {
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
        return jo4.m(i6, i7, "_");
    }

    public final void b(boolean z, boolean z2, SpannableStringBuilder spannableStringBuilder, String str, View.OnClickListener onClickListener) {
        if (this.F == z) {
            return;
        }
        this.F = z;
        this.G = z2;
        if (z) {
            if (this.x == null) {
                hb9 hb9Var = new hb9(getContext());
                this.x = hb9Var;
                hb9Var.setScaleType(ImageView.ScaleType.CENTER);
                this.x.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                this.x.setBackground(eyb.H(bm.M(78.0f), 469762048));
                hb9 hb9Var2 = this.x;
                if (z2) {
                    hb9Var2.setImageResource(R.drawable.filled_chatlist2);
                } else {
                    hb9Var2.f(R.raw.large_message_lock, 80, 80, null);
                    this.x.setOnClickListener(new x81(this, (byte) 14));
                }
            }
            this.x.d();
            if (this.y == null) {
                TextView textView = new TextView(getContext());
                this.y = textView;
                textView.setTextAlignment(4);
                this.y.setGravity(17);
                this.y.setTextSize(1, 13.0f);
            }
            this.y.setText(spannableStringBuilder);
            TextView textView2 = this.y;
            textView2.setMaxWidth(vm5.a(textView2.getText(), this.y.getPaint()));
            TextView textView3 = this.y;
            int i = eyb.Tc;
            ayb aybVar = this.r;
            gzb.X(textView3, i, aybVar);
            this.y.setLineSpacing(bm.M(2.0f), 1.0f);
            if (this.E == null) {
                wb2 wb2Var = new wb2(getContext());
                this.E = wb2Var;
                wb2Var.setTextAlignment(4);
                this.E.setGravity(17);
                this.E.setTypeface(bm.o());
                this.E.setTextSize(1, 14.0f);
                this.E.setPadding(bm.M(13.0f), bm.M(5.0f), bm.M(13.0f), bm.M(8.0f));
                wb2 wb2Var2 = this.E;
                int M = bm.M(15.0f);
                wb2Var2.setBackground(eyb.g0(M, M, M, M, 503316480, 855638016, 855638016));
                t9f.a(this.E);
            }
            this.E.setText(str);
            gzb.X(this.E, i, aybVar);
            this.E.setOnClickListener(onClickListener);
        }
        e();
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2) {
        this.J = true;
        if (TextUtils.isEmpty(charSequence == null ? null : charSequence.toString().trim())) {
            charSequence = ii6.M0(2131747839, null);
        }
        this.b.setText(charSequence);
        if (TextUtils.isEmpty(charSequence2 == null ? null : charSequence2.toString().trim())) {
            charSequence2 = ii6.M0(2131747837, null);
        }
        TextView textView = this.c;
        textView.setText(charSequence2);
        textView.setMaxWidth(textView.getText().length() > 60 ? Math.min((int) (bm.q.x * 0.5f), vm5.a(textView.getText(), textView.getPaint())) : (int) (bm.q.x * 0.5f));
    }

    public final void d() {
        AnimatorSet animatorSet = this.H;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.n.setVisibility(0);
        this.h.setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.H = animatorSet2;
        animatorSet2.setDuration(420L);
        this.H.setInterpolator(f73.h);
        this.H.addListener(new a8(this));
        AnimatorSet animatorSet3 = this.H;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.n, (Property<mf0, Float>) property, 0.0f, 1.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.n, (Property<mf0, Float>) property2, 0.7f, 1.0f);
        Property property3 = View.SCALE_Y;
        Property property4 = View.TRANSLATION_Y;
        animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(this.n, (Property<mf0, Float>) property3, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<mf0, Float>) property4, -bm.M(24.0f), 0.0f), ObjectAnimator.ofFloat(this.h, (Property<mf0, Float>) property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.h, (Property<mf0, Float>) property2, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, (Property<mf0, Float>) property3, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, (Property<mf0, Float>) property4, 0.0f, bm.M(24.0f)));
        this.H.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!this.M) {
            float measuredWidth = getMeasuredWidth();
            float f = this.L;
            float M = this.K + bm.M(4.0f);
            yha yhaVar = this.s;
            yhaVar.c(measuredWidth, f, 0.0f, M);
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), yhaVar.b(1.0f, 1));
        }
        if (!this.w) {
            this.w = true;
            setSticker(this.a);
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        removeAllViews();
        if (!this.F) {
            addView(this.b, j3f.t(-2, -2, 1, 20, 6, 20, 6));
            addView(this.c, j3f.t(-2, -2, 1, 20, 6, 20, 6));
            addView(this.f, j3f.t(sv7.w1, sv7.w1, 1, 16, 10, 16, 16));
            return;
        }
        addView(this.x, j3f.t(78, 78, 49, 20, 9, 20, 9));
        boolean N3 = mj7.s1(this.e).N3();
        addView(this.y, j3f.t(-2, -2, 49, 20, 0, 20, N3 ? 13 : 9));
        if (N3) {
            return;
        }
        wb2 wb2Var = this.E;
        if ((wb2Var == null || TextUtils.isEmpty(wb2Var.getText())) && this.G) {
            return;
        }
        addView(this.E, j3f.t(-2, 30, 49, 20, 2, 20, 13));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == null) {
            qy6 d0 = qy6.d0(this.e);
            TLRPC.Document document = d0.z0;
            d0.p1();
            this.a = document;
            if (this.w) {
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
        this.I = true;
        boolean z = this.J;
        TextView textView = this.c;
        if (!z) {
            textView.setVisibility(0);
        }
        this.h.setVisibility(0);
        super.onMeasure(i, i2);
        if (getMeasuredHeight() <= View.MeasureSpec.getSize(i2) || this.J) {
            if (!this.J) {
                textView.setVisibility(0);
            }
            this.h.setVisibility(0);
        } else {
            textView.setVisibility(8);
            this.h.setVisibility(8);
        }
        this.I = false;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        super.setBackground(drawable);
        this.M = true;
    }

    public void setListener(yb2 yb2Var) {
        this.d = yb2Var;
    }

    public void setSticker(TLRPC.Document document) {
        TLRPC.Document document2;
        if (document == null) {
            return;
        }
        this.w = true;
        this.n.c();
        lqb f = ls3.f(document, eyb.Wc, 1.0f, null);
        if (f != null) {
            this.h.q(tt5.b(document), a(document), f, document);
            document2 = document;
        } else {
            document2 = document;
            this.h.j(tt5.b(document), a(document), tt5.c(xf4.x(document.thumbs, 90, false, null, false), document), null, 0, document2);
        }
        this.h.setOnClickListener(new fd1((Object) this, (Object) document2, (byte) 17));
    }

    @Override // xxb
    public final void updateColors() {
        ayb aybVar = this.r;
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(eyb.u0(eyb.Tc, aybVar));
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setTextColor(eyb.u0(eyb.Tc, aybVar));
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setSticker(String str) {
        if (str == null) {
            return;
        }
        this.w = true;
        this.n.c();
        this.h.j(tt5.g(str), "256_256", null, null, 0, null);
    }
}
