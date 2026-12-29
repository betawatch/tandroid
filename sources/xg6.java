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
import org.webrtc.RendererCommon;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class xg6 extends FrameLayout implements RendererCommon.RendererEvents, ax7 {
    public long H;
    public d50 I;
    public boolean J;
    public float K;
    public boolean L;
    public int a;
    public final mm3 b;
    public ble c;
    public TextureView d;
    public dh6 e;
    public u91 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final cg0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public xg6(Context context, int i) {
        super(context);
        this.a = i;
        cg0 cg0Var = new cg0(context);
        this.s = cg0Var;
        cg0Var.setAlpha(0.75f);
        addView(cg0Var, euh.e(-1, -1, ex7.D1));
        mm3 mm3Var = new mm3(context);
        this.b = mm3Var;
        mm3Var.setAlpha(0.0f);
        mm3Var.setVisibility(8);
        addView(mm3Var, euh.e(-1, -1, ex7.D1));
    }

    private void setStreamMode(boolean z) {
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                u91 u91Var = new u91(getContext());
                this.f = u91Var;
                addView(u91Var, indexOfChild, euh.e(-1, -1, ex7.D1));
                dh6 dh6Var = new dh6(getContext(), new nk4(this));
                this.e = dh6Var;
                addView(dh6Var, indexOfChild + 1, euh.e(-1, -1, ex7.D1));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, euh.e(-1, -1, ex7.D1));
            ble bleVar = new ble(getContext());
            this.c = bleVar;
            bleVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, euh.e(-1, -1, ex7.D1));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        dh6 dh6Var2 = this.e;
        if (dh6Var2 != null) {
            dh6Var2.setVisibility(z ? 0 : 8);
            this.f.setVisibility(z ? 0 : 8);
        }
        ble bleVar2 = this.c;
        if (bleVar2 == null) {
            bleVar2 = null;
        }
        if (bleVar2 != null) {
            bleVar2.setVisibility(z ? 8 : 0);
            this.d.setVisibility(z ? 8 : 0);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(wg6 wg6Var) {
        if (wg6Var instanceof m0a) {
            setStreamMode(true);
            ((m0a) wg6Var).L(this.e);
        } else if (wg6Var instanceof g0a) {
            setStreamMode(false);
            ((g0a) wg6Var).L(getSink());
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
        ble bleVar = this.c;
        if (bleVar != null) {
            bleVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        if (this.L == z) {
            return;
        }
        this.L = z;
        mm3 mm3Var = this.b;
        mm3Var.setVisibility(0);
        w61 w61Var = (w61) mm3Var.d;
        mm3Var.animate().alpha(this.L ? 1.0f : 0.0f).setInterpolator(i63.h).setDuration(320L).withEndAction(new s9f(this, z, (byte) 23)).start();
        w61Var.setVisibility((!z || runnable == null) ? 8 : 0);
        w61Var.setOnClickListener(runnable == null ? null : new ko3(runnable, (byte) 7));
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wg6 wg6Var;
        ug6 ug6Var;
        if (i == ex7.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            d50 d50Var = this.I;
            if (d50Var == null || (wg6Var = (wg6) d50Var.b) == null || wg6Var.j() != longValue) {
                return;
            }
            boolean p = ((wg6) this.I.b).p();
            if (((wg6) this.I.b).b()) {
                wg6 wg6Var2 = (wg6) this.I.b;
                Objects.requireNonNull(wg6Var2);
                ug6Var = new ug6(wg6Var2, (byte) 9);
            } else {
                ug6Var = null;
            }
            d(ug6Var, p);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!nm.n0) {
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
        if (!nm.n0 || !(view instanceof TextureView) || view.getVisibility() != 0) {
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
    public final void e(long j, d50 d50Var) {
        int i;
        ug6 ug6Var;
        wg6 wg6Var;
        wg6 wg6Var2;
        int M;
        int width;
        TextureView videoTextureView = getVideoTextureView();
        if (d50Var == null) {
            long j2 = this.H;
            if (j2 != 0 && this.y && videoTextureView != null) {
                File file = new File(pg4.B(4), nu8.n(j2, "live", ".jpg"));
                Bitmap bitmap = videoTextureView.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(3);
                    if (bitmap.getWidth() > bitmap.getHeight()) {
                        width = nm.M(100.0f);
                        i = 4;
                        M = (int) ((bitmap.getHeight() / bitmap.getWidth()) * nm.M(100.0f));
                    } else {
                        i = 4;
                        M = nm.M(100.0f);
                        width = (int) ((bitmap.getWidth() / bitmap.getHeight()) * nm.M(100.0f));
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(width, M, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    float width2 = width / bitmap.getWidth();
                    canvas.scale(width2, width2);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    Utilities.stackBlurBitmap(createBitmap, nm.M(4.0f));
                    try {
                        createBitmap.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                    if (this.H != j) {
                        cg0 cg0Var = this.s;
                        if (j == 0) {
                            cg0Var.c();
                        } else {
                            String absolutePath = new File(pg4.B(i), nu8.n(j, "live", ".jpg")).getAbsolutePath();
                            int i2 = this.a;
                            if (j > 0) {
                                k2d b2 = mk7.w1(i2).b2(Long.valueOf(j));
                                au5 l = au5.l(this.a, 1, b2);
                                int c = b2 != null ? sd0.c(b2.id) : so2.f(0.2f, -16777216, -1);
                                cg0Var.getImageReceiver().W(au5.g(absolutePath), "500_500_nocache", l, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{so2.f(0.2f, c, -16777216), so2.f(0.4f, c, -16777216)}), 0L, null, b2, 0);
                            } else {
                                bxb O0 = mk7.w1(i2).O0(Long.valueOf(-j));
                                au5 a = au5.a(1, O0);
                                int c2 = O0 != null ? sd0.c(O0.id) : so2.f(0.2f, -16777216, -1);
                                cg0Var.getImageReceiver().W(au5.g(absolutePath), "500_500_nocache", a, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{so2.f(0.2f, c2, -16777216), so2.f(0.4f, c2, -16777216)}), 0L, null, O0, 0);
                            }
                        }
                    }
                    this.H = j;
                    this.I = d50Var;
                    if (this.y && d50Var != null && !d50Var.a) {
                        d50Var.a = true;
                        d50Var.m();
                    }
                    boolean z = d50Var == null && (wg6Var2 = (wg6) d50Var.b) != null && wg6Var2.p();
                    if (d50Var == null && (wg6Var = (wg6) d50Var.b) != null && wg6Var.b()) {
                        wg6 wg6Var3 = (wg6) d50Var.b;
                        Objects.requireNonNull(wg6Var3);
                        ug6Var = new ug6(wg6Var3, (byte) 9);
                    } else {
                        ug6Var = null;
                    }
                    d(ug6Var, z);
                }
            }
        }
        i = 4;
        if (this.H != j) {
        }
        this.H = j;
        this.I = d50Var;
        if (this.y) {
            d50Var.a = true;
            d50Var.m();
        }
        if (d50Var == null) {
        }
        if (d50Var == null) {
        }
        ug6Var = null;
        d(ug6Var, z);
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((z || !z2) && (textureView = getTextureView()) != null) {
            if (z2) {
                nu8.u(textureView.animate().alpha(z ? 1.0f : 0.0f), i63.h, 320L);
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
            ble bleVar = this.c;
            if (bleVar == null) {
                bleVar = null;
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
            this.d.setTranslationY(h50.c(f4, max, f3, 2.0f) - (this.K / 2.0f));
            b(bleVar, measuredWidth, measuredHeight);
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
            addView(view, euh.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        ble bleVar = this.c;
        if (bleVar != null) {
            return bleVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        ble bleVar = this.c;
        if (bleVar != null) {
            return bleVar;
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
        ex7.f(this.a).b(this, ex7.H2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        ble bleVar = this.c;
        if (bleVar != null) {
            bleVar.e();
        }
        ex7.f(this.a).n(this, ex7.H2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        if (!this.y) {
            d50 d50Var = this.I;
            if (d50Var != null && !d50Var.a) {
                d50Var.a = true;
                d50Var.m();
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
            ble bleVar = this.c;
            if (bleVar == null) {
                bleVar = null;
            }
            bleVar.layout(0, 0, bleVar.getMeasuredWidth(), bleVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            dh6 dh6Var = this.e;
            dh6Var.layout(0, 0, dh6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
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
        ble bleVar = this.c;
        if (bleVar != null) {
            bleVar.setScreenRotation(defaultDisplay.getRotation());
        }
        this.J = false;
        super.onMeasure(i, i2);
        ble bleVar2 = this.c;
        if (bleVar2 == null) {
            bleVar2 = null;
        }
        this.d.getLayoutParams().width = bleVar2.getMeasuredWidth();
        this.d.getLayoutParams().height = bleVar2.getMeasuredHeight();
        super.onMeasure(i, i2);
        ble bleVar3 = this.c;
        if (bleVar3 != null) {
            bleVar3.f();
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
        ex7 f = ex7.f(this.a);
        int i2 = ex7.H2;
        f.n(this, i2);
        this.a = i;
        ex7.f(i).b(this, i2);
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
