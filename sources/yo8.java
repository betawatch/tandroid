// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yo8 extends FrameLayout implements di5 {
    public static final Rect o0 = new Rect();
    public boolean H;
    public int I;
    public int J;
    public boolean K;
    public boolean L;
    public final boolean M;
    public a27 N;
    public e27 O;
    public final Paint P;
    public AnimatorSet Q;
    public final h8c R;
    public y8b S;
    public x8b T;
    public boolean U;
    public boolean V;
    public long W;
    public final uo8 a;
    public boolean a0;
    public final if6 b;
    private Path b0;
    public final FrameLayout c;
    public Bitmap c0;
    public final fl2 d;
    public Float d0;
    public final ImageView e;
    public float e0;
    public final TextView f;
    public float f0;
    public float g0;
    public final vo8 h;
    public final ba h0;
    public float i0;
    public wo8 j0;
    public SpannableString k0;
    public SpannableString l0;
    public int m0;
    public AnimatorSet n;
    public boolean n0;
    public boolean r;
    public boolean s;
    public final x28 w;
    public boolean x;
    public xo8 y;

    public yo8(Context context, h8c h8cVar) {
        super(context);
        this.w = new x28(this, (byte) 26);
        this.M = true;
        this.P = new Paint();
        this.b0 = new Path();
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        this.g0 = 1.0f;
        this.h0 = new ba(this);
        this.i0 = 1.0f;
        this.m0 = -1;
        this.R = h8cVar;
        setWillNotDraw(false);
        if6 if6Var = new if6((byte) 8, context, this);
        this.b = if6Var;
        addView(if6Var, mgf.c(80.0f, 80));
        uo8 uo8Var = new uo8(this, context);
        this.a = uo8Var;
        uo8Var.setBlurAllowed(true);
        if6Var.addView(uo8Var, mgf.c(-1.0f, -1));
        vo8 vo8Var = new vo8(context, (byte) 0);
        vo8Var.b = new RectF();
        this.h = vo8Var;
        vo8Var.setWillNotDraw(false);
        vo8Var.setPadding(cn.M(5.0f), 0, cn.M(5.0f), 0);
        if6Var.addView(vo8Var, mgf.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.play_mini_video);
        vo8Var.addView(imageView, mgf.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        vo8Var.addView(textView, mgf.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        fl2 fl2Var = new fl2(24, h8cVar, context);
        this.d = fl2Var;
        fl2Var.setDrawBackgroundAsArc(7);
        fl2Var.b(l8c.Q9, l8c.R9, l8c.P9);
        addView(fl2Var, mgf.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        fl2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, mgf.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.I = cn.M(80.0f);
    }

    private void setSquareLayout(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.height = i;
        layoutParams.width = i;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams2.gravity = 53;
        layoutParams2.leftMargin = 0;
        fl2 fl2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) fl2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = cn.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        fl2Var.setDrawBackgroundAsArc(6);
        this.H = true;
        requestLayout();
    }

    @Override // di5
    public final void a(float f, float f2) {
        if (f > 0.0f) {
            if (this.e0 == f && this.f0 == f2) {
                return;
            }
            this.e0 = f;
            this.f0 = f2;
            b();
            uo8 uo8Var = this.a;
            if (uo8Var.getImageReceiver().B()) {
                return;
            }
            uo8Var.invalidate();
        }
    }

    public final void b() {
        float f = 1.0f / this.e0;
        int width = getWidth();
        fl2 fl2Var = this.d;
        float right = width - fl2Var.getRight();
        float top = fl2Var.getTop();
        fl2Var.setPivotX(fl2Var.getWidth());
        fl2Var.setPivotY(0.0f);
        fl2Var.setScaleX(this.f0 * this.g0 * f);
        fl2Var.setScaleY(this.f0 * this.g0 * f);
        fl2Var.setTranslationX(right - (right * f));
        fl2Var.setTranslationY((top * f) - top);
        vo8 vo8Var = this.h;
        float left = vo8Var.getLeft();
        float height = this.b.getHeight() - vo8Var.getBottom();
        vo8Var.setPivotX(0.0f);
        vo8Var.setPivotY(vo8Var.getHeight());
        vo8Var.setScaleX(f);
        vo8Var.setScaleY(f);
        vo8Var.setTranslationX((left * f) - left);
        vo8Var.setTranslationY(height - (f * height));
    }

    public final void c() {
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    @Override // android.view.View
    public final void clearAnimation() {
        super.clearAnimation();
        AnimatorSet animatorSet = this.Q;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Q = null;
            fl2 fl2Var = this.d;
            float f = fl2Var.a.q ? 0.787f : 1.0f;
            if6 if6Var = this.b;
            if6Var.setScaleX(f);
            if6Var.setScaleY(fl2Var.a.q ? 0.787f : 1.0f);
            c();
        }
    }

    public final boolean d() {
        return this.d.a.q;
    }

    public final void e(int i, boolean z, boolean z2) {
        this.d.a.f(i, z, z2);
        boolean z3 = false;
        if (this.H) {
            AnimatorSet animatorSet = this.Q;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.Q = null;
            }
            if6 if6Var = this.b;
            if (z2) {
                this.Q = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(if6Var, (Property<if6, Float>) View.SCALE_X, z ? 0.787f : 1.0f);
                ofFloat.addUpdateListener(new bm6(this, (byte) 15));
                this.Q.playTogether(ofFloat, ObjectAnimator.ofFloat(if6Var, (Property<if6, Float>) View.SCALE_Y, z ? 0.787f : 1.0f));
                this.Q.setDuration(200L);
                this.Q.addListener(new yp4((byte) 19, this, z));
                this.Q.start();
            } else {
                if6Var.setScaleX(z ? 0.787f : 1.0f);
                if6Var.setScaleY(z ? 0.787f : 1.0f);
                c();
            }
        }
        a27 a27Var = this.N;
        if (a27Var != null && a27Var.c() && d()) {
            z3 = true;
        }
        setHighQuality(z3);
    }

    public final void f() {
        if (this.K) {
            return;
        }
        this.J = 0;
        this.K = true;
        setSquareLayout(-1);
    }

    public final void g(boolean z, Float f) {
        if (this.U != z) {
            boolean isLaidOut = isLaidOut();
            Bitmap bitmap = this.c0;
            uo8 uo8Var = this.a;
            if (isLaidOut) {
                this.c0 = cn.L3(uo8Var);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.i0 = 0.0f;
            } else {
                if (bitmap != null) {
                    bitmap.recycle();
                    this.c0 = null;
                }
                this.i0 = 1.0f;
            }
            this.U = z;
            this.d0 = f;
            uo8Var.setHasBlur(z);
            uo8Var.invalidate();
            if (z) {
                l(z);
            }
        }
    }

    public fl2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (!this.H || getVisibility() != 0 || getAlpha() != 1.0f || getScaleX() != 1.0f || getScaleY() != 1.0f || getClipToOutline()) {
            return 0;
        }
        if6 if6Var = this.b;
        if (if6Var.getScaleX() == 1.0f && if6Var.getScaleY() == 1.0f) {
            return 0;
        }
        return or2.l(l8c.u0(l8c.R9, this.R), this.m0);
    }

    public yg0 getImageView() {
        return this.a;
    }

    public a27 getPhotoEntry() {
        return this.N;
    }

    public Drawable getPlaceholder() {
        return this.h0;
    }

    public float getScale() {
        return this.b.getScaleX();
    }

    public View getVideoInfoContainer() {
        return this.h;
    }

    public final void h(a27 a27Var, boolean z, boolean z2, boolean z3, boolean z4) {
        wo8 wo8Var;
        ArrayList arrayList;
        boolean z5 = false;
        this.x = false;
        a27 a27Var2 = this.N;
        x28 x28Var = this.w;
        if (a27Var2 != null && a27Var2 != a27Var) {
            ArrayList arrayList2 = a27Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(x28Var);
            }
            if (a27Var2.Z != null && ((arrayList = a27Var2.a0) == null || arrayList.isEmpty())) {
                a27.b0.cancelRunnable(a27Var2.Z);
                a27Var2.Z = null;
                a27Var2.X = false;
            }
        }
        this.N = a27Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((wo8Var = this.j0) == null || !((n92) ((af1) wo8Var).b).w)) {
            a27Var.j(x28Var, false);
        }
        a27 a27Var3 = this.N;
        boolean z6 = a27Var3.b;
        ImageView imageView = this.e;
        TextView textView = this.f;
        vo8 vo8Var = this.h;
        uo8 uo8Var = this.a;
        if (z6 && !a27Var3.d()) {
            uo8Var.r();
            vo8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = cn.M(13.0f);
            textView.setText(cn.h0(this.N.E, false, false));
        } else if (this.N.c() && d()) {
            vo8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = cn.M(0.0f);
            textView.setText(xo6.M0(2131744918, null));
        } else {
            imageView.setVisibility(8);
            vo8Var.setVisibility(4);
        }
        a27 a27Var4 = this.N;
        String str = a27Var4.g;
        ba baVar = this.h0;
        if (str != null) {
            uo8Var.p(str, null, baVar);
        } else {
            String str2 = a27Var4.c;
            if (str2 != null) {
                uo8Var.p(str2, null, baVar);
            } else if (a27Var4.I == null) {
                uo8Var.setImageDrawable(baVar);
            } else if (!a27Var4.b || a27Var4.d()) {
                a27 a27Var5 = this.N;
                uo8Var.s(a27Var5.J, a27Var5.K, true);
                uo8Var.p("thumb://" + this.N.C + ":" + this.N.I, null, baVar);
            } else {
                uo8Var.p("vthumb://" + this.N.C + ":" + this.N.I, null, baVar);
            }
        }
        boolean z7 = z2 && PhotoViewer.R0(this.N.I);
        uo8Var.getImageReceiver().u0(!z7, true);
        this.d.setAlpha(z7 ? 0.0f : 1.0f);
        vo8Var.setAlpha(z7 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(a27Var.M);
        if (a27Var.c() && d()) {
            z5 = true;
        }
        setHighQuality(z5);
        j(a27Var.N, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(e27 e27Var) {
        uo8 uo8Var;
        this.x = false;
        this.O = e27Var;
        this.r = false;
        Drawable drawable = this.M ? this.h0 : getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = e27Var.M;
        uo8 uo8Var2 = this.a;
        if (photoSize != null) {
            uo8Var2.m(xz5.i(photoSize, e27Var.K), null, drawable, e27Var);
        } else {
            TLRPC.PhotoSize photoSize2 = e27Var.L;
            if (photoSize2 != null) {
                uo8Var2.m(xz5.i(photoSize2, e27Var.K), "80_80", drawable, e27Var);
            } else {
                String str = e27Var.c;
                if (str != null) {
                    uo8Var2.p(str, null, drawable);
                } else {
                    if (TextUtils.isEmpty(e27Var.D)) {
                        TLRPC.Document document = e27Var.J;
                        if (document != null) {
                            fi7.N0(document);
                            TLRPC.VideoSize N0 = fi7.N0(e27Var.J);
                            TLRPC.Document document2 = e27Var.J;
                            if (N0 != null) {
                                uo8Var2.h(1, -1L, xz5.d(N0, e27Var.J), xz5.c(ok4.y(document2.thumbs, 90, false, null, false), e27Var.J), e27Var, null, "52_52", null);
                                uo8Var = uo8Var2;
                            } else {
                                uo8Var = uo8Var2;
                                uo8Var.m(xz5.c(ok4.y(document2.thumbs, j38.q5, false, null, false), e27Var.J), null, drawable, e27Var);
                            }
                        } else {
                            uo8Var = uo8Var2;
                            uo8Var.setImageDrawable(drawable);
                        }
                        boolean R0 = PhotoViewer.R0(e27Var.g());
                        uo8Var.getImageReceiver().u0(!R0, true);
                        this.d.setAlpha(!R0 ? 0.0f : 1.0f);
                        this.h.setAlpha(R0 ? 0.0f : 1.0f);
                        requestLayout();
                        setHasSpoiler(false);
                        setHighQuality(false);
                        j(0L, false);
                    }
                    xz5 g = xz5.g(e27Var.D);
                    if (e27Var.H && e27Var.D.endsWith("mp4")) {
                        g.p = (byte) 2;
                    }
                    uo8Var2.m(g, null, drawable, e27Var);
                }
            }
        }
        uo8Var = uo8Var2;
        boolean R02 = PhotoViewer.R0(e27Var.g());
        uo8Var.getImageReceiver().u0(!R02, true);
        this.d.setAlpha(!R02 ? 0.0f : 1.0f);
        this.h.setAlpha(R02 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(false);
        setHighQuality(false);
        j(0L, false);
    }

    public final void j(long j, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        if (z == this.a0 && j == this.W) {
            return;
        }
        this.W = j;
        this.a0 = z;
        if (j > 0) {
            spannableStringBuilder = new SpannableStringBuilder();
            if (this.k0 == null) {
                this.k0 = new SpannableString("⭐");
                pr2 pr2Var = new pr2(R.drawable.star_small_inner, 0);
                pr2Var.L = 0.7f;
                pr2Var.M = 0.7f;
                SpannableString spannableString = this.k0;
                spannableString.setSpan(pr2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.k0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.l0 == null) {
                    this.l0 = new SpannableString("l");
                    pr2 pr2Var2 = new pr2(R.drawable.msg_mini_lock2, 0);
                    SpannableString spannableString2 = this.l0;
                    spannableString2.setSpan(pr2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.l0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        uo8 uo8Var = this.a;
        uo8Var.setBlurredText(spannableStringBuilder);
        uo8Var.invalidate();
        this.b.invalidate();
    }

    public final void k(boolean z) {
        fl2 fl2Var = this.d;
        float alpha = fl2Var.getAlpha();
        if (z) {
            if (alpha == 1.0f) {
                return;
            }
        } else if (alpha == 0.0f) {
            return;
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.n = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        animatorSet2.setInterpolator(new DecelerateInterpolator());
        this.n.setDuration(180L);
        AnimatorSet animatorSet3 = this.n;
        float[] fArr = {z ? 1.0f : 0.0f};
        vo8 vo8Var = this.h;
        Property property = View.ALPHA;
        animatorSet3.playTogether(ObjectAnimator.ofFloat(vo8Var, (Property<vo8, Float>) property, fArr), ObjectAnimator.ofFloat(fl2Var, (Property<fl2, Float>) property, z ? 1.0f : 0.0f));
        this.n.addListener(new o58(this, (byte) 10));
        this.n.start();
    }

    public final void l(boolean z) {
        uo8 uo8Var;
        if6 if6Var = this.b;
        if (if6Var == null || (uo8Var = this.a) == null || uo8Var.getMeasuredHeight() <= 0 || uo8Var.getMeasuredWidth() <= 0) {
            return;
        }
        x8b x8bVar = this.T;
        if (z) {
            if (x8bVar == null) {
                this.T = x8b.e(if6Var);
            }
        } else if (x8bVar != null) {
            x8bVar.b(this);
            this.T = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        x8b x8bVar = this.T;
        if (x8bVar != null) {
            if (x8bVar.i) {
                this.T = x8b.e(this);
            } else {
                x8bVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x8b x8bVar = this.T;
        if (x8bVar != null) {
            x8bVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a27 a27Var;
        e27 e27Var;
        if (this.n0) {
            return;
        }
        if (this.d.a.q || this.b.getScaleX() != 1.0f || (((a27Var = this.N) != null && PhotoViewer.R0(a27Var.I)) || ((e27Var = this.O) != null && PhotoViewer.R0(e27Var.g())))) {
            int l = or2.l(l8c.u0(l8c.R9, this.R), this.m0);
            Paint paint = this.P;
            paint.setColor(l);
            uo8 uo8Var = this.a;
            canvas.drawRect(0.0f, 0.0f, uo8Var.getMeasuredWidth(), uo8Var.getMeasuredHeight(), paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        a27 a27Var = this.N;
        if (a27Var != null && a27Var.h() && this.N.d()) {
            sb.append(xo6.M0(2131753915, null));
        } else {
            a27 a27Var2 = this.N;
            if (a27Var2 == null || !a27Var2.b) {
                sb.append(xo6.M0(2131753901, null));
            } else {
                sb.append(xo6.M0(2131753886, null) + ", " + xo6.z(this.N.E));
            }
        }
        if (this.N != null) {
            sb.append(". ");
            sb.append(xo6.D0().y0().format(this.N.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_photo, xo6.M0(2131747379, null)));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.H) {
            if (this.K) {
                this.I = View.MeasureSpec.getSize(i);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.I, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.I + this.J, TLObject.FLAG_30));
        } else {
            if (this.L) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M((this.r ? 0 : 6) + 80), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(80.0f), TLObject.FLAG_30));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0073  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.c;
        Rect rect = o0;
        frameLayout.getHitRect(rect);
        boolean z = true;
        if (motionEvent.getAction() == 0) {
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                this.x = true;
                invalidate();
                return z ? super.onTouchEvent(motionEvent) : z;
            }
        } else if (this.x) {
            if (motionEvent.getAction() == 1) {
                getParent().requestDisallowInterceptTouchEvent(true);
                this.x = false;
                playSoundEffect(0);
                sendAccessibilityEvent(1);
                this.y.c(this);
                invalidate();
            } else if (motionEvent.getAction() == 3) {
                this.x = false;
                invalidate();
            } else if (motionEvent.getAction() == 2 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                this.x = false;
                invalidate();
            }
        }
        z = false;
        if (z) {
        }
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (i == R.id.acc_action_open_photo) {
            View view = (View) getParent();
            view.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, getLeft(), (getHeight() + getTop()) - 1, 0));
            view.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, getLeft(), (getHeight() + getTop()) - 1, 0));
        }
        return super.performAccessibilityAction(i, bundle);
    }

    public void setDelegate(xo8 xo8Var) {
        this.y = xo8Var;
    }

    public void setFastScrollDelegate(wo8 wo8Var) {
        this.j0 = wo8Var;
    }

    public void setHasSpoiler(boolean z) {
        g(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2 = z && d();
        if (this.V != z2) {
            this.V = z2;
            a27 a27Var = this.N;
            if (a27Var != null) {
                boolean z3 = a27Var.b;
                ImageView imageView = this.e;
                vo8 vo8Var = this.h;
                TextView textView = this.f;
                if (z3 && !a27Var.d()) {
                    this.a.r();
                    vo8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = cn.M(13.0f);
                    textView.setText(cn.h0(this.N.E, false, false));
                    return;
                }
                if (!this.N.c()) {
                    imageView.setVisibility(8);
                    vo8Var.setVisibility(4);
                } else {
                    vo8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = cn.M(0.0f);
                    textView.setText(xo6.M0(2131744918, null));
                }
            }
        }
    }

    public void setIsVertical(boolean z) {
        this.L = z;
    }

    public void setItemSize(int i) {
        this.I = i;
        this.J = cn.M(2.0f);
        this.K = false;
        setSquareLayout(this.I);
    }

    public void setMarkPulse(float f) {
        if (this.g0 != f) {
            this.g0 = f;
            b();
        }
    }

    public void setNum(int i) {
        this.d.setNum(i);
    }

    public void setOnCheckClickListener(View.OnClickListener onClickListener) {
        this.c.setOnClickListener(onClickListener);
    }

    public void setSquareFilledByGrid(boolean z) {
        if (this.n0 != z) {
            this.n0 = z;
            invalidate();
            this.a.invalidate();
        }
    }

    public void setUnderColor(int i) {
        if (this.m0 != i) {
            this.m0 = i;
            this.a.invalidate();
            invalidate();
        }
    }
}
