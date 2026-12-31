// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.os.SystemClock;
import android.os.Vibrator;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class we5 implements ss7 {
    public static we5 i0 = null;
    public static boolean j0 = true;
    public boolean H;
    public boolean I;
    public boolean K;
    public int N;
    public int O;
    public int R;
    public int S;
    public float T;
    public float U;
    public float V;
    public float W;
    public final te5 X;
    public final te5 Y;
    public final af5 Z;
    public final ue5 a;
    public final d79 a0;
    public final ke b;
    public boolean b0;
    public final i91 c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final h91 e;
    public AnimatorSet e0;
    public final ye5 f;
    public final int h;
    public ValueAnimator h0;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final de0 w;
    public final a79 x;
    public boolean y;
    public float J = 0.0f;
    public final int[] L = new int[2];
    public final float[] M = new float[2];
    public float P = -1.0f;
    public float Q = -1.0f;
    public boolean f0 = false;
    public float g0 = 0.0f;

    public we5(final Context context, int i) {
        final byte b = 2;
        final byte b2 = 0;
        this.X = new te5(this, b2);
        final byte b3 = 1;
        this.Y = new te5(this, b3);
        this.h = i;
        ue5 ue5Var = new ue5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = ue5Var;
        ue5Var.setAlpha(0.7f);
        af5 af5Var = new af5(context, i);
        this.Z = af5Var;
        ue5Var.addView(af5Var, g2i.e(-1, -1, 17));
        de0 de0Var = new de0(context, true);
        this.w = de0Var;
        de0Var.setStyle(5);
        de0Var.setCentered(true);
        de0Var.setVisibility(8);
        de0Var.setDelegate(new u65(this, (byte) 13));
        h(false);
        ue5Var.addView(de0Var, g2i.e(ws7.s1, 36, 49));
        ke keVar = new ke((byte) 26, context, (Object) this);
        this.b = keVar;
        i91 i91Var = new i91(this, context);
        this.c = i91Var;
        keVar.addView(i91Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        d79 d79Var = new d79(context);
        this.a0 = d79Var;
        d79Var.setScaleType(ImageView.ScaleType.CENTER);
        a79 a79Var = new a79(R.raw.group_pip_delete_icon, pm.M(40.0f), pm.M(40.0f), true, null);
        this.x = a79Var;
        a79Var.h = true;
        d79Var.setAnimation(a79Var);
        d79Var.setColorFilter(-1);
        frameLayout.addView(d79Var, g2i.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        h91 h91Var = new h91(this, context, b);
        this.e = h91Var;
        h91Var.setOnClickListener(new c15(this, (byte) 4));
        h91Var.setClipChildren(false);
        final ye5 ye5Var = new ye5(context);
        ye5Var.f = new RectF();
        Paint paint = new Paint(1);
        ye5Var.h = paint;
        ye5Var.x = true;
        ye5Var.setOrientation(1);
        ye5Var.y = i;
        paint.setAlpha(234);
        c6 c6Var = new c6(context, (byte) 20);
        c6Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        wf0 wf0Var = new wf0(context);
        ye5Var.e = wf0Var;
        wf0Var.setRoundRadius(pm.M(22.0f));
        c6Var.addView(wf0Var, g2i.c(44.0f, 44));
        int M = pm.M(6.0f);
        int p = en2.p(-1, 76);
        c6Var.setBackground(ave.h0(M, M, M, M, 0, p, p));
        c6Var.setOnClickListener(new c15(ye5Var, (byte) 5));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        ye5Var.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(pm.o());
        TextView l = dd8.l(linearLayout, textView, g2i.o(-1, -2), context);
        ye5Var.b = l;
        l.setTextSize(12.0f);
        l.setTextColor(en2.p(-1, ws7.i2));
        linearLayout.addView(l, g2i.o(-1, -2));
        c6Var.addView(linearLayout, g2i.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        ye5Var.addView(c6Var, g2i.t(-1, -2, 0, 10, 10, 10, 10));
        kvf kvfVar = new kvf(context, 44.0f);
        ye5Var.c = kvfVar;
        kvfVar.setTextSize(12);
        kvfVar.setOnClickListener(new View.OnClickListener() { // from class: xe5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                Context context2 = context;
                ye5 ye5Var2 = ye5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(ye5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = ye5Var2.d.h;
                                pm.E3(textViewArr[0]);
                                pm.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        rd5.h1(ye5Var2.getContext(), new ch1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        kvfVar.setCheckable(true);
        kvfVar.a(en2.p(-1, 38), en2.p(-1, 76));
        kvf kvfVar2 = new kvf(context, 44.0f);
        ye5Var.d = kvfVar2;
        kvfVar2.setTextSize(12);
        kvfVar2.setOnClickListener(new View.OnClickListener() { // from class: xe5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                Context context2 = context;
                ye5 ye5Var2 = ye5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(ye5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = ye5Var2.d.h;
                                pm.E3(textViewArr[0]);
                                pm.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        rd5.h1(ye5Var2.getContext(), new ch1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        kvf kvfVar3 = new kvf(context, 44.0f);
        kvfVar3.setTextSize(12);
        kvfVar3.c(R.drawable.calls_decline, -1, -3257782, 0.3f, false, rf6.M0(2131742772, null), false, false);
        kvfVar3.setOnClickListener(new View.OnClickListener() { // from class: xe5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                Context context2 = context;
                ye5 ye5Var2 = ye5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(ye5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = ye5Var2.d.h;
                                pm.E3(textViewArr[0]);
                                pm.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        rd5.h1(ye5Var2.getContext(), new ch1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        lsf lsfVar = new lsf(context);
        lsfVar.setChildSize(68);
        lsfVar.setUseStartPadding(false);
        lsfVar.addView(kvfVar, g2i.c(63.0f, 68));
        lsfVar.addView(kvfVar2, g2i.c(63.0f, 68));
        lsfVar.addView(kvfVar3, g2i.c(63.0f, 68));
        ye5Var.setWillNotDraw(false);
        ye5Var.addView(lsfVar, g2i.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = ye5Var;
        h91Var.addView(ye5Var, g2i.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = pm.M(105.0f);
        layoutParams.width = pm.M(105.0f);
        layoutParams.gravity = 51;
        layoutParams.format = -3;
        if (!Settings.canDrawOverlays(context)) {
            layoutParams.type = 99;
        } else if (Build.VERSION.SDK_INT >= 26) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = 2003;
        }
        layoutParams.flags = 520;
        return layoutParams;
    }

    public static void c() {
        we5 we5Var = i0;
        if (we5Var != null) {
            we5Var.f(false);
            we5 we5Var2 = i0;
            WindowManager windowManager = we5Var2.n;
            ue5 ue5Var = we5Var2.a;
            ue5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new re5(ue5Var, we5Var2.b, we5Var2.d, windowManager, we5Var2.e)).start();
            i0.e();
            i0 = null;
            xw0.d();
            ws7.e().k(ws7.G2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (iv9.c() || i0 != null) {
            return true;
        }
        if (!a.J || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp() || j0) {
            return false;
        }
        return a.y || !rd5.s5;
    }

    public static void k(Context context) {
        we5 we5Var;
        xw0 xw0Var;
        xw0.h();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) ? false : true;
        Context context2 = a.b;
        Typeface typeface = pm.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = pm.X(context);
        boolean z2 = !iv9.c() && (!canDrawOverlays ? !z || j0 || X == null || a.y || rd5.s5 || pm.J1(X) || !((xw0Var = xw0.e) == null || ((cf5) xw0Var.c) == null) : !z || j0 || (!a.y && rd5.s5));
        if (z2 && (we5Var = i0) != null && we5Var.r != canDrawOverlays) {
            c();
        }
        if (!z2) {
            we5 we5Var2 = i0;
            if (we5Var2 != null && !we5Var2.r) {
                we5Var2.a.setVisibility(8);
            }
            c();
            return;
        }
        int account = sharedInstance.getAccount();
        if (i0 == null) {
            boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
            Activity X2 = pm.X(context);
            if (canDrawOverlays2 || X2 != null) {
                we5 we5Var3 = new we5(context, account);
                i0 = we5Var3;
                we5Var3.r = canDrawOverlays2;
                WindowManager windowManager = canDrawOverlays2 ? (WindowManager) a.b.getSystemService("window") : X2.getWindowManager();
                i0.n = windowManager;
                WindowManager.LayoutParams b = b(context);
                b.width = -1;
                b.height = -1;
                b.dimAmount = 0.25f;
                b.flags = 522;
                windowManager.addView(i0.e, b);
                i0.e.setVisibility(8);
                WindowManager.LayoutParams b2 = b(context);
                b2.gravity = 81;
                b2.width = pm.M(100.0f);
                b2.height = pm.M(150.0f);
                windowManager.addView(i0.b, b2);
                WindowManager.LayoutParams b3 = b(context);
                we5 we5Var4 = i0;
                we5Var4.s = b3;
                windowManager.addView(we5Var4.a, b3);
                WindowManager.LayoutParams b4 = b(context);
                b4.gravity = 81;
                b4.width = pm.M(100.0f);
                b4.height = pm.M(150.0f);
                windowManager.addView(i0.d, b4);
                i0.b.setVisibility(8);
                i0.a.setScaleX(0.5f);
                i0.a.setScaleY(0.5f);
                i0.a.setAlpha(0.0f);
                i0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                ws7.f(i0.h).a(i0, ws7.x2);
                ws7.e().a(i0, ws7.X4);
                ws7.e().a(i0, ws7.E2);
                xw0.d();
            }
        }
        we5 we5Var5 = i0;
        if (we5Var5 != null) {
            de0 de0Var = we5Var5.w;
            if (de0Var.getTag() == null) {
                de0Var.animate().setListener(null).cancel();
                if (de0Var.getVisibility() != 0) {
                    de0Var.setVisibility(0);
                    de0Var.setAlpha(0.0f);
                    de0Var.setScaleX(0.5f);
                    de0Var.setScaleY(0.5f);
                }
                de0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                de0Var.setTag(1);
            }
        }
    }

    public final void a() {
        boolean z = this.c0 || this.y;
        if (this.d0 != z) {
            this.d0 = z;
            ue5 ue5Var = this.a;
            if (z) {
                ue5Var.animate().alpha(1.0f).start();
            } else {
                ue5Var.animate().alpha(0.7f).start();
            }
            this.Z.setPressedState(z);
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.x2 || i == ws7.X4) {
            h(true);
        } else if (i == ws7.E2) {
            k(a.b);
        }
    }

    public final void e() {
        ws7.f(this.h).n(this, ws7.x2);
        ws7.e().n(this, ws7.X4);
        ws7.e().n(this, ws7.G2);
        ws7.e().n(this, ws7.E2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            h91 h91Var = this.e;
            h91Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            ye5 ye5Var = this.f;
            if (z2) {
                if (h91Var.getVisibility() != 0) {
                    h91Var.setVisibility(0);
                    h91Var.setAlpha(0.0f);
                    ye5Var.setScaleX(0.7f);
                    ye5Var.setScaleY(0.7f);
                }
                h91Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 4));
                h91Var.animate().alpha(1.0f).setDuration(150L).start();
                ye5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                ye5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                h91Var.animate().alpha(0.0f).setDuration(150L).setListener(new se5(this, (byte) 1)).start();
            }
        }
        a();
    }

    public final void g(boolean z) {
        if (this.H != z) {
            this.H = z;
            AnimatorSet animatorSet = this.e0;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                this.e0.cancel();
            }
            byte b = 0;
            i91 i91Var = this.c;
            if (!z) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.e0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(i91Var, (Property<i91, Float>) View.ALPHA, i91Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(i91Var, (Property<i91, Float>) View.SCALE_X, i91Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(i91Var, (Property<i91, Float>) View.SCALE_Y, i91Var.getScaleY(), 0.5f));
                this.e0.addListener(new se5(this, b));
                this.e0.setDuration(150L);
                this.e0.start();
                return;
            }
            ke keVar = this.b;
            if (keVar.getVisibility() != 0) {
                keVar.setVisibility(0);
                i91Var.setAlpha(0.0f);
                i91Var.setScaleX(0.5f);
                i91Var.setScaleY(0.5f);
                this.x.I(0);
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.e0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(i91Var, (Property<i91, Float>) View.ALPHA, i91Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(i91Var, (Property<i91, Float>) View.SCALE_X, i91Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(i91Var, (Property<i91, Float>) View.SCALE_Y, i91Var.getScaleY(), 1.0f));
            this.e0.setDuration(150L).start();
        }
    }

    public final void h(boolean z) {
        de0 de0Var = this.w;
        ce0 ce0Var = de0Var.a;
        if (ce0Var.f != null) {
            ce0Var.g = true;
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ed2 ed2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        int i = 0;
        int i2 = this.h;
        if (ed2Var == null) {
            while (i < 3) {
                de0Var.b(i, i2, null);
                i++;
            }
            de0Var.a(z);
            return;
        }
        ArrayList arrayList = ed2Var.e;
        long selfId = sharedInstance.getSelfId();
        int size = arrayList.size();
        int i3 = 0;
        while (i < 2) {
            if (i3 < size) {
                xyb xybVar = (xyb) arrayList.get(i3);
                if (z77.G1(xybVar.peer) != selfId && SystemClock.uptimeMillis() - xybVar.lastSpeakTime <= 500) {
                    de0Var.b(i, i2, xybVar);
                }
                i3++;
            } else {
                de0Var.b(i, i2, null);
            }
            i++;
            i3++;
        }
        de0Var.b(2, i2, null);
        de0Var.a(z);
    }

    public final void i() {
        float max = Math.max(this.s.x, -pm.M(36.0f));
        int i = pm.q.x;
        ue5 ue5Var = this.a;
        float min = Math.min(max, pm.M(36.0f) + (i - ue5Var.getMeasuredWidth()));
        de0 de0Var = this.w;
        if (min < 0.0f) {
            de0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - ue5Var.getMeasuredWidth()) {
            de0Var.setTranslationX((-Math.abs(min - (i - ue5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            de0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.S - this.V;
        ke keVar = this.b;
        float measuredWidth = (keVar.getMeasuredWidth() / 2.0f) + f;
        ue5 ue5Var = this.a;
        float measuredHeight = (((keVar.getMeasuredHeight() / 2.0f) + (this.R - this.W)) - (ue5Var.getMeasuredHeight() / 2.0f)) - pm.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.T;
        float f3 = this.g0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) (((measuredWidth - (ue5Var.getMeasuredWidth() / 2.0f)) * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.U));
        i();
        if (ue5Var.getParent() != null) {
            this.n.updateViewLayout(ue5Var, this.s);
        }
    }
}
