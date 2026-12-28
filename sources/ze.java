// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class ze extends Dialog implements Drawable.Callback, uv7 {
    public static final /* synthetic */ int n1 = 0;
    public e86 A0;
    public boolean B0;
    public final Drawable C0;
    public final Rect D0;
    public final float E0;
    public y65 F0;
    public final Matrix G0;
    public final BitmapDrawable[] H;
    public in0 H0;
    public final boolean[] I;
    public boolean I0;
    public final AnimatorSet[] J;
    public boolean J0;
    public byte K;
    public boolean K0;
    public boolean L;
    public boolean L0;
    public int M;
    public final ce M0;
    public DialogInterface.OnCancelListener N;
    public final ce N0;
    public ze O;
    public final ArrayList O0;
    public int P;
    public float P0;
    public DialogInterface.OnClickListener Q;
    public boolean Q0;
    public DialogInterface.OnDismissListener R;
    public float R0;
    public d8f S;
    public final wie S0;
    public CharSequence[] T;
    public boolean T0;
    public int[] U;
    public boolean U0;
    public CharSequence V;
    public int V0;
    public String W;
    public int W0;
    public CharSequence X;
    public long X0;
    public int Y;
    public boolean Y0;
    public View Z;
    public FrameLayout Z0;
    public int a;
    public boolean a0;
    public hg0 a1;
    public View b;
    public int b0;
    public me b1;
    public TextView c;
    public byte c0;
    public int c1;
    public ry3 d;
    public HashMap d0;
    public int d1;
    public int e;
    public short e0;
    public int e1;
    public vxa f;
    public Drawable f0;
    public int f1;
    public int g0;
    public int g1;
    public TextView h;
    public int h0;
    public boolean h1;
    public wie i0;
    public boolean i1;
    public final byte j0;
    public ye j1;
    public int k0;
    public boolean k1;
    public boolean l0;
    public boolean l1;
    public boolean m0;
    public final ve m1;
    public ry3 n;
    public boolean n0;
    public sa9 o0;
    public CharSequence p0;
    public re q0;
    public FrameLayout r;
    public String r0;
    public FrameLayout s;
    public re s0;
    public String t0;
    public uq9 u0;
    public String v0;
    public he w;
    public re w0;
    public LinearLayout x;
    public ViewGroup x0;
    public le y;
    public ib6 y0;
    public TextView z0;

    /* JADX WARN: Multi-variable type inference failed */
    public ze(int i, wie wieVar, Context context) {
        super(context, R.style.TransparentDialog);
        this.a = -1;
        this.e = -2;
        this.H = new BitmapDrawable[2];
        this.I = new boolean[2];
        this.J = new AnimatorSet[2];
        this.K = (byte) 12;
        this.M = aje.B5;
        this.e0 = (short) 132;
        this.h0 = -1;
        this.l0 = true;
        this.m0 = true;
        this.n0 = true;
        this.B0 = true;
        this.G0 = new Matrix();
        byte b = 0;
        this.M0 = new ce(this, b);
        this.N0 = new ce(this, 1 == true ? 1 : 0);
        this.O0 = new ArrayList();
        this.Q0 = true;
        this.R0 = 0.5f;
        this.T0 = true;
        this.c1 = -1;
        this.k1 = true;
        this.l1 = true;
        this.m1 = new ve(this, b);
        this.S0 = wieVar;
        this.j0 = i;
        int i2 = aje.b5;
        this.c1 = i2;
        int f = f(i2);
        this.V0 = f;
        Object[] objArr = nm.B(f) < 0.721f;
        this.U0 = fna.o() >= 2 && (Build.VERSION.SDK_INT < 31 || crh.e(256)) && objArr == true;
        Rect rect = new Rect();
        this.D0 = rect;
        if (i != 3 || this.U0) {
            Drawable e = h50.e(context, R.drawable.popup_fixed_alert4);
            this.C0 = e;
            this.E0 = i == 3 ? 0.55f : objArr != false ? 0.8f : 0.985f;
            e.setColorFilter(new PorterDuffColorFilter(this.V0, PorterDuff.Mode.MULTIPLY));
            e.getPadding(rect);
        }
        this.L = i == 3;
    }

    public static boolean a(View view) {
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
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public final void b(long j) {
        long currentTimeMillis = System.currentTimeMillis() - this.X0;
        if (currentTimeMillis < j) {
            nm.i3(new ce(this, (byte) 0), currentTimeMillis - j);
        } else {
            dismiss();
        }
    }

    public final void c() {
        ye yeVar = this.j1;
        if (yeVar != null) {
            yeVar.b = false;
            nm.r(yeVar.f);
            yeVar.b();
        }
        try {
            super.dismiss();
        } catch (Throwable unused) {
        }
        nm.r(this.N0);
        y65 y65Var = this.F0;
        if (y65Var != null) {
            Bitmap bitmap = y65Var.f;
            y65Var.b(null);
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.F0 = null;
        }
        this.H0 = null;
    }

    public final View d(int i) {
        ViewGroup viewGroup = this.x0;
        if (viewGroup != null) {
            return viewGroup.findViewWithTag(Integer.valueOf(i));
        }
        return null;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ry3 ry3Var;
        if (i != yv7.r4 || (ry3Var = this.n) == null) {
            return;
        }
        ry3Var.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Activity X;
        d8f d8fVar = this.S;
        Object[] objArr = 0;
        if (d8fVar != null) {
            this.S = null;
            d8fVar.a(new ce(this, objArr == true ? 1 : 0));
            return;
        }
        if (this.i1) {
            return;
        }
        this.i1 = true;
        yv7.e().n(this, yv7.r4);
        DialogInterface.OnDismissListener onDismissListener = this.R;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        ze zeVar = this.O;
        if (zeVar != null) {
            zeVar.dismiss();
        }
        ye yeVar = this.j1;
        if (yeVar != null) {
            ze zeVar2 = yeVar.j;
            if (yeVar.i && zeVar2.b1 != null && super.isShowing()) {
                Window window = zeVar2.getWindow();
                View peekDecorView = window != null ? window.peekDecorView() : null;
                if (peekDecorView != null && peekDecorView.isAttachedToWindow() && ((X = nm.X(zeVar2.getContext())) == null || (!X.isFinishing() && !X.isDestroyed()))) {
                    yeVar.b();
                    yeVar.b = true;
                    yeVar.e++;
                    yeVar.c = false;
                    yeVar.d = Build.VERSION.SDK_INT < 30 || !asa.y(peekDecorView, new b1(yeVar, (byte) 12));
                    AnimatorSet d = yeVar.d(0.9f, 0.0f, yeVar.e());
                    yeVar.a = d;
                    d.addListener(new u5((Object) yeVar, (Object) d, (byte) 3));
                    d.start();
                    ce ceVar = yeVar.f;
                    float f = 1.0f;
                    try {
                        f = Math.max(0.0f, Settings.Global.getFloat(zeVar2.getContext().getContentResolver(), "animator_duration_scale", 1.0f));
                    } catch (Throwable unused) {
                    }
                    nm.i3(ceVar, ((long) (f * 220.0f)) + 500);
                    return;
                }
            }
        }
        c();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        ye yeVar = this.j1;
        return (yeVar != null && yeVar.b) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ye yeVar = this.j1;
        return (yeVar != null && yeVar.b) || super.dispatchTouchEvent(motionEvent);
    }

    public final int e() {
        int min = Math.min(nm.S1() ? nm.R1() ? nm.M(446.0f) : nm.M(496.0f) : nm.M(356.0f), (nm.q.x - nm.M(48.0f)) - (this.W0 << 1));
        Rect rect = this.D0;
        return min + rect.left + rect.right;
    }

    public int f(int i) {
        return aje.u0(i, this.S0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View g(boolean z) {
        float f;
        float f2;
        boolean z2;
        float f3;
        float f4;
        float f5;
        in0 in0Var;
        float f6;
        float f7;
        float f8;
        me meVar = new me(this, getContext());
        this.b1 = meVar;
        meVar.setOrientation(1);
        boolean z3 = this.U0;
        byte b = this.j0;
        byte b2 = 0;
        if ((z3 || b == 3) && b != 2) {
            this.b1.setBackground(null);
            this.b1.setPadding(0, 0, 0, 0);
            if (this.U0) {
                this.b1.setWillNotDraw(false);
            }
        } else {
            this.b1.setBackground(null);
            this.b1.setPadding(0, 0, 0, 0);
            this.b1.setBackground(this.C0);
            me meVar2 = this.b1;
            int M = nm.M(8.0f);
            float M2 = nm.M(20.0f);
            hk hkVar = xef.a;
            meVar2.setOutlineProvider(new vef(M, M2));
            this.b1.setClipToOutline(true);
        }
        ye yeVar = this.j1;
        if (yeVar != null) {
            yeVar.b();
        }
        ye ueVar = this.Y0 ? new ue(this) : new oe(this);
        this.j1 = ueVar;
        View f9 = ueVar.f();
        if (z) {
            this.j1.o(f9);
        }
        Object[] objArr = (this.p0 == null && this.r0 == null && this.t0 == null && this.v0 == null) ? false : true;
        if (this.Y == 0 && this.b0 == 0 && this.f0 == null) {
            View view = this.Z;
            if (view != null) {
                view.setPadding(0, 0, 0, 0);
                f = 8.0f;
                this.b1.addView(this.Z, nqh.t(-1, this.e0, 51, 0, 0, 0, 0));
            } else {
                f = 8.0f;
            }
            f2 = 16.0f;
        } else {
            f = 8.0f;
            sa9 sa9Var = new sa9(getContext());
            this.o0 = sa9Var;
            Drawable drawable = this.f0;
            if (drawable != null) {
                sa9Var.setImageDrawable(drawable);
                Drawable drawable2 = this.f0;
                if (drawable2 instanceof zz) {
                    zz zzVar = (zz) drawable2;
                    this.o0.addOnAttachStateChangeListener(new ge(zzVar, b2));
                    zzVar.a(this.o0);
                }
            } else {
                int i = this.Y;
                if (i != 0) {
                    sa9Var.setImageResource(i);
                } else {
                    sa9Var.setAutoRepeat(this.T0);
                    sa9 sa9Var2 = this.o0;
                    int i2 = this.b0;
                    byte b3 = this.c0;
                    sa9Var2.f(i2, b3, b3, null);
                    if (this.d0 != null) {
                        pa9 animatedDrawable = this.o0.getAnimatedDrawable();
                        for (Map.Entry entry : this.d0.entrySet()) {
                            String str = (String) entry.getKey();
                            Integer num = (Integer) entry.getValue();
                            num.getClass();
                            animatedDrawable.s.put(str, num);
                            animatedDrawable.C();
                        }
                        f2 = 16.0f;
                        this.d1 = this.g0;
                    } else {
                        f2 = 16.0f;
                    }
                    this.o0.d();
                    this.o0.setScaleType(ImageView.ScaleType.CENTER);
                    if (this.a0) {
                        int i3 = this.h0;
                        sa9 sa9Var3 = this.o0;
                        if (i3 >= 0) {
                            cke.B(sa9Var3, aje.a0(nm.M(10.0f), 0, this.g0), cke.M(this.h0), this.i0);
                        } else {
                            sa9Var3.setBackground(aje.a0(nm.M(10.0f), 0, this.g0));
                        }
                    } else {
                        this.o0.setBackground(new we(this.o0, this.g0, nm.M(52.0f) + this.c0, this.h0, this.i0));
                        this.e0 = (short) 92;
                    }
                    z2 = this.a0;
                    sa9 sa9Var4 = this.o0;
                    if (z2) {
                        sa9Var4.setTranslationY(0.0f);
                    } else {
                        sa9Var4.setTranslationY(nm.M(f2));
                    }
                    this.o0.setPadding(0, 0, 0, 0);
                    this.b1.addView(this.o0, nqh.t(-1, this.e0, 51, 0, 0, 0, 0));
                }
            }
            f2 = 16.0f;
            this.o0.setScaleType(ImageView.ScaleType.CENTER);
            if (this.a0) {
            }
            z2 = this.a0;
            sa9 sa9Var42 = this.o0;
            if (z2) {
            }
            this.o0.setPadding(0, 0, 0, 0);
            this.b1.addView(this.o0, nqh.t(-1, this.e0, 51, 0, 0, 0, 0));
        }
        if (this.V != null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.s = frameLayout;
            f3 = 0.0f;
            this.b1.addView(frameLayout, nqh.t(-2, -2, this.a0 ? 1 : 0, 24, 0, 24, 0));
            vxa vxaVar = new vxa(null, getContext(), false);
            this.f = vxaVar;
            yv7.i(vxaVar);
            vxa vxaVar2 = this.f;
            vxaVar2.s = (byte) 3;
            vxaVar2.setText(this.V);
            vxa vxaVar3 = this.f;
            int f10 = f(aje.d5);
            this.f1 = f10;
            vxaVar3.setTextColor(f10);
            this.f.setTextSize(1, 20.0f);
            this.f.setTypeface(nm.o());
            this.f.setGravity((this.a0 ? 1 : ki6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout2 = this.s;
            vxa vxaVar4 = this.f;
            boolean z4 = this.a0;
            frameLayout2.addView(vxaVar4, nqh.d(-2, -2.0f, (z4 ? 1 : ki6.a0 ? 5 : 3) | 48, 0.0f, 19.0f, 0.0f, z4 ? 4.0f : this.W != null ? 2 : this.T != null ? 14 : 10));
        } else {
            f3 = 0.0f;
        }
        String str2 = this.W;
        ve veVar = this.m1;
        if (str2 != null) {
            f4 = 20.0f;
            TextView textView = new TextView(getContext());
            this.h = textView;
            textView.setText(this.W);
            cke.X(this.h, aje.D5, veVar);
            this.h.setTextSize(1, 14.0f);
            this.h.setGravity((ki6.a0 ? 5 : 3) | 48);
            f5 = 4.0f;
            this.b1.addView(this.h, nqh.t(-2, -2, (ki6.a0 ? 5 : 3) | 48, 24, 0, 24, this.T != null ? 14 : 10));
        } else {
            f4 = 20.0f;
            f5 = 4.0f;
        }
        if (b == 0) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) getContext().getResources().getDrawable(R.drawable.header_shadow).mutate();
            BitmapDrawable[] bitmapDrawableArr = this.H;
            bitmapDrawableArr[0] = bitmapDrawable;
            bitmapDrawableArr[1] = (BitmapDrawable) getContext().getResources().getDrawable(R.drawable.header_shadow_reverse).mutate();
            bitmapDrawableArr[0].setAlpha(0);
            bitmapDrawableArr[1].setAlpha(0);
            bitmapDrawableArr[0].setCallback(this);
            bitmapDrawableArr[1].setCallback(this);
            he heVar = new he(this, getContext(), b2);
            this.w = heVar;
            heVar.setVerticalScrollBarEnabled(false);
            nm.z3(this.w, f(aje.u5));
            this.b1.addView(this.w, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.x = linearLayout;
            linearLayout.setOrientation(1);
            this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        }
        ry3 ry3Var = new ry3(getContext());
        this.n = ry3Var;
        yv7.i(ry3Var);
        ry3 ry3Var2 = this.n;
        int f11 = f(this.a0 ? aje.s6 : aje.d5);
        this.g1 = f11;
        ry3Var2.setTextColor(f11);
        this.n.setTextSize(1, f2);
        this.n.setMovementMethod(new jm(b2));
        cke.G(this.n, aje.e5, veVar);
        if (!this.l0) {
            this.n.setClickable(false);
            this.n.setEnabled(false);
        }
        this.n.setGravity((this.a0 ? 1 : ki6.a0 ? 5 : 3) | 48);
        wie wieVar = this.S0;
        if (b == 2) {
            this.b1.addView(this.n, nqh.t(-2, -2, (ki6.a0 ? 5 : 3) | 48, 24, this.V == null ? 19 : 0, 24, 20));
            ib6 ib6Var = new ib6(getContext());
            this.y0 = ib6Var;
            ib6Var.a(false, this.k0 / 100.0f);
            this.y0.setProgressColor(f(aje.z5));
            this.y0.setBackColor(f(aje.A5));
            this.b1.addView(this.y0, nqh.t(-1, 4, 19, 24, 0, 24, 0));
            TextView textView2 = new TextView(getContext());
            this.z0 = textView2;
            textView2.setTypeface(nm.o());
            this.z0.setGravity((ki6.a0 ? 5 : 3) | 48);
            cke.X(this.z0, aje.k5, veVar);
            this.z0.setTextSize(1, 14.0f);
            this.b1.addView(this.z0, nqh.t(-2, -2, (ki6.a0 ? 5 : 3) | 48, 23, 4, 23, 24));
            this.z0.setText(String.format("%d%%", Integer.valueOf(this.k0)));
        } else if (b == 3) {
            setCanceledOnTouchOutside(false);
            setCancelable(false);
            this.r = new FrameLayout(getContext());
            int i4 = aje.G5;
            this.c1 = i4;
            this.V0 = f(i4);
            if (!this.U0) {
                this.r.setBackgroundDrawable(aje.Z(nm.M(18.0f), this.V0));
            }
            this.b1.addView(this.r, nqh.r(86, 86, 17));
            RadialProgressView radialProgressView = new RadialProgressView(getContext(), wieVar);
            radialProgressView.setSize(nm.M(32.0f));
            radialProgressView.setProgressColor(f(aje.H5));
            this.r.addView(radialProgressView, nqh.e(86, 86, 17));
        } else {
            ry3 ry3Var3 = this.d;
            if (ry3Var3 != null) {
                this.x.addView(ry3Var3, nqh.k(22.0f, 4.0f, 22.0f, 12.0f, -1, -2));
            }
            this.x.addView(this.n, nqh.t(-2, -2, (this.a0 ? 1 : ki6.a0 ? 5 : 3) | 48, 24, 0, 24, (this.b == null && this.T == null) ? (byte) 0 : this.K));
            TextView textView3 = this.c;
            if (textView3 != null) {
                this.x.addView(textView3, nqh.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
            }
        }
        boolean isEmpty = TextUtils.isEmpty(this.X);
        ry3 ry3Var4 = this.n;
        byte b4 = 8;
        if (isEmpty) {
            ry3Var4.setVisibility(8);
        } else {
            ry3Var4.setText(this.X);
            this.n.setVisibility(0);
        }
        if (this.T != null) {
            int i5 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.T;
                if (i5 >= charSequenceArr.length) {
                    break;
                }
                if (charSequenceArr[i5] != null) {
                    ke keVar = new ke(getContext(), wieVar);
                    CharSequence charSequence = this.T[i5];
                    int[] iArr = this.U;
                    keVar.a(iArr != null ? iArr[i5] : 0, charSequence);
                    keVar.setTag(Integer.valueOf(i5));
                    this.O0.add(keVar);
                    this.x.addView(keVar, nqh.o(-1, 50));
                    keVar.setOnClickListener(new j1(this, b4));
                }
                i5++;
            }
        }
        View view2 = this.b;
        if (view2 != null) {
            if (view2.getParent() != null) {
                ((ViewGroup) this.b.getParent()).removeView(this.b);
            }
            this.x.addView(this.b, nqh.o(-1, this.e));
        }
        if (objArr != false) {
            if (!this.J0) {
                TextPaint textPaint = new TextPaint();
                g59.o(textPaint, nm.M(16.0f));
                CharSequence charSequence2 = this.p0;
                int measureText = charSequence2 != null ? (int) (textPaint.measureText(charSequence2, 0, charSequence2.length()) + nm.M(24.0f) + f3) : 0;
                if (this.r0 != null) {
                    if (measureText > 0) {
                        measureText += nm.M(f);
                    }
                    String str3 = this.r0;
                    measureText = (int) (textPaint.measureText((CharSequence) str3, 0, str3.length()) + nm.M(24.0f) + measureText);
                }
                if (this.t0 != null) {
                    if (measureText > 0) {
                        measureText += nm.M(f);
                    }
                    String str4 = this.t0;
                    measureText = (int) (textPaint.measureText((CharSequence) str4, 0, str4.length()) + nm.M(24.0f) + measureText);
                }
                if (this.v0 != null) {
                    if (measureText > 0) {
                        measureText += nm.M(f);
                    }
                    String str5 = this.v0;
                    measureText = (int) (textPaint.measureText((CharSequence) str5, 0, str5.length()) + nm.M(24.0f) + measureText);
                }
                if (measureText > nm.q.x - nm.M(64.0f)) {
                    if (!this.K0 || this.p0 == null || this.r0 == null || this.t0 == null || this.v0 == null) {
                        this.J0 = true;
                    } else {
                        this.L0 = true;
                    }
                }
            }
            if (this.J0) {
                LinearLayout linearLayout2 = new LinearLayout(getContext());
                linearLayout2.setOrientation(1);
                this.x0 = linearLayout2;
            } else {
                this.x0 = new ie(b2, getContext(), this);
            }
            TextView textView4 = this.c;
            ViewGroup viewGroup = this.x0;
            if (textView4 != null) {
                viewGroup.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(f5));
                this.x0.setTranslationY(-nm.M(6.0f));
                f6 = 64.0f;
            } else {
                f6 = 64.0f;
                viewGroup.setPadding(nm.M(f), nm.M(f), nm.M(f), nm.M(f));
            }
            this.b1.addView(this.x0, nqh.o(-1, this.L0 ? 96 : 52));
            if (this.a0) {
                this.x0.setTranslationY(-nm.M(f));
            }
            if (this.p0 != null) {
                f7 = 6.0f;
                je jeVar = new je(getContext(), b2);
                jeVar.setMinWidth(nm.M(f6));
                jeVar.setTag(-1);
                jeVar.setTextSize(1, 16.0f);
                cke.X(jeVar, this.M, veVar);
                jeVar.setGravity(17);
                jeVar.setTypeface(nm.o());
                jeVar.setText(this.p0);
                f8 = 12.0f;
                jeVar.setBackground(aje.H0(nm.M(f4), f(this.M)));
                jeVar.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
                boolean z5 = this.J0;
                ViewGroup viewGroup2 = this.x0;
                if (z5) {
                    viewGroup2.addView(jeVar, nqh.r(-1, 40, 7));
                } else {
                    viewGroup2.addView(jeVar, nqh.e(-2, 40, 53));
                }
                jeVar.setOnClickListener(new s(this, jeVar, b4));
            } else {
                f7 = 6.0f;
                f8 = 12.0f;
            }
            if (this.r0 != null) {
                je jeVar2 = new je(getContext(), 1 == true ? 1 : 0);
                jeVar2.setMinWidth(nm.M(f6));
                jeVar2.setTag(-2);
                jeVar2.setTextSize(1, 16.0f);
                cke.X(jeVar2, this.M, veVar);
                jeVar2.setGravity(17);
                jeVar2.setTypeface(nm.o());
                jeVar2.setEllipsize(TextUtils.TruncateAt.END);
                jeVar2.setSingleLine(true);
                jeVar2.setText(this.r0.toString());
                jeVar2.setBackground(aje.H0(nm.M(f4), f(this.M)));
                jeVar2.setPadding(nm.M(f8), 0, nm.M(f8), 0);
                boolean z6 = this.J0;
                ViewGroup viewGroup3 = this.x0;
                if (z6) {
                    viewGroup3.addView(jeVar2, 0, nqh.r(-1, 40, 7));
                } else {
                    viewGroup3.addView(jeVar2, nqh.e(-2, 40, 53));
                }
                jeVar2.setOnClickListener(new s(this, jeVar2, (byte) 9));
            }
            if (this.v0 != null) {
                je jeVar3 = new je(getContext(), (byte) 2);
                jeVar3.setMinWidth(nm.M(f6));
                jeVar3.setTag(-3);
                jeVar3.setTextSize(1, 16.0f);
                cke.X(jeVar3, this.M, veVar);
                jeVar3.setGravity(17);
                jeVar3.setTypeface(nm.o());
                jeVar3.setEllipsize(TextUtils.TruncateAt.END);
                jeVar3.setSingleLine(true);
                jeVar3.setText(this.v0.toString());
                jeVar3.setBackground(aje.H0(nm.M(f4), f(this.M)));
                jeVar3.setPadding(nm.M(f8), 0, nm.M(f8), 0);
                boolean z7 = this.J0;
                ViewGroup viewGroup4 = this.x0;
                if (z7) {
                    viewGroup4.addView(jeVar3, 1, nqh.r(-1, 40, 7));
                } else {
                    viewGroup4.addView(jeVar3, nqh.e(-2, 40, 51));
                }
                jeVar3.setOnClickListener(new s(this, jeVar3, (byte) 10));
            }
            if (this.t0 != null) {
                je jeVar4 = new je(getContext(), (byte) 3);
                jeVar4.setMinWidth(nm.M(f6));
                jeVar4.setTag(-4);
                jeVar4.setTextSize(1, 16.0f);
                cke.X(jeVar4, this.M, veVar);
                jeVar4.setGravity(17);
                jeVar4.setTypeface(nm.o());
                jeVar4.setEllipsize(TextUtils.TruncateAt.END);
                jeVar4.setSingleLine(true);
                jeVar4.setText(this.t0.toString());
                jeVar4.setBackground(aje.H0(nm.M(f4), f(this.M)));
                jeVar4.setPadding(nm.M(f8), 0, nm.M(f8), 0);
                boolean z8 = this.J0;
                ViewGroup viewGroup5 = this.x0;
                if (z8) {
                    viewGroup5.addView(jeVar4, 0, nqh.r(-1, 40, 7));
                } else {
                    viewGroup5.addView(jeVar4, nqh.e(-2, 40, 53));
                }
                jeVar4.setOnClickListener(new s(this, jeVar4, (byte) 11));
            }
            if (this.J0) {
                for (int i6 = 1; i6 < this.x0.getChildCount(); i6++) {
                    ((ViewGroup.MarginLayoutParams) this.x0.getChildAt(i6).getLayoutParams()).topMargin = nm.M(f7);
                }
            }
        }
        Window window = getWindow();
        this.j1.l(window, z);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(window.getAttributes());
        this.P = nm.q.x;
        this.j1.p(layoutParams, z);
        View view3 = this.b;
        if (view3 != null && this.B0 && a(view3)) {
            layoutParams.flags &= -131073;
            layoutParams.softInputMode = 16;
        } else {
            layoutParams.flags |= 131072;
        }
        if (this.U0) {
            y65 y65Var = this.F0;
            if (y65Var != null) {
                Bitmap bitmap = y65Var.f;
                in0Var = null;
                y65Var.b(null);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.F0 = null;
            } else {
                in0Var = null;
            }
            this.H0 = in0Var;
            nm.n2(new ee(this, b2), f);
        }
        window.setAttributes(layoutParams);
        return f9;
    }

    public final d21 h(int i, boolean z, boolean z2) {
        View d = d(i);
        if (z2) {
            this.n0 = false;
        }
        de deVar = new de(d, (byte) 0);
        eg7 eg7Var = new eg7((Object) this, (Object) d, z, (byte) 4);
        d21 d21Var = new d21();
        d21Var.a = deVar;
        d21Var.c = eg7Var;
        return d21Var;
    }

    public final void i() {
        TextView textView = (TextView) d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, this.m1);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        this.w.invalidate();
        this.x.invalidate();
    }

    @Override // android.app.Dialog
    public boolean isShowing() {
        if (!super.isShowing()) {
            return false;
        }
        ye yeVar = this.j1;
        return yeVar == null || !yeVar.b;
    }

    public final void j(int i, boolean z) {
        boolean[] zArr = this.I;
        if (z) {
            if (zArr[i]) {
                return;
            }
        } else if (!zArr[i]) {
            return;
        }
        zArr[i] = z;
        AnimatorSet[] animatorSetArr = this.J;
        AnimatorSet animatorSet = animatorSetArr[i];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[i] = animatorSet2;
        BitmapDrawable bitmapDrawable = this.H[i];
        byte b = 1;
        if (bitmapDrawable != null) {
            animatorSet2.playTogether(ObjectAnimator.ofInt(bitmapDrawable, "alpha", z ? yv7.d4 : 0));
        }
        animatorSetArr[i].setDuration(150L);
        animatorSetArr[i].addListener(new y7(this, i, b));
        try {
            animatorSetArr[i].start();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void k(int i) {
        this.c1 = -1;
        this.V0 = i;
        Drawable drawable = this.C0;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.V0, PorterDuff.Mode.MULTIPLY));
        }
        in0 in0Var = this.H0;
        if (in0Var != null) {
            in0Var.updateColors();
        }
    }

    public final void l(boolean z) {
        if (this.I0) {
            return;
        }
        this.I0 = true;
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (this.I0) {
            attributes.softInputMode = 16;
            attributes.flags &= -131073;
        } else {
            attributes.softInputMode = 48;
            attributes.flags |= 131072;
        }
        window.setAttributes(attributes);
    }

    public final void m(int i, int i2, int i3) {
        if (i >= 0) {
            ArrayList arrayList = this.O0;
            if (i < arrayList.size()) {
                ke keVar = (ke) arrayList.get(i);
                keVar.a.setTextColor(i2);
                keVar.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public final void n(String str) {
        this.X = str;
        if (this.n != null) {
            boolean isEmpty = TextUtils.isEmpty(str);
            ry3 ry3Var = this.n;
            if (isEmpty) {
                ry3Var.setVisibility(8);
            } else {
                ry3Var.setText(this.X);
                this.n.setVisibility(0);
            }
        }
    }

    public final void o(int i) {
        this.k0 = i;
        ib6 ib6Var = this.y0;
        if (ib6Var != null) {
            ib6Var.a(true, i / 100.0f);
            this.z0.setText(String.format("%d%%", Integer.valueOf(this.k0)));
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        super.onBackPressed();
        e86 e86Var = this.A0;
        if (e86Var != null) {
            e86Var.u(this, -2);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g(true);
        yv7.e().b(this, yv7.r4);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        ye yeVar = this.j1;
        if (yeVar != null) {
            yeVar.k(z);
        }
    }

    public final void p(int i) {
        this.h1 = true;
        vxa vxaVar = this.f;
        if (vxaVar != null) {
            vxaVar.setTextColor(i);
        }
        ry3 ry3Var = this.n;
        if (ry3Var != null) {
            ry3Var.setTextColor(i);
        }
    }

    public final void q() {
        if (this.m0 && this.O == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.S0, getContext());
            String M0 = ki6.M0(2131744285, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131744286, null);
            alertDialog$Builder.j(ki6.M0(2131742658, null), null);
            alertDialog$Builder.g(ki6.M0(2131744294, null), new fe(this));
            alertDialog$Builder.i(new n1(this, (byte) 1));
            try {
                this.O = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    public void r(long j) {
        ce ceVar = this.N0;
        nm.r(ceVar);
        nm.i3(ceVar, j);
    }

    public final void s() {
        sa9 sa9Var;
        int u0;
        if (this.h0 < 0 || this.d0 == null || (sa9Var = this.o0) == null || sa9Var.getAnimatedDrawable() == null || (u0 = aje.u0(this.h0, this.i0)) == this.d1) {
            return;
        }
        pa9 animatedDrawable = this.o0.getAnimatedDrawable();
        for (Map.Entry entry : this.d0.entrySet()) {
            if (entry.getValue() != null && ((Integer) entry.getValue()).intValue() == this.d1) {
                entry.setValue(Integer.valueOf(u0));
                animatedDrawable.M(u0, (String) entry.getKey());
            }
        }
        this.d1 = u0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        he heVar = this.w;
        if (heVar != null) {
            heVar.postDelayed(runnable, j);
        }
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z) {
        super.setCancelable(z);
        this.k1 = z;
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        this.l1 = z;
        if (z) {
            this.k1 = true;
        }
    }

    @Override // android.app.Dialog
    public final void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.N = onCancelListener;
        super.setOnCancelListener(onCancelListener);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.V = charSequence;
        vxa vxaVar = this.f;
        if (vxaVar != null) {
            vxaVar.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (nm.O1(getContext())) {
            this.i1 = false;
            super.show();
            ye yeVar = this.j1;
            if (yeVar != null) {
                ze zeVar = yeVar.j;
                if (yeVar.i && zeVar.b1 != null) {
                    boolean z = yeVar.b;
                    yeVar.b = false;
                    yeVar.e++;
                    nm.r(yeVar.f);
                    yeVar.b();
                    if (!z) {
                        if (yeVar.m()) {
                            zeVar.b1.setScaleX(0.9f);
                            zeVar.b1.setScaleY(0.9f);
                        }
                        View j = yeVar.j();
                        if (j != null) {
                            j.setScaleX(0.8f);
                            j.setScaleY(0.8f);
                        }
                        yeVar.i().setAlpha(0.0f);
                    }
                    Window window = zeVar.getWindow();
                    View peekDecorView = window != null ? window.peekDecorView() : null;
                    if (z || peekDecorView == null || !peekDecorView.isAttachedToWindow() || peekDecorView.isLaidOut()) {
                        AnimatorSet d = yeVar.d(1.0f, 1.0f, null);
                        yeVar.a = d;
                        d.start();
                        yeVar.q();
                    } else {
                        yeVar.g = peekDecorView;
                        yeVar.h = new ec(yeVar, (byte) 2);
                        peekDecorView.getViewTreeObserver().addOnPreDrawListener(yeVar.h);
                    }
                }
            }
            FrameLayout frameLayout = this.r;
            if (frameLayout != null && this.j0 == 3) {
                frameLayout.setScaleX(0.0f);
                this.r.setScaleY(0.0f);
                this.r.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.3f)).setDuration(190L).start();
            }
            this.X0 = System.currentTimeMillis();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        he heVar = this.w;
        if (heVar != null) {
            heVar.removeCallbacks(runnable);
        }
    }

    public ze(Context context) {
        this(3, null, context);
    }
}
