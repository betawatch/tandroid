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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class yd6 extends FrameLayout implements RendererCommon.RendererEvents, as7 {
    public long E;
    public z30 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final dl3 b;
    public zsb c;
    public TextureView d;
    public ee6 e;
    public y81 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final af0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public yd6(Context context, int i) {
        super(context);
        this.a = i;
        af0 af0Var = new af0(context);
        this.s = af0Var;
        af0Var.setAlpha(0.75f);
        addView(af0Var, tye.e(-1, -1, es7.D1));
        dl3 dl3Var = new dl3(context);
        this.b = dl3Var;
        dl3Var.setAlpha(0.0f);
        dl3Var.setVisibility(8);
        addView(dl3Var, tye.e(-1, -1, es7.D1));
    }

    private void setStreamMode(boolean z) {
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                y81 y81Var = new y81(getContext());
                this.f = y81Var;
                addView(y81Var, indexOfChild, tye.e(-1, -1, es7.D1));
                ee6 ee6Var = new ee6(getContext(), new co4((Object) this, (byte) 12));
                this.e = ee6Var;
                addView(ee6Var, indexOfChild + 1, tye.e(-1, -1, es7.D1));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, tye.e(-1, -1, es7.D1));
            zsb zsbVar = new zsb(getContext());
            this.c = zsbVar;
            zsbVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, tye.e(-1, -1, es7.D1));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        ee6 ee6Var2 = this.e;
        if (ee6Var2 != null) {
            ee6Var2.setVisibility(z ? 0 : 8);
            this.f.setVisibility(z ? 0 : 8);
        }
        zsb zsbVar2 = this.c;
        if (zsbVar2 == null) {
            zsbVar2 = null;
        }
        if (zsbVar2 != null) {
            zsbVar2.setVisibility(z ? 8 : 0);
            this.d.setVisibility(z ? 8 : 0);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(xd6 xd6Var) {
        if (xd6Var instanceof uv9) {
            setStreamMode(true);
            ((uv9) xd6Var).L(this.e);
        } else if (xd6Var instanceof nv9) {
            setStreamMode(false);
            ((nv9) xd6Var).L(getSink());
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
        view.setTranslationY(((f2 - (measuredHeight * max)) / 2.0f) - (this.H / 2.0f));
    }

    public final void c() {
        zsb zsbVar = this.c;
        if (zsbVar != null) {
            zsbVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        dl3 dl3Var = this.b;
        dl3Var.setVisibility(0);
        a61 a61Var = (a61) dl3Var.d;
        dl3Var.animate().alpha(this.I ? 1.0f : 0.0f).setInterpolator(j63.h).setDuration(320L).withEndAction(new xgc((byte) 23, this, z)).start();
        a61Var.setVisibility((!z || runnable == null) ? 8 : 0);
        a61Var.setOnClickListener(runnable == null ? null : new bn3(runnable, (byte) 5));
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xd6 xd6Var;
        vd6 vd6Var;
        if (i == es7.F2) {
            long longValue = ((Long) objArr[0]).longValue();
            z30 z30Var = this.F;
            if (z30Var == null || (xd6Var = (xd6) z30Var.b) == null || xd6Var.j() != longValue) {
                return;
            }
            boolean p = ((xd6) this.F.b).p();
            if (((xd6) this.F.b).b()) {
                xd6 xd6Var2 = (xd6) this.F.b;
                Objects.requireNonNull(xd6Var2);
                vd6Var = new vd6(xd6Var2, (byte) 9);
            } else {
                vd6Var = null;
            }
            d(vd6Var, p);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!ol.m0) {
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
        if (!ol.m0 || !(view instanceof TextureView) || view.getVisibility() != 0) {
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
    public final void e(long j, z30 z30Var) {
        int i;
        vd6 vd6Var;
        xd6 xd6Var;
        xd6 xd6Var2;
        int M;
        int width;
        TextureView videoTextureView = getVideoTextureView();
        if (z30Var == null) {
            long j2 = this.E;
            if (j2 != 0 && this.y && videoTextureView != null) {
                File file = new File(qe4.A(4), op8.n(j2, "live", ".jpg"));
                Bitmap bitmap = videoTextureView.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(3);
                    if (bitmap.getWidth() > bitmap.getHeight()) {
                        width = ol.M(100.0f);
                        i = 4;
                        M = (int) ((bitmap.getHeight() / bitmap.getWidth()) * ol.M(100.0f));
                    } else {
                        i = 4;
                        M = ol.M(100.0f);
                        width = (int) ((bitmap.getWidth() / bitmap.getHeight()) * ol.M(100.0f));
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(width, M, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    float width2 = width / bitmap.getWidth();
                    canvas.scale(width2, width2);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    Utilities.stackBlurBitmap(createBitmap, ol.M(4.0f));
                    try {
                        createBitmap.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                    if (this.E != j) {
                        af0 af0Var = this.s;
                        if (j == 0) {
                            af0Var.b();
                        } else {
                            String absolutePath = new File(qe4.A(i), op8.n(j, "live", ".jpg")).getAbsolutePath();
                            int i2 = this.a;
                            if (j > 0) {
                                TLRPC.User X1 = zg7.s1(i2).X1(Long.valueOf(j));
                                dr5 l = dr5.l(this.a, 1, X1);
                                int c = X1 != null ? oc0.c(X1.id) : lo2.f(0.2f, -16777216, -1);
                                af0Var.getImageReceiver().Y(dr5.g(absolutePath), "500_500_nocache", l, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{lo2.f(0.2f, c, -16777216), lo2.f(0.4f, c, -16777216)}), 0L, null, X1, 0);
                            } else {
                                TLRPC.Chat M0 = zg7.s1(i2).M0(Long.valueOf(-j));
                                dr5 a = dr5.a(1, M0);
                                int c2 = M0 != null ? oc0.c(M0.id) : lo2.f(0.2f, -16777216, -1);
                                af0Var.getImageReceiver().Y(dr5.g(absolutePath), "500_500_nocache", a, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{lo2.f(0.2f, c2, -16777216), lo2.f(0.4f, c2, -16777216)}), 0L, null, M0, 0);
                            }
                        }
                    }
                    this.E = j;
                    this.F = z30Var;
                    if (this.y && z30Var != null && !z30Var.a) {
                        z30Var.a = true;
                        z30Var.m();
                    }
                    boolean z = z30Var == null && (xd6Var2 = (xd6) z30Var.b) != null && xd6Var2.p();
                    if (z30Var == null && (xd6Var = (xd6) z30Var.b) != null && xd6Var.b()) {
                        xd6 xd6Var3 = (xd6) z30Var.b;
                        Objects.requireNonNull(xd6Var3);
                        vd6Var = new vd6(xd6Var3, (byte) 9);
                    } else {
                        vd6Var = null;
                    }
                    d(vd6Var, z);
                }
            }
        }
        i = 4;
        if (this.E != j) {
        }
        this.E = j;
        this.F = z30Var;
        if (this.y) {
            z30Var.a = true;
            z30Var.m();
        }
        if (z30Var == null) {
        }
        if (z30Var == null) {
        }
        vd6Var = null;
        d(vd6Var, z);
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((z || !z2) && (textureView = getTextureView()) != null) {
            if (z2) {
                op8.t(textureView.animate().alpha(z ? 1.0f : 0.0f), j63.h, 320L);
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
                this.f.setTranslationY((-this.H) / 2.0f);
                b(this.e, measuredWidth, measuredHeight);
                return;
            }
            return;
        }
        TextureView textureView = this.d;
        if (textureView != null) {
            zsb zsbVar = this.c;
            if (zsbVar == null) {
                zsbVar = null;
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
            this.d.setTranslationY(z00.c(f4, max, f3, 2.0f) - (this.H / 2.0f));
            b(zsbVar, measuredWidth, measuredHeight);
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
            addView(view, tye.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        zsb zsbVar = this.c;
        if (zsbVar != null) {
            return zsbVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        zsb zsbVar = this.c;
        if (zsbVar != null) {
            return zsbVar;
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
        es7.f(this.a).b(this, es7.F2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        zsb zsbVar = this.c;
        if (zsbVar != null) {
            zsbVar.e();
        }
        es7.f(this.a).n(this, es7.F2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        if (!this.y) {
            z30 z30Var = this.F;
            if (z30Var != null && !z30Var.a) {
                z30Var.a = true;
                z30Var.m();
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
            zsb zsbVar = this.c;
            if (zsbVar == null) {
                zsbVar = null;
            }
            zsbVar.layout(0, 0, zsbVar.getMeasuredWidth(), zsbVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            ee6 ee6Var = this.e;
            ee6Var.layout(0, 0, ee6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
        }
        g();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.r || this.d == null) {
            super.onMeasure(i, i2);
            return;
        }
        this.G = true;
        Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        zsb zsbVar = this.c;
        if (zsbVar != null) {
            zsbVar.setScreenRotation(defaultDisplay.getRotation());
        }
        this.G = false;
        super.onMeasure(i, i2);
        zsb zsbVar2 = this.c;
        if (zsbVar2 == null) {
            zsbVar2 = null;
        }
        this.d.getLayoutParams().width = zsbVar2.getMeasuredWidth();
        this.d.getLayoutParams().height = zsbVar2.getMeasuredHeight();
        super.onMeasure(i, i2);
        zsb zsbVar3 = this.c;
        if (zsbVar3 != null) {
            zsbVar3.f();
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.G) {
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
        es7 f = es7.f(this.a);
        int i2 = es7.F2;
        f.n(this, i2);
        this.a = i;
        es7.f(i).b(this, i2);
    }

    public void setKeyboardOffset(float f) {
        this.H = f;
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
