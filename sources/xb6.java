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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class xb6 extends FrameLayout implements RendererCommon.RendererEvents, kp7 {
    public long E;
    public c40 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final mk3 b;
    public cqb c;
    public TextureView d;
    public dc6 e;
    public b91 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final df0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public xb6(Context context, int i) {
        super(context);
        this.a = i;
        df0 df0Var = new df0(context);
        this.s = df0Var;
        df0Var.setAlpha(0.75f);
        addView(df0Var, dve.e(-1, -1, op7.D1));
        mk3 mk3Var = new mk3(context);
        this.b = mk3Var;
        mk3Var.setAlpha(0.0f);
        mk3Var.setVisibility(8);
        addView(mk3Var, dve.e(-1, -1, op7.D1));
    }

    private void setStreamMode(boolean z) {
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                b91 b91Var = new b91(getContext());
                this.f = b91Var;
                addView(b91Var, indexOfChild, dve.e(-1, -1, op7.D1));
                dc6 dc6Var = new dc6(getContext(), new dj4((Object) this, (byte) 12));
                this.e = dc6Var;
                addView(dc6Var, indexOfChild + 1, dve.e(-1, -1, op7.D1));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, dve.e(-1, -1, op7.D1));
            cqb cqbVar = new cqb(getContext());
            this.c = cqbVar;
            cqbVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, dve.e(-1, -1, op7.D1));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        dc6 dc6Var2 = this.e;
        if (dc6Var2 != null) {
            dc6Var2.setVisibility(z ? 0 : 8);
            this.f.setVisibility(z ? 0 : 8);
        }
        cqb cqbVar2 = this.c;
        if (cqbVar2 == null) {
            cqbVar2 = null;
        }
        if (cqbVar2 != null) {
            cqbVar2.setVisibility(z ? 8 : 0);
            this.d.setVisibility(z ? 8 : 0);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(wb6 wb6Var) {
        if (wb6Var instanceof ct9) {
            setStreamMode(true);
            ((ct9) wb6Var).L(this.e);
        } else if (wb6Var instanceof vs9) {
            setStreamMode(false);
            ((vs9) wb6Var).L(getSink());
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
        cqb cqbVar = this.c;
        if (cqbVar != null) {
            cqbVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        mk3 mk3Var = this.b;
        mk3Var.setVisibility(0);
        c61 c61Var = (c61) mk3Var.d;
        mk3Var.animate().alpha(this.I ? 1.0f : 0.0f).setInterpolator(r53.h).setDuration(320L).withEndAction(new zdc((byte) 23, this, z)).start();
        c61Var.setVisibility((!z || runnable == null) ? 8 : 0);
        c61Var.setOnClickListener(runnable == null ? null : new lm3(runnable, (byte) 5));
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wb6 wb6Var;
        ub6 ub6Var;
        if (i == op7.F2) {
            long longValue = ((Long) objArr[0]).longValue();
            c40 c40Var = this.F;
            if (c40Var == null || (wb6Var = (wb6) c40Var.b) == null || wb6Var.j() != longValue) {
                return;
            }
            boolean p = ((wb6) this.F.b).p();
            if (((wb6) this.F.b).b()) {
                wb6 wb6Var2 = (wb6) this.F.b;
                Objects.requireNonNull(wb6Var2);
                ub6Var = new ub6(wb6Var2, (byte) 9);
            } else {
                ub6Var = null;
            }
            d(ub6Var, p);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (!hm.m0) {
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
        if (!hm.m0 || !(view instanceof TextureView) || view.getVisibility() != 0) {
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
    public final void e(long j, c40 c40Var) {
        int i;
        ub6 ub6Var;
        wb6 wb6Var;
        wb6 wb6Var2;
        int L;
        int width;
        TextureView videoTextureView = getVideoTextureView();
        if (c40Var == null) {
            long j2 = this.E;
            if (j2 != 0 && this.y && videoTextureView != null) {
                File file = new File(ad4.z(4), um8.n(j2, "live", ".jpg"));
                Bitmap bitmap = videoTextureView.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(3);
                    if (bitmap.getWidth() > bitmap.getHeight()) {
                        width = hm.L(100.0f);
                        i = 4;
                        L = (int) ((bitmap.getHeight() / bitmap.getWidth()) * hm.L(100.0f));
                    } else {
                        i = 4;
                        L = hm.L(100.0f);
                        width = (int) ((bitmap.getWidth() / bitmap.getHeight()) * hm.L(100.0f));
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(width, L, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    float width2 = width / bitmap.getWidth();
                    canvas.scale(width2, width2);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    Utilities.stackBlurBitmap(createBitmap, hm.L(4.0f));
                    try {
                        createBitmap.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                    if (this.E != j) {
                        df0 df0Var = this.s;
                        if (j == 0) {
                            df0Var.b();
                        } else {
                            String absolutePath = new File(ad4.z(i), um8.n(j, "live", ".jpg")).getAbsolutePath();
                            int i2 = this.a;
                            if (j > 0) {
                                TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(j));
                                ep5 l = ep5.l(this.a, 1, Y1);
                                int c = Y1 != null ? rc0.c(Y1.id) : co2.f(0.2f, -16777216, -1);
                                df0Var.getImageReceiver().Y(ep5.g(absolutePath), "500_500_nocache", l, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{co2.f(0.2f, c, -16777216), co2.f(0.4f, c, -16777216)}), 0L, null, Y1, 0);
                            } else {
                                TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-j));
                                ep5 a = ep5.a(1, N0);
                                int c2 = N0 != null ? rc0.c(N0.id) : co2.f(0.2f, -16777216, -1);
                                df0Var.getImageReceiver().Y(ep5.g(absolutePath), "500_500_nocache", a, "50_50_b2", null, null, new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{co2.f(0.2f, c2, -16777216), co2.f(0.4f, c2, -16777216)}), 0L, null, N0, 0);
                            }
                        }
                    }
                    this.E = j;
                    this.F = c40Var;
                    if (this.y && c40Var != null && !c40Var.a) {
                        c40Var.a = true;
                        c40Var.m();
                    }
                    boolean z = c40Var == null && (wb6Var2 = (wb6) c40Var.b) != null && wb6Var2.p();
                    if (c40Var == null && (wb6Var = (wb6) c40Var.b) != null && wb6Var.b()) {
                        wb6 wb6Var3 = (wb6) c40Var.b;
                        Objects.requireNonNull(wb6Var3);
                        ub6Var = new ub6(wb6Var3, (byte) 9);
                    } else {
                        ub6Var = null;
                    }
                    d(ub6Var, z);
                }
            }
        }
        i = 4;
        if (this.E != j) {
        }
        this.E = j;
        this.F = c40Var;
        if (this.y) {
            c40Var.a = true;
            c40Var.m();
        }
        if (c40Var == null) {
        }
        if (c40Var == null) {
        }
        ub6Var = null;
        d(ub6Var, z);
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((z || !z2) && (textureView = getTextureView()) != null) {
            if (z2) {
                um8.t(textureView.animate().alpha(z ? 1.0f : 0.0f), r53.h, 320L);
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
            cqb cqbVar = this.c;
            if (cqbVar == null) {
                cqbVar = null;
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
            this.d.setTranslationY(b10.c(f4, max, f3, 2.0f) - (this.H / 2.0f));
            b(cqbVar, measuredWidth, measuredHeight);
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
            addView(view, dve.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        cqb cqbVar = this.c;
        if (cqbVar != null) {
            return cqbVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        cqb cqbVar = this.c;
        if (cqbVar != null) {
            return cqbVar;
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
        op7.f(this.a).b(this, op7.F2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        cqb cqbVar = this.c;
        if (cqbVar != null) {
            cqbVar.e();
        }
        op7.f(this.a).n(this, op7.F2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        if (!this.y) {
            c40 c40Var = this.F;
            if (c40Var != null && !c40Var.a) {
                c40Var.a = true;
                c40Var.m();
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
            cqb cqbVar = this.c;
            if (cqbVar == null) {
                cqbVar = null;
            }
            cqbVar.layout(0, 0, cqbVar.getMeasuredWidth(), cqbVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            dc6 dc6Var = this.e;
            dc6Var.layout(0, 0, dc6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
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
        cqb cqbVar = this.c;
        if (cqbVar != null) {
            cqbVar.setScreenRotation(defaultDisplay.getRotation());
        }
        this.G = false;
        super.onMeasure(i, i2);
        cqb cqbVar2 = this.c;
        if (cqbVar2 == null) {
            cqbVar2 = null;
        }
        this.d.getLayoutParams().width = cqbVar2.getMeasuredWidth();
        this.d.getLayoutParams().height = cqbVar2.getMeasuredHeight();
        super.onMeasure(i, i2);
        cqb cqbVar3 = this.c;
        if (cqbVar3 != null) {
            cqbVar3.f();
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
        op7 f = op7.f(this.a);
        int i2 = op7.F2;
        f.n(this, i2);
        this.a = i;
        op7.f(i).b(this, i2);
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
