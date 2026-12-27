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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class xm6 extends FrameLayout implements RendererCommon.RendererEvents, m28 {
    public long H;
    public s50 I;
    public boolean J;
    public float K;
    public boolean L;
    public int a;
    public final kp3 b;
    public ipd c;
    public TextureView d;
    public dn6 e;
    public xa1 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final vg0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public xm6(Context context, int i) {
        super(context);
        this.a = i;
        vg0 vg0Var = new vg0(context);
        this.s = vg0Var;
        vg0Var.setAlpha(0.75f);
        addView(vg0Var, hyg.e(-1, -1, q28.D1));
        kp3 kp3Var = new kp3(context);
        this.b = kp3Var;
        kp3Var.setAlpha(0.0f);
        kp3Var.setVisibility(8);
        addView(kp3Var, hyg.e(-1, -1, q28.D1));
    }

    private void setStreamMode(boolean z) {
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                xa1 xa1Var = new xa1(getContext());
                this.f = xa1Var;
                addView(xa1Var, indexOfChild, hyg.e(-1, -1, q28.D1));
                dn6 dn6Var = new dn6(getContext(), new yo4((Object) this, (byte) 13));
                this.e = dn6Var;
                addView(dn6Var, indexOfChild + 1, hyg.e(-1, -1, q28.D1));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, hyg.e(-1, -1, q28.D1));
            ipd ipdVar = new ipd(getContext());
            this.c = ipdVar;
            ipdVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, hyg.e(-1, -1, q28.D1));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        dn6 dn6Var2 = this.e;
        if (dn6Var2 != null) {
            dn6Var2.setVisibility(z ? 0 : 8);
            this.f.setVisibility(z ? 0 : 8);
        }
        ipd ipdVar2 = this.c;
        if (ipdVar2 == null) {
            ipdVar2 = null;
        }
        if (ipdVar2 != null) {
            ipdVar2.setVisibility(z ? 8 : 0);
            this.d.setVisibility(z ? 8 : 0);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(wm6 wm6Var) {
        if (wm6Var instanceof f7a) {
            setStreamMode(true);
            ((f7a) wm6Var).L(this.e);
        } else if (wm6Var instanceof y6a) {
            setStreamMode(false);
            ((y6a) wm6Var).L(getSink());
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
        ipd ipdVar = this.c;
        if (ipdVar != null) {
            ipdVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        if (this.L == z) {
            return;
        }
        this.L = z;
        kp3 kp3Var = this.b;
        kp3Var.setVisibility(0);
        y71 y71Var = (y71) kp3Var.d;
        kp3Var.animate().alpha(this.L ? 1.0f : 0.0f).setInterpolator(c93.h).setDuration(320L).withEndAction(new zde((byte) 23, this, z)).start();
        y71Var.setVisibility((!z || runnable == null) ? 8 : 0);
        y71Var.setOnClickListener(runnable == null ? null : new ir3(runnable, (byte) 7));
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wm6 wm6Var;
        um6 um6Var;
        if (i == q28.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            s50 s50Var = this.I;
            if (s50Var == null || (wm6Var = (wm6) s50Var.b) == null || wm6Var.j() != longValue) {
                return;
            }
            boolean p = ((wm6) this.I.b).p();
            if (((wm6) this.I.b).b()) {
                wm6 wm6Var2 = (wm6) this.I.b;
                Objects.requireNonNull(wm6Var2);
                um6Var = new um6(wm6Var2, (byte) 9);
            } else {
                um6Var = null;
            }
            d(um6Var, p);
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
        um6 um6Var;
        wm6 wm6Var;
        wm6 wm6Var2;
        int M;
        int width;
        TextureView videoTextureView = getVideoTextureView();
        if (s50Var == null) {
            long j2 = this.H;
            if (j2 != 0 && this.y && videoTextureView != null) {
                File file = new File(gk4.B(4), g09.n(j2, "live", ".jpg"));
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
                        lk4.g(e, true);
                    }
                    if (this.H != j) {
                        vg0 vg0Var = this.s;
                        if (j == 0) {
                            vg0Var.c();
                        } else {
                            String absolutePath = new File(gk4.B(i), g09.n(j, "live", ".jpg")).getAbsolutePath();
                            int i2 = this.a;
                            if (j > 0) {
                                TLRPC.User b2 = wp7.w1(i2).b2(Long.valueOf(j));
                                mz5 l = mz5.l(this.a, 1, b2);
                                int c = b2 != null ? je0.c(b2.id) : fr2.f(0.2f, -16777216, -1);
                                vg0Var.getImageReceiver().X(mz5.g(absolutePath), "500_500_nocache", l, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fr2.f(0.2f, c, -16777216), fr2.f(0.4f, c, -16777216)}), 0L, null, b2, 0);
                            } else {
                                TLRPC.Chat O0 = wp7.w1(i2).O0(Long.valueOf(-j));
                                mz5 a = mz5.a(1, O0);
                                int c2 = O0 != null ? je0.c(O0.id) : fr2.f(0.2f, -16777216, -1);
                                vg0Var.getImageReceiver().X(mz5.g(absolutePath), "500_500_nocache", a, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{fr2.f(0.2f, c2, -16777216), fr2.f(0.4f, c2, -16777216)}), 0L, null, O0, 0);
                            }
                        }
                    }
                    this.H = j;
                    this.I = s50Var;
                    if (this.y && s50Var != null && !s50Var.a) {
                        s50Var.a = true;
                        s50Var.m();
                    }
                    boolean z = s50Var == null && (wm6Var2 = (wm6) s50Var.b) != null && wm6Var2.p();
                    if (s50Var == null && (wm6Var = (wm6) s50Var.b) != null && wm6Var.b()) {
                        wm6 wm6Var3 = (wm6) s50Var.b;
                        Objects.requireNonNull(wm6Var3);
                        um6Var = new um6(wm6Var3, (byte) 9);
                    } else {
                        um6Var = null;
                    }
                    d(um6Var, z);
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
        um6Var = null;
        d(um6Var, z);
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((z || !z2) && (textureView = getTextureView()) != null) {
            if (z2) {
                g09.u(textureView.animate().alpha(z ? 1.0f : 0.0f), c93.h, 320L);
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
            ipd ipdVar = this.c;
            if (ipdVar == null) {
                ipdVar = null;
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
            b(ipdVar, measuredWidth, measuredHeight);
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
            addView(view, hyg.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        ipd ipdVar = this.c;
        if (ipdVar != null) {
            return ipdVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        ipd ipdVar = this.c;
        if (ipdVar != null) {
            return ipdVar;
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
        q28.f(this.a).b(this, q28.H2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        ipd ipdVar = this.c;
        if (ipdVar != null) {
            ipdVar.e();
        }
        q28.f(this.a).n(this, q28.H2);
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
            ipd ipdVar = this.c;
            if (ipdVar == null) {
                ipdVar = null;
            }
            ipdVar.layout(0, 0, ipdVar.getMeasuredWidth(), ipdVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            dn6 dn6Var = this.e;
            dn6Var.layout(0, 0, dn6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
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
        ipd ipdVar = this.c;
        if (ipdVar != null) {
            ipdVar.setScreenRotation(defaultDisplay.getRotation());
        }
        this.J = false;
        super.onMeasure(i, i2);
        ipd ipdVar2 = this.c;
        if (ipdVar2 == null) {
            ipdVar2 = null;
        }
        this.d.getLayoutParams().width = ipdVar2.getMeasuredWidth();
        this.d.getLayoutParams().height = ipdVar2.getMeasuredHeight();
        super.onMeasure(i, i2);
        ipd ipdVar3 = this.c;
        if (ipdVar3 != null) {
            ipdVar3.f();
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
        q28 f = q28.f(this.a);
        int i2 = q28.H2;
        f.n(this, i2);
        this.a = i;
        q28.f(i).b(this, i2);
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
