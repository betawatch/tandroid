// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.TLRPC;
import org.webrtc.RendererCommon;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class zm6 extends FrameLayout implements RendererCommon.RendererEvents, a38 {
    public long H;
    public s50 I;
    public boolean J;
    public float K;
    public boolean L;
    public int a;
    public final lp3 b;
    public rqd c;
    public TextureView d;
    public fn6 e;
    public ya1 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final vg0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public zm6(Context context, int i) {
        super(context);
        this.a = i;
        vg0 vg0Var = new vg0(context);
        this.s = vg0Var;
        vg0Var.setAlpha(0.75f);
        addView(vg0Var, tzg.e(-1, -1, e38.D1));
        lp3 lp3Var = new lp3(context);
        this.b = lp3Var;
        lp3Var.setAlpha(0.0f);
        lp3Var.setVisibility(8);
        addView(lp3Var, tzg.e(-1, -1, e38.D1));
    }

    private void setStreamMode(boolean z) {
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                ya1 ya1Var = new ya1(getContext());
                this.f = ya1Var;
                addView(ya1Var, indexOfChild, tzg.e(-1, -1, e38.D1));
                fn6 fn6Var = new fn6(getContext(), new zo4((Object) this, (byte) 13));
                this.e = fn6Var;
                addView(fn6Var, indexOfChild + 1, tzg.e(-1, -1, e38.D1));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, tzg.e(-1, -1, e38.D1));
            rqd rqdVar = new rqd(getContext());
            this.c = rqdVar;
            rqdVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, tzg.e(-1, -1, e38.D1));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        fn6 fn6Var2 = this.e;
        if (fn6Var2 != null) {
            fn6Var2.setVisibility(z ? 0 : 8);
            this.f.setVisibility(z ? 0 : 8);
        }
        rqd rqdVar2 = this.c;
        if (rqdVar2 == null) {
            rqdVar2 = null;
        }
        if (rqdVar2 != null) {
            rqdVar2.setVisibility(z ? 8 : 0);
            this.d.setVisibility(z ? 8 : 0);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(ym6 ym6Var) {
        if (ym6Var instanceof e8a) {
            setStreamMode(true);
            ((e8a) ym6Var).L(this.e);
        } else if (ym6Var instanceof x7a) {
            setStreamMode(false);
            ((x7a) ym6Var).L(getSink());
        }
    }

    public final void b(View view, int i, int i2) {
        float measuredWidth = view.getMeasuredWidth();
        float f = i;
        float measuredHeight = view.getMeasuredHeight();
        float f2 = i2;
        float max = Math.max(measuredWidth / f, measuredHeight / f2);
        view.setScaleX(max);
        view.setScaleY(max);
        view.setTranslationX((f - (measuredWidth * max)) / 2.0f);
        view.setTranslationY(((f2 - (measuredHeight * max)) / 2.0f) - (this.K / 2.0f));
    }

    public final void c() {
        rqd rqdVar = this.c;
        if (rqdVar != null) {
            rqdVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        if (this.L == z) {
            return;
        }
        this.L = z;
        lp3 lp3Var = this.b;
        lp3Var.setVisibility(0);
        z71 z71Var = (z71) lp3Var.d;
        lp3Var.animate().alpha(this.L ? 1.0f : 0.0f).setInterpolator(d93.h).setDuration(320L).withEndAction(new lfe((byte) 23, this, z)).start();
        z71Var.setVisibility((!z || runnable == null) ? 8 : 0);
        z71Var.setOnClickListener(runnable == null ? null : new jr3(runnable, (byte) 7));
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ym6 ym6Var;
        wm6 wm6Var;
        if (i == e38.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            s50 s50Var = this.I;
            if (s50Var == null || (ym6Var = (ym6) s50Var.b) == null || ym6Var.j() != longValue) {
                return;
            }
            boolean p = ((ym6) this.I.b).p();
            if (((ym6) this.I.b).b()) {
                ym6 ym6Var2 = (ym6) this.I.b;
                Objects.requireNonNull(ym6Var2);
                wm6Var = new wm6(ym6Var2, (byte) 9);
            } else {
                wm6Var = null;
            }
            d(wm6Var, p);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!an.n0) {
            super.draw(canvas);
            return;
        }
        if (this.r) {
            if (this.f != null) {
                canvas.save();
                canvas.translate(this.f.getX(), this.f.getY());
                this.f.draw(canvas);
                canvas.restore();
                return;
            }
            return;
        }
        TextureView textureView = this.d;
        if (textureView == null || (bitmap = textureView.getBitmap()) == null) {
            return;
        }
        canvas.save();
        canvas.translate(this.d.getX(), this.d.getY());
        canvas.scale((this.d.getScaleX() * this.d.getWidth()) / bitmap.getWidth(), (this.d.getScaleY() * this.d.getHeight()) / bitmap.getHeight());
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!an.n0 || !(view instanceof TextureView) || view.getVisibility() != 0) {
            return super.drawChild(canvas, view, j);
        }
        TextureView textureView = (TextureView) view;
        Bitmap bitmap = textureView.getBitmap();
        if (bitmap == null) {
            return true;
        }
        canvas.save();
        canvas.translate(textureView.getX(), textureView.getY());
        canvas.scale((textureView.getScaleX() * textureView.getWidth()) / bitmap.getWidth(), (textureView.getScaleY() * textureView.getHeight()) / bitmap.getHeight());
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(long j, s50 s50Var) {
        int i;
        wm6 wm6Var;
        ym6 ym6Var;
        ym6 ym6Var2;
        int M;
        int width;
        TextureView videoTextureView = getVideoTextureView();
        if (s50Var == null) {
            long j2 = this.H;
            if (j2 != 0 && this.y && videoTextureView != null) {
                File file = new File(hk4.B(4), g19.n(j2, "live", ".jpg"));
                Bitmap bitmap = videoTextureView.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(3);
                    if (bitmap.getWidth() > bitmap.getHeight()) {
                        width = an.M(100.0f);
                        i = 4;
                        M = (int) ((bitmap.getHeight() / bitmap.getWidth()) * an.M(100.0f));
                    } else {
                        i = 4;
                        M = an.M(100.0f);
                        width = (int) ((bitmap.getWidth() / bitmap.getHeight()) * an.M(100.0f));
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(width, M, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    float width2 = width / bitmap.getWidth();
                    canvas.scale(width2, width2);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    Utilities.stackBlurBitmap(createBitmap, an.M(4.0f));
                    try {
                        createBitmap.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                    if (this.H != j) {
                        vg0 vg0Var = this.s;
                        if (j == 0) {
                            vg0Var.c();
                        } else {
                            String absolutePath = new File(hk4.B(i), g19.n(j, "live", ".jpg")).getAbsolutePath();
                            int i2 = this.a;
                            if (j > 0) {
                                TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(j));
                                oz5 l = oz5.l(this.a, 1, b2);
                                int c = b2 != null ? je0.c(b2.id) : gr2.f(0.2f, -16777216, -1);
                                vg0Var.getImageReceiver().X(oz5.g(absolutePath), "500_500_nocache", l, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{gr2.f(0.2f, c, -16777216), gr2.f(0.4f, c, -16777216)}), 0L, null, b2, 0);
                            } else {
                                TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-j));
                                oz5 a = oz5.a(1, O0);
                                int c2 = O0 != null ? je0.c(O0.id) : gr2.f(0.2f, -16777216, -1);
                                vg0Var.getImageReceiver().X(oz5.g(absolutePath), "500_500_nocache", a, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{gr2.f(0.2f, c2, -16777216), gr2.f(0.4f, c2, -16777216)}), 0L, null, O0, 0);
                            }
                        }
                    }
                    this.H = j;
                    this.I = s50Var;
                    if (this.y && s50Var != null && !s50Var.a) {
                        s50Var.a = true;
                        s50Var.m();
                    }
                    boolean z = s50Var == null && (ym6Var2 = (ym6) s50Var.b) != null && ym6Var2.p();
                    if (s50Var == null && (ym6Var = (ym6) s50Var.b) != null && ym6Var.b()) {
                        ym6 ym6Var3 = (ym6) s50Var.b;
                        Objects.requireNonNull(ym6Var3);
                        wm6Var = new wm6(ym6Var3, (byte) 9);
                    } else {
                        wm6Var = null;
                    }
                    d(wm6Var, z);
                }
            }
        }
        i = 4;
        if (this.H != j) {
        }
        this.H = j;
        this.I = s50Var;
        if (this.y) {
            s50Var.a = true;
            s50Var.m();
        }
        if (s50Var == null) {
        }
        if (s50Var == null) {
        }
        wm6Var = null;
        d(wm6Var, z);
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((z || !z2) && (textureView = getTextureView()) != null) {
            if (z2) {
                g19.u(textureView.animate().alpha(z ? 1.0f : 0.0f), d93.h, 320L);
            } else {
                textureView.animate().cancel();
                textureView.setAlpha(z ? 1.0f : 0.0f);
            }
        }
    }

    public final void g() {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (!isAttachedToWindow() || measuredWidth <= 0 || measuredHeight <= 0) {
            return;
        }
        if (this.r) {
            if (this.e != null) {
                this.f.setTranslationY((-this.K) / 2.0f);
                b(this.e, measuredWidth, measuredHeight);
                return;
            }
            return;
        }
        TextureView textureView = this.d;
        if (textureView != null) {
            rqd rqdVar = this.c;
            if (rqdVar == null) {
                rqdVar = null;
            }
            int measuredWidth2 = textureView.getMeasuredWidth();
            int measuredHeight2 = this.d.getMeasuredHeight();
            this.d.setPivotX(0.0f);
            this.d.setPivotY(0.0f);
            float f = measuredWidth;
            float f2 = measuredWidth2;
            float f3 = measuredHeight;
            float f4 = measuredHeight2;
            float max = Math.max(f / f2, f3 / f4);
            this.d.setScaleX(max);
            this.d.setScaleY(max);
            this.d.setTranslationX((f - (f2 * max)) / 2.0f);
            this.d.setTranslationY(w50.c(f4, max, f3, 2.0f) - (this.K / 2.0f));
            b(rqdVar, measuredWidth, measuredHeight);
        }
    }

    public Bitmap getBitmap() {
        TextureView videoTextureView = getVideoTextureView();
        if (videoTextureView != null) {
            return videoTextureView.getBitmap();
        }
        return null;
    }

    public View getPlaceholderView() {
        if (this.w == null) {
            View view = new View(getContext());
            this.w = view;
            addView(view, tzg.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        rqd rqdVar = this.c;
        if (rqdVar != null) {
            return rqdVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        rqd rqdVar = this.c;
        if (rqdVar != null) {
            return rqdVar;
        }
        return null;
    }

    public TextureView getVideoTextureView() {
        return this.r ? this.e : this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
        e38.f(this.a).b(this, e38.H2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        rqd rqdVar = this.c;
        if (rqdVar != null) {
            rqdVar.e();
        }
        e38.f(this.a).n(this, e38.H2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        if (!this.y) {
            s50 s50Var = this.I;
            if (s50Var != null && !s50Var.a) {
                s50Var.a = true;
                s50Var.m();
            }
            this.y = true;
        }
        f(true, true);
        Runnable runnable = this.x;
        if (runnable != null) {
            runnable.run();
            this.x = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        this.s.layout(0, 0, i5, i6);
        this.b.layout(0, 0, i5, i6);
        View view = this.w;
        if (view != null) {
            view.layout(0, 0, i5, i6);
        }
        TextureView textureView = this.d;
        if (textureView != null) {
            textureView.layout(0, 0, textureView.getMeasuredWidth(), this.d.getMeasuredHeight());
            rqd rqdVar = this.c;
            if (rqdVar == null) {
                rqdVar = null;
            }
            rqdVar.layout(0, 0, rqdVar.getMeasuredWidth(), rqdVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            fn6 fn6Var = this.e;
            fn6Var.layout(0, 0, fn6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
        }
        g();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.r || this.d == null) {
            super.onMeasure(i, i2);
            return;
        }
        this.J = true;
        Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        rqd rqdVar = this.c;
        if (rqdVar != null) {
            rqdVar.setScreenRotation(defaultDisplay.getRotation());
        }
        this.J = false;
        super.onMeasure(i, i2);
        rqd rqdVar2 = this.c;
        if (rqdVar2 == null) {
            rqdVar2 = null;
        }
        this.d.getLayoutParams().width = rqdVar2.getMeasuredWidth();
        this.d.getLayoutParams().height = rqdVar2.getMeasuredHeight();
        super.onMeasure(i, i2);
        rqd rqdVar3 = this.c;
        if (rqdVar3 != null) {
            rqdVar3.f();
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.J) {
            return;
        }
        super.requestLayout();
    }

    public void setAccount(int i) {
        if (this.a == i) {
            return;
        }
        if (!isAttachedToWindow()) {
            this.a = i;
            return;
        }
        e38 f = e38.f(this.a);
        int i2 = e38.H2;
        f.n(this, i2);
        this.a = i;
        e38.f(i).b(this, i2);
    }

    public void setKeyboardOffset(float f) {
        this.K = f;
        g();
    }

    public void setOnFirstFrameCallback(Runnable runnable) {
        this.x = runnable;
    }

    public void setSecure(boolean z) {
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
