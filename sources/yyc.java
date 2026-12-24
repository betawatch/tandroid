// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class yyc implements VoIPService.StateListener, tw7 {
    public static boolean T = false;
    public static yyc U;
    public static yyc V;
    public static int W;
    public final int F;
    public final int G;
    public boolean H;
    public boolean I;
    public float J;
    public float K;
    public boolean L;
    public long M;
    public int N;
    public AnimatorSet P;
    public final n2c a;
    public final xyc b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final c0d r;
    public final c0d s;
    public float w;
    public ValueAnimator x;
    public final wlb y = new wlb(this, 22);
    public final float[] E = new float[2];
    public final pw O = new pw(13);
    public final vyc Q = new vyc(this, 0);
    public final vyc R = new vyc(this, 1);
    public final wyc S = new wyc();

    public yyc(Context context, int i, int i2, boolean z) {
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.G = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.F = i4;
        n2c n2cVar = new n2c(this, context, context.getDrawable(R.drawable.calls_pip_outershadow));
        this.a = n2cVar;
        n2cVar.setWillNotDraw(false);
        n2cVar.setPadding(i4, i3, i4, i3);
        xyc xycVar = new xyc(this, context);
        this.b = xycVar;
        c0d c0dVar = new c0d(context, false, true);
        this.s = c0dVar;
        c0dVar.b0 = (byte) 3;
        c0d c0dVar2 = new c0d(context, false, true);
        this.r = c0dVar2;
        c0dVar2.d.setMirror(true);
        xycVar.addView(c0dVar);
        xycVar.addView(c0dVar2);
        xycVar.setBackgroundColor(-7829368);
        n2cVar.addView(xycVar);
        n2cVar.setClipChildren(false);
        n2cVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fp2.p(-16777216, 76), 0}));
            xycVar.addView(view, -1, bm.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(R.drawable.pip_close);
            imageView.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            imageView.setContentDescription(wi6.M0(2131751997, null));
            xycVar.addView(imageView, o6f.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(R.drawable.pip_enlarge);
            imageView2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            imageView2.setContentDescription(wi6.M0(2131747410, null));
            xycVar.addView(imageView2, o6f.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            byte b = 18;
            imageView.setOnClickListener(new f20(b));
            imageView2.setOnClickListener(new sub(this, context, b));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        yyc yycVar = U;
        if (yycVar == null || V != null || T || yycVar.a.getParent() == null || Settings.canDrawOverlays(launchActivity) == yycVar.e) {
            return;
        }
        int i = yycVar.N;
        int i2 = yycVar.f;
        int i3 = yycVar.h;
        b();
        f(launchActivity, i, i2, i3, 0);
    }

    public static void b() {
        if (T) {
            return;
        }
        yyc yycVar = V;
        if (yycVar != null) {
            yycVar.c();
        }
        yyc yycVar2 = U;
        if (yycVar2 != null) {
            yycVar2.c();
        }
        V = null;
        U = null;
        zyc.b();
    }

    public static yyc d() {
        yyc yycVar = V;
        return yycVar != null ? yycVar : U;
    }

    public static void f(Activity activity, int i, int i2, int i3, int i4) {
        if (U != null || VideoCapturerDevice.eglBase == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        float f = i3;
        float f2 = f * 0.4f;
        float f3 = i2;
        float f4 = 0.4f * f3;
        layoutParams.height = (int) ((f * 0.25f) + ((((int) ((f2 * 1.05f) - f2)) / 2) << 1));
        layoutParams.width = (int) ((f3 * 0.25f) + ((((int) ((1.05f * f4) - f4)) / 2) << 1));
        layoutParams.gravity = 51;
        layoutParams.format = -3;
        if (!Settings.canDrawOverlays(activity)) {
            layoutParams.type = 2;
        } else if (Build.VERSION.SDK_INT >= 26) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = 2003;
        }
        layoutParams.flags = 16778120;
        yyc yycVar = new yyc(activity, i2, i3, false);
        U = yycVar;
        yycVar.e = Settings.canDrawOverlays(activity);
        WindowManager windowManager = U.e ? (WindowManager) a.b.getSystemService("window") : (WindowManager) activity.getSystemService("window");
        yyc yycVar2 = U;
        yycVar2.N = i;
        yycVar2.c = windowManager;
        yycVar2.d = layoutParams;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
        float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
        float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
        yyc yycVar3 = U;
        yycVar3.getClass();
        Point point = bm.q;
        float f7 = point.x;
        float f8 = point.y;
        float M = bm.M(16.0f);
        float M2 = bm.M(16.0f);
        float M3 = bm.M(60.0f);
        float M4 = bm.M(16.0f);
        float f9 = yycVar3.f * 0.25f;
        float f10 = yycVar3.h * 0.25f;
        xyc xycVar = yycVar3.b;
        if (xycVar.getMeasuredWidth() != 0) {
            f9 = xycVar.getMeasuredWidth();
        }
        if (xycVar.getMeasuredWidth() != 0) {
            f10 = xycVar.getMeasuredHeight();
        }
        WindowManager.LayoutParams layoutParams2 = yycVar3.d;
        layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (yycVar3.F - M));
        layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (yycVar3.G - M3));
        bm.R3(yycVar3.c, yycVar3.a, layoutParams2);
        xw7.e().a(U, xw7.E2);
        windowManager.addView(U.a, layoutParams);
        U.r.d.b(VideoCapturerDevice.eglBase.getEglBaseContext(), null);
        U.s.d.b(VideoCapturerDevice.eglBase.getEglBaseContext(), U.S);
        if (i4 == 0) {
            U.a.setScaleX(0.5f);
            U.a.setScaleY(0.5f);
            U.a.setAlpha(0.0f);
            U.a.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).start();
            if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                yyc yycVar4 = U;
                sharedInstance.setSinks(yycVar4.r.d, yycVar4.s.d);
            }
        } else if (i4 == 1) {
            U.a.setAlpha(0.0f);
            if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                yyc yycVar5 = U;
                sharedInstance2.setBackgroundSinks(yycVar5.r.d, yycVar5.s.d);
            }
        }
        zyc.b();
    }

    public final void c() {
        this.r.d.e();
        this.s.d.e();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        this.a.setVisibility(8);
        if (this.a.getParent() != null) {
            xyc xycVar = this.b;
            float[] fArr = this.E;
            int i = xyc.h;
            xycVar.getClass();
            Point point = bm.q;
            float f = point.x;
            float f2 = point.y;
            yyc yycVar = xycVar.f;
            int i2 = yycVar.d.x;
            xyc xycVar2 = yycVar.b;
            float left = xycVar2.getLeft() + i2;
            float f3 = xycVar.b;
            fArr[0] = (left - f3) / (((f - f3) - xycVar.c) - xycVar2.getMeasuredWidth());
            float top = xycVar2.getTop() + yycVar.d.y;
            float f4 = xycVar.d;
            fArr[1] = (top - f4) / (((f2 - f4) - xycVar.e) - xycVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.E[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.E[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                zf4.g(th, true);
            }
        }
        xw7.e().n(this, xw7.E2);
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.E2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (this.e || kaf.a(a.b) || (sharedInstance = VoIPService.getSharedInstance()) == null || !this.H) {
            return;
        }
        sharedInstance.setVideoState(false, 1);
    }

    public final void g() {
        boolean z = this.b.getMeasuredWidth() != 0;
        boolean z2 = this.I;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            this.I = sharedInstance.getRemoteVideoState() == 2;
            this.H = sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(false) == 1;
            c0d c0dVar = this.r;
            c0dVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            c0dVar.setIsScreencast(sharedInstance.isScreencast());
            c0dVar.d(false, 1.0f);
        }
        boolean z3 = this.I;
        if (!z) {
            this.w = z3 ? 1.0f : 0.0f;
            return;
        }
        if (z2 != z3) {
            ValueAnimator valueAnimator = this.x;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w, this.I ? 1.0f : 0.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(this.y);
            this.x.setDuration(300L).setInterpolator(a73.f);
            this.x.start();
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
        zyc.b();
        g();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onScreenOnChange(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (z) {
                if (sharedInstance.getVideoState(false) == 1) {
                    sharedInstance.setVideoState(false, 2);
                }
            } else if (this.H) {
                sharedInstance.setVideoState(false, 1);
            }
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        if (i == 11 || i == 17 || i == 4 || i == 10) {
            bm.h3(new g4b((byte) 12), 200L);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            b();
        } else if (i != 3 || sharedInstance.isVideoAvailable()) {
            g();
        } else {
            b();
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onVideoAvailableChange(boolean z) {
    }
}
