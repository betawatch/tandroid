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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yn8 extends FrameLayout implements zh5 {
    public static final Rect o0 = new Rect();
    public boolean H;
    public int I;
    public int J;
    public boolean K;
    public boolean L;
    public final boolean M;
    public l17 N;
    public p17 O;
    public final Paint P;
    public AnimatorSet Q;
    public final z6c R;
    public z7b S;
    public y7b T;
    public boolean U;
    public boolean V;
    public long W;
    public final un8 a;
    public boolean a0;
    public final ff6 b;
    private Path b0;
    public final FrameLayout c;
    public Bitmap c0;
    public final dl2 d;
    public Float d0;
    public final ImageView e;
    public float e0;
    public final TextView f;
    public float f0;
    public float g0;
    public final vn8 h;
    public final ba h0;
    public float i0;
    public wn8 j0;
    public SpannableString k0;
    public SpannableString l0;
    public int m0;
    public AnimatorSet n;
    public boolean n0;
    public boolean r;
    public boolean s;
    public final p18 w;
    public boolean x;
    public xn8 y;

    public yn8(Context context, z6c z6cVar) {
        super(context);
        this.w = new p18(this, (byte) 28);
        this.M = true;
        this.P = new Paint();
        this.b0 = new Path();
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        this.g0 = 1.0f;
        this.h0 = new ba(this);
        this.i0 = 1.0f;
        this.m0 = -1;
        this.R = z6cVar;
        setWillNotDraw(false);
        ff6 ff6Var = new ff6((byte) 8, context, this);
        this.b = ff6Var;
        addView(ff6Var, eff.c(80.0f, 80));
        un8 un8Var = new un8(this, context);
        this.a = un8Var;
        un8Var.setBlurAllowed(true);
        ff6Var.addView(un8Var, eff.c(-1.0f, -1));
        vn8 vn8Var = new vn8(context, (byte) 0);
        vn8Var.b = new RectF();
        this.h = vn8Var;
        vn8Var.setWillNotDraw(false);
        vn8Var.setPadding(cn.M(5.0f), 0, cn.M(5.0f), 0);
        ff6Var.addView(vn8Var, eff.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.play_mini_video);
        vn8Var.addView(imageView, eff.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        vn8Var.addView(textView, eff.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        dl2 dl2Var = new dl2(24, z6cVar, context);
        this.d = dl2Var;
        dl2Var.setDrawBackgroundAsArc(7);
        dl2Var.b(d7c.Q9, d7c.R9, d7c.P9);
        addView(dl2Var, eff.d(26, 26.0f, 51, 52.0f, 4.0f, 0.0f, 0.0f));
        dl2Var.setVisibility(0);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, eff.d(42, 42.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        this.I = cn.M(80.0f);
    }

    private void setSquareLayout(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.height = i;
        layoutParams.width = i;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams2.gravity = 53;
        layoutParams2.leftMargin = 0;
        dl2 dl2Var = this.d;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) dl2Var.getLayoutParams();
        layoutParams3.gravity = 53;
        layoutParams3.leftMargin = 0;
        int M = cn.M(5.0f);
        layoutParams3.topMargin = M;
        layoutParams3.rightMargin = M;
        dl2Var.setDrawBackgroundAsArc(6);
        this.H = true;
        requestLayout();
    }

    @Override // zh5
    public final void a(float f, float f2) {
        if (f > 0.0f) {
            if (this.e0 == f && this.f0 == f2) {
                return;
            }
            this.e0 = f;
            this.f0 = f2;
            b();
            un8 un8Var = this.a;
            if (un8Var.getImageReceiver().B()) {
                return;
            }
            un8Var.invalidate();
        }
    }

    public final void b() {
        float f = 1.0f / this.e0;
        int width = getWidth();
        dl2 dl2Var = this.d;
        float right = width - dl2Var.getRight();
        float top = dl2Var.getTop();
        dl2Var.setPivotX(dl2Var.getWidth());
        dl2Var.setPivotY(0.0f);
        dl2Var.setScaleX(this.f0 * this.g0 * f);
        dl2Var.setScaleY(this.f0 * this.g0 * f);
        dl2Var.setTranslationX(right - (right * f));
        dl2Var.setTranslationY((top * f) - top);
        vn8 vn8Var = this.h;
        float left = vn8Var.getLeft();
        float height = this.b.getHeight() - vn8Var.getBottom();
        vn8Var.setPivotX(0.0f);
        vn8Var.setPivotY(vn8Var.getHeight());
        vn8Var.setScaleX(f);
        vn8Var.setScaleY(f);
        vn8Var.setTranslationX((left * f) - left);
        vn8Var.setTranslationY(height - (f * height));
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
            dl2 dl2Var = this.d;
            float f = dl2Var.a.q ? 0.787f : 1.0f;
            ff6 ff6Var = this.b;
            ff6Var.setScaleX(f);
            ff6Var.setScaleY(dl2Var.a.q ? 0.787f : 1.0f);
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
            ff6 ff6Var = this.b;
            if (z2) {
                this.Q = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ff6Var, (Property<ff6, Float>) View.SCALE_X, z ? 0.787f : 1.0f);
                ofFloat.addUpdateListener(new qg6(this, (byte) 16));
                this.Q.playTogether(ofFloat, ObjectAnimator.ofFloat(ff6Var, (Property<ff6, Float>) View.SCALE_Y, z ? 0.787f : 1.0f));
                this.Q.setDuration(200L);
                this.Q.addListener(new wp4((byte) 19, this, z));
                this.Q.start();
            } else {
                ff6Var.setScaleX(z ? 0.787f : 1.0f);
                ff6Var.setScaleY(z ? 0.787f : 1.0f);
                c();
            }
        }
        l17 l17Var = this.N;
        if (l17Var != null && l17Var.c() && d()) {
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
            un8 un8Var = this.a;
            if (isLaidOut) {
                this.c0 = cn.L3(un8Var);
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
            un8Var.setHasBlur(z);
            un8Var.invalidate();
            if (z) {
                l(z);
            }
        }
    }

    public dl2 getCheckBox() {
        return this.d;
    }

    public FrameLayout getCheckFrame() {
        return this.c;
    }

    public int getGridSquareColor() {
        if (!this.H || getVisibility() != 0 || getAlpha() != 1.0f || getScaleX() != 1.0f || getScaleY() != 1.0f || getClipToOutline()) {
            return 0;
        }
        ff6 ff6Var = this.b;
        if (ff6Var.getScaleX() == 1.0f && ff6Var.getScaleY() == 1.0f) {
            return 0;
        }
        return mr2.l(d7c.u0(d7c.R9, this.R), this.m0);
    }

    public yg0 getImageView() {
        return this.a;
    }

    public l17 getPhotoEntry() {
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

    public final void h(l17 l17Var, boolean z, boolean z2, boolean z3, boolean z4) {
        wn8 wn8Var;
        ArrayList arrayList;
        boolean z5 = false;
        this.x = false;
        l17 l17Var2 = this.N;
        p18 p18Var = this.w;
        if (l17Var2 != null && l17Var2 != l17Var) {
            ArrayList arrayList2 = l17Var2.a0;
            if (arrayList2 != null) {
                arrayList2.remove(p18Var);
            }
            if (l17Var2.Z != null && ((arrayList = l17Var2.a0) == null || arrayList.isEmpty())) {
                l17.b0.cancelRunnable(l17Var2.Z);
                l17Var2.Z = null;
                l17Var2.X = false;
            }
        }
        this.N = l17Var;
        this.r = z3;
        this.s = z4;
        if (z4 && ((wn8Var = this.j0) == null || !((l92) ((ye1) wn8Var).b).w)) {
            l17Var.j(p18Var, false);
        }
        l17 l17Var3 = this.N;
        boolean z6 = l17Var3.b;
        ImageView imageView = this.e;
        TextView textView = this.f;
        vn8 vn8Var = this.h;
        un8 un8Var = this.a;
        if (z6 && !l17Var3.d()) {
            un8Var.r();
            vn8Var.setVisibility(0);
            imageView.setVisibility(0);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = cn.M(13.0f);
            textView.setText(cn.h0(this.N.E, false, false));
        } else if (this.N.c() && d()) {
            vn8Var.setVisibility(0);
            imageView.setVisibility(8);
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = cn.M(0.0f);
            textView.setText(uo6.M0(2131744921, null));
        } else {
            imageView.setVisibility(8);
            vn8Var.setVisibility(4);
        }
        l17 l17Var4 = this.N;
        String str = l17Var4.g;
        ba baVar = this.h0;
        if (str != null) {
            un8Var.p(str, null, baVar);
        } else {
            String str2 = l17Var4.c;
            if (str2 != null) {
                un8Var.p(str2, null, baVar);
            } else if (l17Var4.I == null) {
                un8Var.setImageDrawable(baVar);
            } else if (!l17Var4.b || l17Var4.d()) {
                l17 l17Var5 = this.N;
                un8Var.s(l17Var5.J, l17Var5.K, true);
                un8Var.p("thumb://" + this.N.C + ":" + this.N.I, null, baVar);
            } else {
                un8Var.p("vthumb://" + this.N.C + ":" + this.N.I, null, baVar);
            }
        }
        boolean z7 = z2 && PhotoViewer.R0(this.N.I);
        un8Var.getImageReceiver().u0(!z7, true);
        this.d.setAlpha(z7 ? 0.0f : 1.0f);
        vn8Var.setAlpha(z7 ? 0.0f : 1.0f);
        requestLayout();
        setHasSpoiler(l17Var.M);
        if (l17Var.c() && d()) {
            z5 = true;
        }
        setHighQuality(z5);
        j(l17Var.N, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(p17 p17Var) {
        un8 un8Var;
        this.x = false;
        this.O = p17Var;
        this.r = false;
        Drawable drawable = this.M ? this.h0 : getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = p17Var.M;
        un8 un8Var2 = this.a;
        if (photoSize != null) {
            un8Var2.m(tz5.i(photoSize, p17Var.K), null, drawable, p17Var);
        } else {
            TLRPC.PhotoSize photoSize2 = p17Var.L;
            if (photoSize2 != null) {
                un8Var2.m(tz5.i(photoSize2, p17Var.K), "80_80", drawable, p17Var);
            } else {
                String str = p17Var.c;
                if (str != null) {
                    un8Var2.p(str, null, drawable);
                } else {
                    if (TextUtils.isEmpty(p17Var.D)) {
                        TLRPC.Document document = p17Var.J;
                        if (document != null) {
                            qh7.N0(document);
                            TLRPC.VideoSize N0 = qh7.N0(p17Var.J);
                            TLRPC.Document document2 = p17Var.J;
                            if (N0 != null) {
                                un8Var2.h(1, -1L, tz5.d(N0, p17Var.J), tz5.c(mk4.y(document2.thumbs, 90, false, null, false), p17Var.J), p17Var, null, "52_52", null);
                                un8Var = un8Var2;
                            } else {
                                un8Var = un8Var2;
                                un8Var.m(tz5.c(mk4.y(document2.thumbs, v28.q5, false, null, false), p17Var.J), null, drawable, p17Var);
                            }
                        } else {
                            un8Var = un8Var2;
                            un8Var.setImageDrawable(drawable);
                        }
                        boolean R0 = PhotoViewer.R0(p17Var.g());
                        un8Var.getImageReceiver().u0(!R0, true);
                        this.d.setAlpha(!R0 ? 0.0f : 1.0f);
                        this.h.setAlpha(R0 ? 0.0f : 1.0f);
                        requestLayout();
                        setHasSpoiler(false);
                        setHighQuality(false);
                        j(0L, false);
                    }
                    tz5 g = tz5.g(p17Var.D);
                    if (p17Var.H && p17Var.D.endsWith("mp4")) {
                        g.p = (byte) 2;
                    }
                    un8Var2.m(g, null, drawable, p17Var);
                }
            }
        }
        un8Var = un8Var2;
        boolean R02 = PhotoViewer.R0(p17Var.g());
        un8Var.getImageReceiver().u0(!R02, true);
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
                nr2 nr2Var = new nr2(R.drawable.star_small_inner, 0);
                nr2Var.L = 0.7f;
                nr2Var.M = 0.7f;
                SpannableString spannableString = this.k0;
                spannableString.setSpan(nr2Var, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.k0);
            spannableStringBuilder.append((CharSequence) "\u2009");
            if (z) {
                if (this.l0 == null) {
                    this.l0 = new SpannableString("l");
                    nr2 nr2Var2 = new nr2(R.drawable.msg_mini_lock2, 0);
                    SpannableString spannableString2 = this.l0;
                    spannableString2.setSpan(nr2Var2, 0, spannableString2.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) this.l0);
            } else {
                spannableStringBuilder.append((CharSequence) Long.toString(j));
            }
        } else {
            spannableStringBuilder = null;
        }
        un8 un8Var = this.a;
        un8Var.setBlurredText(spannableStringBuilder);
        un8Var.invalidate();
        this.b.invalidate();
    }

    public final void k(boolean z) {
        dl2 dl2Var = this.d;
        float alpha = dl2Var.getAlpha();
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
        vn8 vn8Var = this.h;
        Property property = View.ALPHA;
        animatorSet3.playTogether(ObjectAnimator.ofFloat(vn8Var, (Property<vn8, Float>) property, fArr), ObjectAnimator.ofFloat(dl2Var, (Property<dl2, Float>) property, z ? 1.0f : 0.0f));
        this.n.addListener(new a58(this, (byte) 10));
        this.n.start();
    }

    public final void l(boolean z) {
        un8 un8Var;
        ff6 ff6Var = this.b;
        if (ff6Var == null || (un8Var = this.a) == null || un8Var.getMeasuredHeight() <= 0 || un8Var.getMeasuredWidth() <= 0) {
            return;
        }
        y7b y7bVar = this.T;
        if (z) {
            if (y7bVar == null) {
                this.T = y7b.e(ff6Var);
            }
        } else if (y7bVar != null) {
            y7bVar.b(this);
            this.T = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        y7b y7bVar = this.T;
        if (y7bVar != null) {
            if (y7bVar.i) {
                this.T = y7b.e(this);
            } else {
                y7bVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        y7b y7bVar = this.T;
        if (y7bVar != null) {
            y7bVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        l17 l17Var;
        p17 p17Var;
        if (this.n0) {
            return;
        }
        if (this.d.a.q || this.b.getScaleX() != 1.0f || (((l17Var = this.N) != null && PhotoViewer.R0(l17Var.I)) || ((p17Var = this.O) != null && PhotoViewer.R0(p17Var.g())))) {
            int l = mr2.l(d7c.u0(d7c.R9, this.R), this.m0);
            Paint paint = this.P;
            paint.setColor(l);
            un8 un8Var = this.a;
            canvas.drawRect(0.0f, 0.0f, un8Var.getMeasuredWidth(), un8Var.getMeasuredHeight(), paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder();
        l17 l17Var = this.N;
        if (l17Var != null && l17Var.h() && this.N.d()) {
            sb.append(uo6.M0(2131753915, null));
        } else {
            l17 l17Var2 = this.N;
            if (l17Var2 == null || !l17Var2.b) {
                sb.append(uo6.M0(2131753901, null));
            } else {
                sb.append(uo6.M0(2131753886, null) + ", " + uo6.z(this.N.E));
            }
        }
        if (this.N != null) {
            sb.append(". ");
            sb.append(uo6.D0().y0().format(this.N.D * 1000));
        }
        accessibilityNodeInfo.setText(sb);
        if (this.d.a.q) {
            accessibilityNodeInfo.setSelected(true);
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_photo, uo6.M0(2131747382, null)));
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

    public void setDelegate(xn8 xn8Var) {
        this.y = xn8Var;
    }

    public void setFastScrollDelegate(wn8 wn8Var) {
        this.j0 = wn8Var;
    }

    public void setHasSpoiler(boolean z) {
        g(z, null);
    }

    public void setHighQuality(boolean z) {
        boolean z2 = z && d();
        if (this.V != z2) {
            this.V = z2;
            l17 l17Var = this.N;
            if (l17Var != null) {
                boolean z3 = l17Var.b;
                ImageView imageView = this.e;
                vn8 vn8Var = this.h;
                TextView textView = this.f;
                if (z3 && !l17Var.d()) {
                    this.a.r();
                    vn8Var.setVisibility(0);
                    imageView.setVisibility(0);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = cn.M(13.0f);
                    textView.setText(cn.h0(this.N.E, false, false));
                    return;
                }
                if (!this.N.c()) {
                    imageView.setVisibility(8);
                    vn8Var.setVisibility(4);
                } else {
                    vn8Var.setVisibility(0);
                    imageView.setVisibility(8);
                    ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = cn.M(0.0f);
                    textView.setText(uo6.M0(2131744921, null));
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
