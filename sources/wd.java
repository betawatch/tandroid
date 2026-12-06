// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class wd extends Dialog implements Drawable.Callback, ut7 {
    public static final /* synthetic */ int s1 = 0;
    public final Drawable A0;
    public final Rect B0;
    public final float C0;
    public m35 D0;
    public final BitmapDrawable[] E;
    public lm0 E0;
    public final boolean[] F;
    public boolean F0;
    public final AnimatorSet[] G;
    public boolean G0;
    public byte H;
    public boolean H0;
    public boolean I;
    public boolean I0;
    public int J;
    public final ed J0;
    public DialogInterface.OnCancelListener K;
    public final ed K0;
    public wd L;
    public final ArrayList L0;
    public int M;
    public float M0;
    public DialogInterface.OnClickListener N;
    public boolean N0;
    public DialogInterface.OnDismissListener O;
    public float O0;
    public mkc P;
    public final nvb P0;
    public CharSequence[] Q;
    public boolean Q0;
    public int[] R;
    public boolean R0;
    public CharSequence S;
    public int S0;
    public String T;
    public int T0;
    public CharSequence U;
    public long U0;
    public int V;
    public boolean V0;
    public View W;
    public FrameLayout W0;
    public boolean X;
    public lf0 X0;
    public int Y;
    public qd Y0;
    public byte Z;
    public int Z0;
    public int a;
    public HashMap a0;
    public int a1;
    public View b;
    public short b0;
    public int b1;
    public TextView c;
    public Drawable c0;
    public int c1;
    public dx3 d;
    public int d0;
    public int d1;
    public int e;
    public int e0;
    public boolean e1;
    public hxa f;
    public nvb f0;
    public boolean f1;
    public final byte g0;
    public boolean g1;
    public TextView h;
    public int h0;
    public ViewGroup h1;
    public boolean i0;
    public float i1;
    public boolean j0;
    public AnimatorSet j1;
    public boolean k0;
    public ValueAnimator k1;
    public g99 l0;
    public boolean l1;
    public CharSequence m0;
    public boolean m1;
    public dx3 n;
    public td n0;
    public boolean n1;
    public String o0;
    public final ed o1;
    public td p0;
    public boolean p1;
    public String q0;
    public final ed q1;
    public FrameLayout r;
    public wp9 r0;
    public final ud r1;
    public FrameLayout s;
    public String s0;
    public td t0;
    public ViewGroup u0;
    public b96 v0;
    public kd w;
    public TextView w0;
    public LinearLayout x;
    public s56 x0;
    public pd y;
    public final int[] y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public wd(int i, nvb nvbVar, Context context) {
        super(context, R.style.TransparentDialog);
        this.a = -1;
        this.e = -2;
        this.E = new BitmapDrawable[2];
        this.F = new boolean[2];
        this.G = new AnimatorSet[2];
        this.H = (byte) 12;
        this.J = svb.H5;
        this.b0 = (short) 132;
        this.e0 = -1;
        this.i0 = true;
        this.j0 = true;
        this.k0 = true;
        this.y0 = new int[2];
        this.z0 = true;
        byte b = 0;
        this.J0 = new ed(this, b);
        this.K0 = new ed(this, (byte) 4);
        this.L0 = new ArrayList();
        this.N0 = true;
        this.O0 = 0.5f;
        this.Q0 = true;
        this.Z0 = -1;
        this.o1 = new ed(this, 1 == true ? 1 : 0);
        this.q1 = new ed(this, (byte) 2);
        this.r1 = new ud(this, b);
        this.P0 = svb.b1(nvbVar);
        this.g0 = i;
        int i2 = svb.h5;
        this.Z0 = i2;
        int h = h(i2);
        this.S0 = h;
        Object[] objArr = ul.B(h) < 0.721f;
        this.R0 = fma.o() >= 2 && (Build.VERSION.SDK_INT < 31 || wc6.e(256)) && objArr == true;
        Rect rect = new Rect();
        this.B0 = rect;
        if (i != 3 || this.R0) {
            Drawable e = f10.e(context, R.drawable.popup_fixed_alert4);
            this.A0 = e;
            this.C0 = i == 3 ? 0.55f : objArr != false ? 0.8f : 0.985f;
            e.setColorFilter(new PorterDuffColorFilter(this.S0, PorterDuff.Mode.MULTIPLY));
            e.getPadding(rect);
        }
        this.I = i == 3;
    }

    public static boolean b(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (b(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public final void a(float f) {
        Window window = getWindow();
        if (window == null || this.i1 <= 0.0f) {
            return;
        }
        ValueAnimator valueAnimator = this.k1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(window.getAttributes().dimAmount, f);
        this.k1 = ofFloat;
        ofFloat.addUpdateListener(new id(this, ofFloat, window, (byte) 0));
        ofFloat.setDuration(220L).setInterpolator(n63.j);
        ofFloat.start();
    }

    public final AnimatorSet c(float f, float f2) {
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator(2.5f);
        DecelerateInterpolator decelerateInterpolator2 = new DecelerateInterpolator(1.5f);
        ArrayList arrayList = new ArrayList();
        qd qdVar = this.Y0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qdVar, (Property<qd, Float>) View.SCALE_X, qdVar.getScaleX(), f);
        qd qdVar2 = this.Y0;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(qdVar2, (Property<qd, Float>) View.SCALE_Y, qdVar2.getScaleY(), f);
        ofFloat.setDuration(220L).setInterpolator(decelerateInterpolator);
        ofFloat2.setDuration(220L).setInterpolator(decelerateInterpolator);
        arrayList.add(ofFloat);
        arrayList.add(ofFloat2);
        ViewGroup viewGroup = this.h1;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) View.ALPHA, viewGroup.getAlpha(), f2);
        ofFloat3.setDuration(150L).setInterpolator(decelerateInterpolator2);
        arrayList.add(ofFloat3);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    public final void d(long j) {
        long currentTimeMillis = System.currentTimeMillis() - this.U0;
        if (currentTimeMillis < j) {
            ul.f3(new ed(this, (byte) 0), currentTimeMillis - j);
        } else {
            dismiss();
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dx3 dx3Var;
        if (i != yt7.n4 || (dx3Var = this.n) == null) {
            return;
        }
        dx3Var.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Activity X;
        mkc mkcVar = this.P;
        Object[] objArr = 0;
        if (mkcVar != null) {
            this.P = null;
            mkcVar.a(new ed(this, objArr == true ? 1 : 0));
            return;
        }
        if (this.f1) {
            return;
        }
        this.f1 = true;
        yt7.e().n(this, yt7.n4);
        DialogInterface.OnDismissListener onDismissListener = this.O;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        wd wdVar = this.L;
        if (wdVar != null) {
            wdVar.dismiss();
        }
        if (this.g1 && this.Y0 != null && this.h1 != null && super.isShowing()) {
            Window window = getWindow();
            View peekDecorView = window != null ? window.peekDecorView() : null;
            if (peekDecorView != null && peekDecorView.isAttachedToWindow() && ((X = ul.X(getContext())) == null || (!X.isFinishing() && !X.isDestroyed()))) {
                AnimatorSet animatorSet = this.j1;
                if (animatorSet != null) {
                    this.j1 = null;
                    animatorSet.cancel();
                }
                this.p1 = false;
                ul.r(this.q1);
                ValueAnimator valueAnimator = this.k1;
                if (valueAnimator != null) {
                    this.k1 = null;
                    valueAnimator.cancel();
                }
                this.l1 = true;
                this.m1 = false;
                byte b = 3;
                this.n1 = Build.VERSION.SDK_INT < 30 || !wra.x(peekDecorView, new ed(this, b));
                AnimatorSet c = c(0.9f, 0.0f);
                this.j1 = c;
                c.addListener(new v5(this, c, b));
                c.start();
                a(0.0f);
                ul.f3(this.o1, 500L);
                return;
            }
        }
        e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.l1 || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.l1 || super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        this.l1 = false;
        ul.r(this.o1);
        try {
            super.dismiss();
        } catch (Throwable unused) {
        }
        ul.r(this.K0);
        m35 m35Var = this.D0;
        if (m35Var != null) {
            Bitmap bitmap = m35Var.d;
            m35Var.b(null);
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.D0 = null;
        }
        this.E0 = null;
    }

    public final View f(int i) {
        ViewGroup viewGroup = this.u0;
        if (viewGroup != null) {
            return viewGroup.findViewWithTag(Integer.valueOf(i));
        }
        return null;
    }

    public final int g() {
        int min = Math.min(ul.Q1() ? ul.P1() ? ul.M(446.0f) : ul.M(496.0f) : ul.M(356.0f), (ul.q.x - ul.M(48.0f)) - (this.T0 << 1));
        Rect rect = this.B0;
        return min + rect.left + rect.right;
    }

    public int h(int i) {
        return svb.w0(i, this.P0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ViewGroup i(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        lm0 lm0Var;
        float f5;
        float f6;
        float f7;
        qd qdVar = new qd(this, getContext());
        this.Y0 = qdVar;
        final byte b = 1;
        qdVar.setOrientation(1);
        boolean z2 = this.R0;
        byte b2 = this.g0;
        byte b3 = 3;
        final byte b4 = 0;
        if ((z2 || b2 == 3) && b2 != 2) {
            this.Y0.setBackground(null);
            this.Y0.setPadding(0, 0, 0, 0);
            if (this.R0) {
                this.Y0.setWillNotDraw(false);
            }
        } else {
            this.Y0.setBackground(null);
            this.Y0.setPadding(0, 0, 0, 0);
            this.Y0.setBackground(this.A0);
            qd qdVar2 = this.Y0;
            int M = ul.M(8.0f);
            float M2 = ul.M(20.0f);
            mj mjVar = wpc.a;
            qdVar2.setOutlineProvider(new upc(M, M2));
            this.Y0.setClipToOutline(true);
        }
        ViewGroup viewGroup = this.Y0;
        boolean z3 = this.V0;
        nvb nvbVar = this.P0;
        if (z3) {
            if (this.W0 == null) {
                FrameLayout frameLayout = new FrameLayout(getContext());
                this.W0 = frameLayout;
                frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: hd
                    public final /* synthetic */ wd b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b5 = b4;
                        wd wdVar = this.b;
                        switch (b5) {
                            case 0:
                                wdVar.dismiss();
                                break;
                            case 1:
                                new r6b(wdVar.getContext(), wdVar.P0).show();
                                break;
                            default:
                                DialogInterface.OnClickListener onClickListener = wdVar.N;
                                if (onClickListener != null) {
                                    onClickListener.onClick(wdVar, ((Integer) view.getTag()).intValue());
                                }
                                wdVar.dismiss();
                                break;
                        }
                    }
                });
            }
            if (this.X0 == null) {
                lf0 lf0Var = new lf0(uic.t0, nvbVar, getContext());
                this.X0 = lf0Var;
                b7f.a(lf0Var);
                this.X0.setOnClickListener(new View.OnClickListener(this) { // from class: hd
                    public final /* synthetic */ wd b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b5 = b;
                        wd wdVar = this.b;
                        switch (b5) {
                            case 0:
                                wdVar.dismiss();
                                break;
                            case 1:
                                new r6b(wdVar.getContext(), wdVar.P0).show();
                                break;
                            default:
                                DialogInterface.OnClickListener onClickListener = wdVar.N;
                                if (onClickListener != null) {
                                    onClickListener.onClick(wdVar, ((Integer) view.getTag()).intValue());
                                }
                                wdVar.dismiss();
                                break;
                        }
                    }
                });
            }
            ul.D2(this.Y0);
            ul.D2(this.X0);
            this.W0.addView(this.Y0, n0f.e(-2, -2, 17));
            this.W0.addView(this.X0, n0f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            viewGroup = this.W0;
        }
        if (z) {
            if (this.V0) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = yt7.D1;
                setContentView(viewGroup, layoutParams);
            } else if (this.a > 0) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 17;
                setContentView(viewGroup, layoutParams2);
            } else {
                setContentView(viewGroup);
            }
        }
        Object[] objArr = (this.m0 == null && this.o0 == null && this.q0 == null && this.s0 == null) ? false : true;
        if (this.V == 0 && this.Y == 0 && this.c0 == null) {
            View view = this.W;
            if (view != null) {
                view.setPadding(0, 0, 0, 0);
                f = 16.0f;
                this.Y0.addView(this.W, n0f.t(-1, this.b0, 51, 0, 0, 0, 0));
            } else {
                f = 16.0f;
            }
        } else {
            f = 16.0f;
            g99 g99Var = new g99(getContext());
            this.l0 = g99Var;
            Drawable drawable = this.c0;
            if (drawable != null) {
                g99Var.setImageDrawable(drawable);
                Drawable drawable2 = this.c0;
                if (drawable2 instanceof ez) {
                    ez ezVar = (ez) drawable2;
                    this.l0.addOnAttachStateChangeListener(new jd(ezVar, b4));
                    ezVar.a(this.l0);
                }
            } else {
                int i = this.V;
                if (i != 0) {
                    g99Var.setImageResource(i);
                } else {
                    g99Var.setAutoRepeat(this.Q0);
                    g99 g99Var2 = this.l0;
                    int i2 = this.Y;
                    byte b5 = this.Z;
                    g99Var2.f(i2, b5, b5, null);
                    if (this.a0 != null) {
                        d99 animatedDrawable = this.l0.getAnimatedDrawable();
                        for (Map.Entry entry : this.a0.entrySet()) {
                            String str = (String) entry.getKey();
                            Integer num = (Integer) entry.getValue();
                            num.getClass();
                            animatedDrawable.s.put(str, num);
                            animatedDrawable.C();
                        }
                        this.a1 = this.d0;
                    }
                    this.l0.d();
                }
            }
            this.l0.setScaleType(ImageView.ScaleType.CENTER);
            if (this.X) {
                this.l0.setBackground(new vd(this.l0, this.d0, ul.M(52.0f) + this.Z, this.e0, this.f0));
                this.b0 = (short) 92;
            } else {
                int i3 = this.e0;
                g99 g99Var3 = this.l0;
                if (i3 >= 0) {
                    qwb.B(g99Var3, svb.c0(ul.M(10.0f), 0, this.d0), qwb.M(this.e0), this.f0);
                } else {
                    g99Var3.setBackground(svb.c0(ul.M(10.0f), 0, this.d0));
                }
            }
            boolean z4 = this.X;
            g99 g99Var4 = this.l0;
            if (z4) {
                g99Var4.setTranslationY(ul.M(16.0f));
            } else {
                g99Var4.setTranslationY(0.0f);
            }
            this.l0.setPadding(0, 0, 0, 0);
            this.Y0.addView(this.l0, n0f.t(-1, this.b0, 51, 0, 0, 0, 0));
        }
        byte b6 = 10;
        if (this.S != null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.s = frameLayout2;
            f2 = 4.0f;
            this.Y0.addView(frameLayout2, n0f.t(-2, -2, this.X ? 1 : 0, 24, 0, 24, 0));
            hxa hxaVar = new hxa(null, getContext(), false);
            this.f = hxaVar;
            yt7.i(hxaVar);
            hxa hxaVar2 = this.f;
            hxaVar2.s = (byte) 3;
            hxaVar2.setText(this.S);
            hxa hxaVar3 = this.f;
            int h = h(svb.j5);
            this.c1 = h;
            hxaVar3.setTextColor(h);
            this.f.setTextSize(1, 20.0f);
            this.f.setTypeface(ul.o());
            this.f.setGravity((this.X ? 1 : fg6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout3 = this.s;
            hxa hxaVar4 = this.f;
            boolean z5 = this.X;
            frameLayout3.addView(hxaVar4, n0f.d(-2, -2.0f, (z5 ? 1 : fg6.a0 ? 5 : 3) | 48, 0.0f, 19.0f, 0.0f, z5 ? 4.0f : this.T != null ? 2 : this.Q != null ? 14 : 10));
        } else {
            f2 = 4.0f;
        }
        String str2 = this.T;
        ud udVar = this.r1;
        if (str2 != null) {
            f3 = 20.0f;
            TextView textView = new TextView(getContext());
            this.h = textView;
            textView.setText(this.T);
            qwb.X(this.h, svb.J5, udVar);
            this.h.setTextSize(1, 14.0f);
            this.h.setGravity((fg6.a0 ? 5 : 3) | 48);
            this.Y0.addView(this.h, n0f.t(-2, -2, (fg6.a0 ? 5 : 3) | 48, 24, 0, 24, this.Q != null ? 14 : 10));
        } else {
            f3 = 20.0f;
        }
        if (b2 == 0) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) getContext().getResources().getDrawable(R.drawable.header_shadow).mutate();
            BitmapDrawable[] bitmapDrawableArr = this.E;
            bitmapDrawableArr[0] = bitmapDrawable;
            bitmapDrawableArr[1] = (BitmapDrawable) getContext().getResources().getDrawable(R.drawable.header_shadow_reverse).mutate();
            bitmapDrawableArr[0].setAlpha(0);
            bitmapDrawableArr[1].setAlpha(0);
            bitmapDrawableArr[0].setCallback(this);
            bitmapDrawableArr[1].setCallback(this);
            kd kdVar = new kd(this, getContext(), b4);
            this.w = kdVar;
            kdVar.setVerticalScrollBarEnabled(false);
            ul.w3(this.w, h(svb.A5));
            this.Y0.addView(this.w, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.x = linearLayout;
            linearLayout.setOrientation(1);
            f4 = 0.0f;
            this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        } else {
            f4 = 0.0f;
        }
        dx3 dx3Var = new dx3(getContext());
        this.n = dx3Var;
        yt7.i(dx3Var);
        dx3 dx3Var2 = this.n;
        int h2 = h(this.X ? svb.y6 : svb.j5);
        this.d1 = h2;
        dx3Var2.setTextColor(h2);
        this.n.setTextSize(1, f);
        this.n.setMovementMethod(new ql(b4));
        qwb.G(this.n, svb.k5, udVar);
        if (!this.i0) {
            this.n.setClickable(false);
            this.n.setEnabled(false);
        }
        this.n.setGravity((this.X ? 1 : fg6.a0 ? 5 : 3) | 48);
        if (b2 == 2) {
            this.Y0.addView(this.n, n0f.t(-2, -2, (fg6.a0 ? 5 : 3) | 48, 24, this.S == null ? 19 : 0, 24, 20));
            b96 b96Var = new b96(getContext());
            this.v0 = b96Var;
            b96Var.a(false, this.h0 / 100.0f);
            this.v0.setProgressColor(h(svb.F5));
            this.v0.setBackColor(h(svb.G5));
            this.Y0.addView(this.v0, n0f.t(-1, 4, 19, 24, 0, 24, 0));
            TextView textView2 = new TextView(getContext());
            this.w0 = textView2;
            textView2.setTypeface(ul.o());
            this.w0.setGravity((fg6.a0 ? 5 : 3) | 48);
            qwb.X(this.w0, svb.q5, udVar);
            this.w0.setTextSize(1, 14.0f);
            this.Y0.addView(this.w0, n0f.t(-2, -2, (fg6.a0 ? 5 : 3) | 48, 23, 4, 23, 24));
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        } else if (b2 == 3) {
            super.setCanceledOnTouchOutside(false);
            setCancelable(false);
            this.r = new FrameLayout(getContext());
            int i4 = svb.M5;
            this.Z0 = i4;
            this.S0 = h(i4);
            if (!this.R0) {
                this.r.setBackgroundDrawable(svb.b0(ul.M(18.0f), this.S0));
            }
            this.Y0.addView(this.r, n0f.r(86, 86, 17));
            RadialProgressView radialProgressView = new RadialProgressView(getContext(), nvbVar);
            radialProgressView.setSize(ul.M(32.0f));
            radialProgressView.setProgressColor(h(svb.N5));
            this.r.addView(radialProgressView, n0f.e(86, 86, 17));
        } else {
            dx3 dx3Var3 = this.d;
            if (dx3Var3 != null) {
                this.x.addView(dx3Var3, n0f.k(22.0f, 4.0f, 22.0f, 12.0f, -1, -2));
            }
            this.x.addView(this.n, n0f.t(-2, -2, (this.X ? 1 : fg6.a0 ? 5 : 3) | 48, 24, 0, 24, (this.b == null && this.Q == null) ? (byte) 0 : this.H));
            TextView textView3 = this.c;
            if (textView3 != null) {
                this.x.addView(textView3, n0f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
            }
        }
        boolean isEmpty = TextUtils.isEmpty(this.U);
        dx3 dx3Var4 = this.n;
        byte b7 = 8;
        if (isEmpty) {
            dx3Var4.setVisibility(8);
        } else {
            dx3Var4.setText(this.U);
            this.n.setVisibility(0);
        }
        if (this.Q != null) {
            int i5 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.Q;
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (charSequenceArr[i5] != null) {
                    nd ndVar = new nd(getContext(), nvbVar);
                    CharSequence charSequence = this.Q[i5];
                    int[] iArr = this.R;
                    ndVar.a(iArr != null ? iArr[i5] : 0, charSequence);
                    ndVar.setTag(Integer.valueOf(i5));
                    this.L0.add(ndVar);
                    this.x.addView(ndVar, n0f.o(-1, 50));
                    final byte b8 = 2;
                    ndVar.setOnClickListener(new View.OnClickListener(this) { // from class: hd
                        public final /* synthetic */ wd b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b52 = b8;
                            wd wdVar = this.b;
                            switch (b52) {
                                case 0:
                                    wdVar.dismiss();
                                    break;
                                case 1:
                                    new r6b(wdVar.getContext(), wdVar.P0).show();
                                    break;
                                default:
                                    DialogInterface.OnClickListener onClickListener = wdVar.N;
                                    if (onClickListener != null) {
                                        onClickListener.onClick(wdVar, ((Integer) view2.getTag()).intValue());
                                    }
                                    wdVar.dismiss();
                                    break;
                            }
                        }
                    });
                }
                i5++;
            }
        }
        View view2 = this.b;
        if (view2 != null) {
            if (view2.getParent() != null) {
                ((ViewGroup) this.b.getParent()).removeView(this.b);
            }
            this.x.addView(this.b, n0f.o(-1, this.e));
        }
        if (objArr != false) {
            if (!this.G0) {
                TextPaint textPaint = new TextPaint();
                to9.p(textPaint, ul.M(16.0f));
                CharSequence charSequence2 = this.m0;
                int measureText = charSequence2 != null ? (int) (textPaint.measureText(charSequence2, 0, charSequence2.length()) + ul.M(24.0f) + f4) : 0;
                if (this.o0 != null) {
                    if (measureText > 0) {
                        measureText += ul.M(8.0f);
                    }
                    String str3 = this.o0;
                    measureText = (int) (textPaint.measureText((CharSequence) str3, 0, str3.length()) + ul.M(24.0f) + measureText);
                }
                if (this.q0 != null) {
                    if (measureText > 0) {
                        measureText += ul.M(8.0f);
                    }
                    String str4 = this.q0;
                    measureText = (int) (textPaint.measureText((CharSequence) str4, 0, str4.length()) + ul.M(24.0f) + measureText);
                }
                if (this.s0 != null) {
                    if (measureText > 0) {
                        measureText += ul.M(8.0f);
                    }
                    String str5 = this.s0;
                    measureText = (int) (textPaint.measureText((CharSequence) str5, 0, str5.length()) + ul.M(24.0f) + measureText);
                }
                if (measureText > ul.q.x - ul.M(64.0f)) {
                    if (!this.H0 || this.m0 == null || this.o0 == null || this.q0 == null || this.s0 == null) {
                        this.G0 = true;
                    } else {
                        this.I0 = true;
                    }
                }
            }
            if (this.G0) {
                LinearLayout linearLayout2 = new LinearLayout(getContext());
                linearLayout2.setOrientation(1);
                this.u0 = linearLayout2;
            } else {
                this.u0 = new ld(b4, getContext(), this);
            }
            TextView textView4 = this.c;
            ViewGroup viewGroup2 = this.u0;
            if (textView4 != null) {
                viewGroup2.setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(f2));
                this.u0.setTranslationY(-ul.M(6.0f));
            } else {
                viewGroup2.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
            }
            this.Y0.addView(this.u0, n0f.o(-1, this.I0 ? 96 : 52));
            if (this.X) {
                this.u0.setTranslationY(-ul.M(8.0f));
            }
            if (this.m0 != null) {
                f5 = 64.0f;
                md mdVar = new md(getContext(), b4);
                mdVar.setMinWidth(ul.M(64.0f));
                mdVar.setTag(-1);
                mdVar.setTextSize(1, 16.0f);
                qwb.X(mdVar, this.J, udVar);
                mdVar.setGravity(17);
                mdVar.setTypeface(ul.o());
                mdVar.setText(this.m0);
                f6 = 6.0f;
                mdVar.setBackground(svb.I0(ul.M(f3), h(this.J)));
                mdVar.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
                boolean z6 = this.G0;
                ViewGroup viewGroup3 = this.u0;
                f7 = 12.0f;
                if (z6) {
                    viewGroup3.addView(mdVar, n0f.r(-1, 40, 7));
                } else {
                    viewGroup3.addView(mdVar, n0f.e(-2, 40, 53));
                }
                mdVar.setOnClickListener(new t(this, mdVar, b7));
            } else {
                f5 = 64.0f;
                f6 = 6.0f;
                f7 = 12.0f;
            }
            if (this.o0 != null) {
                md mdVar2 = new md(getContext(), b);
                mdVar2.setMinWidth(ul.M(f5));
                mdVar2.setTag(-2);
                mdVar2.setTextSize(1, 16.0f);
                qwb.X(mdVar2, this.J, udVar);
                mdVar2.setGravity(17);
                mdVar2.setTypeface(ul.o());
                mdVar2.setEllipsize(TextUtils.TruncateAt.END);
                mdVar2.setSingleLine(true);
                mdVar2.setText(this.o0.toString());
                mdVar2.setBackground(svb.I0(ul.M(f3), h(this.J)));
                mdVar2.setPadding(ul.M(f7), 0, ul.M(f7), 0);
                boolean z7 = this.G0;
                ViewGroup viewGroup4 = this.u0;
                if (z7) {
                    viewGroup4.addView(mdVar2, 0, n0f.r(-1, 40, 7));
                } else {
                    viewGroup4.addView(mdVar2, n0f.e(-2, 40, 53));
                }
                mdVar2.setOnClickListener(new t(this, mdVar2, (byte) 9));
            }
            if (this.s0 != null) {
                md mdVar3 = new md(getContext(), (byte) 2);
                mdVar3.setMinWidth(ul.M(f5));
                mdVar3.setTag(-3);
                mdVar3.setTextSize(1, 16.0f);
                qwb.X(mdVar3, this.J, udVar);
                mdVar3.setGravity(17);
                mdVar3.setTypeface(ul.o());
                mdVar3.setEllipsize(TextUtils.TruncateAt.END);
                mdVar3.setSingleLine(true);
                mdVar3.setText(this.s0.toString());
                mdVar3.setBackground(svb.I0(ul.M(f3), h(this.J)));
                mdVar3.setPadding(ul.M(f7), 0, ul.M(f7), 0);
                boolean z8 = this.G0;
                ViewGroup viewGroup5 = this.u0;
                if (z8) {
                    viewGroup5.addView(mdVar3, 1, n0f.r(-1, 40, 7));
                } else {
                    viewGroup5.addView(mdVar3, n0f.e(-2, 40, 51));
                }
                mdVar3.setOnClickListener(new t(this, mdVar3, b6));
            }
            if (this.q0 != null) {
                md mdVar4 = new md(getContext(), b3);
                mdVar4.setMinWidth(ul.M(f5));
                mdVar4.setTag(-4);
                mdVar4.setTextSize(1, 16.0f);
                qwb.X(mdVar4, this.J, udVar);
                mdVar4.setGravity(17);
                mdVar4.setTypeface(ul.o());
                mdVar4.setEllipsize(TextUtils.TruncateAt.END);
                mdVar4.setSingleLine(true);
                mdVar4.setText(this.q0.toString());
                mdVar4.setBackground(svb.I0(ul.M(f3), h(this.J)));
                mdVar4.setPadding(ul.M(f7), 0, ul.M(f7), 0);
                boolean z9 = this.G0;
                ViewGroup viewGroup6 = this.u0;
                if (z9) {
                    viewGroup6.addView(mdVar4, 0, n0f.r(-1, 40, 7));
                } else {
                    viewGroup6.addView(mdVar4, n0f.e(-2, 40, 53));
                }
                mdVar4.setOnClickListener(new t(this, mdVar4, (byte) 11));
            }
            if (this.G0) {
                for (int i6 = 1; i6 < this.u0.getChildCount(); i6++) {
                    ((ViewGroup.MarginLayoutParams) this.u0.getChildAt(i6).getLayoutParams()).topMargin = ul.M(f6);
                }
            }
        }
        Window window = getWindow();
        WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams();
        layoutParams3.copyFrom(window.getAttributes());
        if (this.V0) {
            layoutParams3.width = -1;
            layoutParams3.height = -1;
            layoutParams3.flags |= 1024;
            this.M = ul.q.x;
            this.Y0.getLayoutParams().width = g();
            window.setWindowAnimations(R.style.DialogNoAnimation);
        } else if (b2 == 3) {
            layoutParams3.width = -1;
        } else {
            if (this.N0) {
                layoutParams3.dimAmount = this.O0;
                layoutParams3.flags |= 2;
            } else {
                layoutParams3.dimAmount = f4;
                layoutParams3.flags ^= 2;
            }
            this.M = ul.q.x;
            layoutParams3.width = g();
        }
        if (z && Build.VERSION.SDK_INT >= 30) {
            this.g1 = true;
            this.h1 = viewGroup;
            window.setWindowAnimations(R.style.DialogNoAnimation);
            float f8 = (layoutParams3.flags & 2) != 0 ? layoutParams3.dimAmount : 0.0f;
            this.i1 = f8;
            if (f8 > 0.0f) {
                layoutParams3.dimAmount = 0.0f;
            }
        }
        View view3 = this.b;
        if (view3 != null && this.z0 && b(view3)) {
            layoutParams3.flags &= -131073;
            layoutParams3.softInputMode = 16;
        } else {
            layoutParams3.flags |= 131072;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams3.layoutInDisplayCutoutMode = 0;
        }
        if (this.R0) {
            m35 m35Var = this.D0;
            if (m35Var != null) {
                Bitmap bitmap = m35Var.d;
                lm0Var = null;
                m35Var.b(null);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.D0 = null;
            } else {
                lm0Var = null;
            }
            this.E0 = lm0Var;
            ul.l2(new og2(this, (byte) 2), 8.0f);
        }
        window.setAttributes(layoutParams3);
        return viewGroup;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        this.w.invalidate();
        this.x.invalidate();
    }

    @Override // android.app.Dialog
    public boolean isShowing() {
        return super.isShowing() && !this.l1;
    }

    public final p11 j(int i, boolean z, boolean z2) {
        View f = f(i);
        if (z2) {
            this.k0 = false;
        }
        gd gdVar = new gd(f, (byte) 0);
        we7 we7Var = new we7((Object) this, (Object) f, z, (byte) 4);
        p11 p11Var = new p11();
        p11Var.a = gdVar;
        p11Var.c = we7Var;
        return p11Var;
    }

    public final void k() {
        TextView textView = (TextView) f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, this.r1);
        }
    }

    public final void l(int i, boolean z) {
        boolean[] zArr = this.F;
        if (z) {
            if (zArr[i]) {
                return;
            }
        } else if (!zArr[i]) {
            return;
        }
        zArr[i] = z;
        AnimatorSet[] animatorSetArr = this.G;
        AnimatorSet animatorSet = animatorSetArr[i];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[i] = animatorSet2;
        BitmapDrawable bitmapDrawable = this.E[i];
        byte b = 1;
        if (bitmapDrawable != null) {
            animatorSet2.playTogether(ObjectAnimator.ofInt(bitmapDrawable, "alpha", z ? yt7.d4 : 0));
        }
        animatorSetArr[i].setDuration(150L);
        animatorSetArr[i].addListener(new a8(this, i, b));
        try {
            animatorSetArr[i].start();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void m(int i) {
        this.Z0 = -1;
        this.S0 = i;
        Drawable drawable = this.A0;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.S0, PorterDuff.Mode.MULTIPLY));
        }
        lm0 lm0Var = this.E0;
        if (lm0Var != null) {
            lm0Var.updateColors();
        }
    }

    public final void n(boolean z) {
        if (this.F0) {
            return;
        }
        this.F0 = true;
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (this.F0) {
            attributes.softInputMode = 16;
            attributes.flags &= -131073;
        } else {
            attributes.softInputMode = 48;
            attributes.flags |= 131072;
        }
        window.setAttributes(attributes);
    }

    public final void o(int i, int i2, int i3) {
        if (i >= 0) {
            ArrayList arrayList = this.L0;
            if (i < arrayList.size()) {
                nd ndVar = (nd) arrayList.get(i);
                ndVar.a.setTextColor(i2);
                ndVar.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        super.onBackPressed();
        s56 s56Var = this.x0;
        if (s56Var != null) {
            s56Var.r(this, -2);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        i(true);
        yt7.e().b(this, yt7.n4);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.p1) {
            ed edVar = this.q1;
            ul.r(edVar);
            ul.e3(edVar);
        }
    }

    public final void p(String str) {
        this.U = str;
        if (this.n != null) {
            boolean isEmpty = TextUtils.isEmpty(str);
            dx3 dx3Var = this.n;
            if (isEmpty) {
                dx3Var.setVisibility(8);
            } else {
                dx3Var.setText(this.U);
                this.n.setVisibility(0);
            }
        }
    }

    public final void q(int i) {
        this.h0 = i;
        b96 b96Var = this.v0;
        if (b96Var != null) {
            b96Var.a(true, i / 100.0f);
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        }
    }

    public final void r(int i) {
        this.e1 = true;
        hxa hxaVar = this.f;
        if (hxaVar != null) {
            hxaVar.setTextColor(i);
        }
        dx3 dx3Var = this.n;
        if (dx3Var != null) {
            dx3Var.setTextColor(i);
        }
    }

    public final void s() {
        if (this.j0 && this.L == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.P0, getContext());
            String M0 = fg6.M0(2131744431, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131744432, null);
            alertDialog$Builder.j(fg6.M0(2131742807, null), null);
            alertDialog$Builder.g(fg6.M0(2131744440, null), new fd(this));
            alertDialog$Builder.i(new o1(this, (byte) 1));
            try {
                this.L = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        kd kdVar = this.w;
        if (kdVar != null) {
            kdVar.postDelayed(runnable, j);
        }
    }

    @Override // android.app.Dialog
    public final void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.K = onCancelListener;
        super.setOnCancelListener(onCancelListener);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.S = charSequence;
        hxa hxaVar = this.f;
        if (hxaVar != null) {
            hxaVar.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (ul.M1(getContext())) {
            this.f1 = false;
            super.show();
            if (this.g1 && this.Y0 != null && this.h1 != null) {
                boolean z = this.l1;
                this.l1 = false;
                ul.r(this.o1);
                AnimatorSet animatorSet = this.j1;
                if (animatorSet != null) {
                    this.j1 = null;
                    animatorSet.cancel();
                }
                this.p1 = false;
                ed edVar = this.q1;
                ul.r(edVar);
                ValueAnimator valueAnimator = this.k1;
                if (valueAnimator != null) {
                    this.k1 = null;
                    valueAnimator.cancel();
                }
                if (!z) {
                    this.Y0.setScaleX(0.9f);
                    this.Y0.setScaleY(0.9f);
                    this.h1.setAlpha(0.0f);
                }
                AnimatorSet c = c(1.0f, 1.0f);
                this.j1 = c;
                c.start();
                View peekDecorView = getWindow() != null ? getWindow().peekDecorView() : null;
                if (peekDecorView == null || !peekDecorView.hasWindowFocus()) {
                    this.p1 = true;
                    ul.f3(edVar, 500L);
                } else {
                    a(this.i1);
                }
            }
            FrameLayout frameLayout = this.r;
            if (frameLayout != null && this.g0 == 3) {
                frameLayout.setScaleX(0.0f);
                this.r.setScaleY(0.0f);
                this.r.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.3f)).setDuration(190L).start();
            }
            this.U0 = System.currentTimeMillis();
        }
    }

    public void t(long j) {
        ed edVar = this.K0;
        ul.r(edVar);
        ul.f3(edVar, j);
    }

    public final void u() {
        g99 g99Var;
        int w0;
        if (this.e0 < 0 || this.a0 == null || (g99Var = this.l0) == null || g99Var.getAnimatedDrawable() == null || (w0 = svb.w0(this.e0, this.f0)) == this.a1) {
            return;
        }
        d99 animatedDrawable = this.l0.getAnimatedDrawable();
        for (Map.Entry entry : this.a0.entrySet()) {
            if (entry.getValue() != null && ((Integer) entry.getValue()).intValue() == this.a1) {
                entry.setValue(Integer.valueOf(w0));
                animatedDrawable.M(w0, (String) entry.getKey());
            }
        }
        this.a1 = w0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        kd kdVar = this.w;
        if (kdVar != null) {
            kdVar.removeCallbacks(runnable);
        }
    }

    public wd(Context context) {
        this(3, null, context);
    }
}
