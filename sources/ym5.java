// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ym5 extends FrameLayout implements do5 {
    public ImageView A0;
    public boolean B0;
    public final Rect C0;
    public xn7 D0;
    public int E0;
    public int F0;
    public int G0;
    public final Paint H;
    public ValueAnimator H0;
    public boolean I;
    public int I0;
    public final fh2 J;
    public int J0;
    public final yl5 K;
    public ValueAnimator K0;
    public boolean L;
    public boolean L0;
    public float M;
    public final FrameLayout N;
    public final int O;
    public final p5b P;
    public int Q;
    public final a01 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public float V;
    public final Paint W;
    public final um5 a;
    public final yj9 a0;
    public boolean b;
    public final ImageView b0;
    public fm5 c;
    public boolean c0;
    public dm5 d;
    public float d0;
    public fm5 e;
    public final xm5 e0;
    public boolean f;
    public ValueAnimator f0;
    public boolean g0;
    public boolean h;
    public float h0;
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public boolean m0;
    public boolean n;
    public float n0;
    public final ImageReceiver o0;
    public final ArrayList p0;
    public eo5 q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public float s0;
    public Bitmap t0;
    public Paint u0;
    public boolean v0;
    public boolean w;
    public float w0;
    public gh2 x;
    public final e93 x0;
    public final zn5 y;
    public final Drawable y0;
    public float z0;

    public ym5(zn5 zn5Var, fh2 fh2Var, yl5 yl5Var) {
        super(zn5Var.getContext());
        this.H = new Paint(1);
        Paint paint = new Paint(1);
        this.W = paint;
        this.d0 = 1.0f;
        this.o0 = new ImageReceiver(null);
        this.p0 = new ArrayList();
        this.C0 = new Rect();
        this.J = fh2Var;
        int i = yl5Var.a;
        this.O = i;
        e93 e93Var = new e93(zn5Var.getContext(), R.drawable.calls_video);
        this.x0 = e93Var;
        e93Var.a(true, false);
        float f = -cn.M(4.0f);
        float M = cn.M(6.0f);
        float M2 = cn.M(6.0f);
        e93Var.i = f;
        e93Var.j = M;
        e93Var.k = M2;
        e93Var.invalidateSelf();
        float O = cn.O(3.4f);
        e93Var.c.setStrokeWidth(O);
        e93Var.d.setStrokeWidth(O * 1.47f);
        this.y0 = zn5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(cn.o());
        textPaint.setTextSize(cn.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(cn.o());
        textPaint2.setTextSize(cn.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = xo6.M0(2131742666, null);
        String M02 = xo6.M0(2131742663, null);
        int M3 = cn.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(xo6.a0("VoipVideoNotAvailable", null, 2131742668, xo6.G(pq7.v1(i).r4.b1.f(), "Participants", new Object[0])), textPaint, cn.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = xo6.M0(2131742664, null);
        um5 um5Var = new um5(this, zn5Var.getContext(), fh2Var, zn5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, yl5Var, M0, textPaint.measureText(M0));
        this.a = um5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        p9d p9dVar = um5Var.d;
        p9dVar.setScalingType(scalingType);
        this.y = zn5Var;
        this.K = yl5Var;
        p9dVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new vm5(this));
        TextureView textureView = um5Var.e;
        if (textureView != null) {
            p9dVar.setBackgroundRenderer(textureView);
            if (!p9dVar.c.S) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        p9dVar.setAlpha(0.0f);
        addView(um5Var);
        xm5 xm5Var = new xm5(this, getContext());
        this.e0 = xm5Var;
        addView(xm5Var);
        p5b p5bVar = new p5b(zn5Var.getContext());
        this.P = p5bVar;
        p5bVar.setTextSize(13);
        p5bVar.setTextColor(or2.p(-1, j38.F3));
        p5bVar.setTypeface(cn.o());
        p5bVar.setFullTextMaxLines(1);
        p5bVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(zn5Var.getContext());
        this.N = frameLayout;
        frameLayout.addView(p5bVar, mgf.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, mgf.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(2.0f));
        paint.setColor(l8c.v0(null, l8c.Zg, false));
        frameLayout.setClipChildren(false);
        yj9 yj9Var = new yj9(zn5Var.getContext());
        this.a0 = yj9Var;
        addView(yj9Var, mgf.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(zn5Var.getContext());
        this.b0 = imageView;
        addView(imageView, mgf.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        imageView.setImageDrawable(zn5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = cn.M(19.0f);
        int p = or2.p(-1, 100);
        l4a h0 = l8c.h0(M4, M4, M4, M4, 0, p, p);
        a01 a01Var = new a01((byte) 4, zn5Var.getContext(), this);
        this.R = a01Var;
        a01Var.setText(xo6.M0(2131742662, null));
        a01Var.setTextSize(1, 15.0f);
        a01Var.setTypeface(cn.o());
        a01Var.setPadding(cn.M(21.0f), 0, cn.M(21.0f), 0);
        a01Var.setTextColor(-1);
        a01Var.setBackground(h0);
        a01Var.setGravity(17);
        a01Var.setOnClickListener(new e95(this, (byte) 2));
        addView(a01Var, mgf.e(-2, 38, 51));
    }

    public static ym5 c(ArrayList arrayList, tj5 tj5Var, fm5 fm5Var, dm5 dm5Var, fm5 fm5Var2, gh2 gh2Var, fh2 fh2Var, yl5 yl5Var) {
        ym5 ym5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                ym5Var = null;
                break;
            }
            if (gh2Var.equals(((ym5) arrayList.get(i)).x)) {
                ym5Var = (ym5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (ym5Var == null) {
            ym5Var = new ym5(tj5Var, fh2Var, yl5Var);
        }
        if (fm5Var != null) {
            ym5Var.setPrimaryView(fm5Var);
        }
        if (dm5Var != null) {
            ym5Var.setSecondaryView(dm5Var);
        }
        if (fm5Var2 != null) {
            ym5Var.setTabletGridView(fm5Var2);
        }
        return ym5Var;
    }

    @Override // do5
    public final void a() {
        invalidate();
        k(true);
        xm5 xm5Var = this.e0;
        if (xm5Var.getVisibility() == 0) {
            xm5Var.a(true);
        }
    }

    public final void b(boolean z) {
        this.S = true;
        this.w = false;
        this.y.e(this);
        if (z) {
            if (this.x.a.self) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                }
            } else if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                gh2 gh2Var = this.x;
                sharedInstance.removeRemoteSink(gh2Var.a, gh2Var.b);
            }
        }
        f();
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f0.cancel();
        }
        this.a.d.e();
    }

    public final void d() {
        if (this.t0 == null) {
            HashMap hashMap = this.J.h;
            gh2 gh2Var = this.x;
            boolean z = gh2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = gh2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
            this.t0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.t0 == null) {
                long F1 = fi7.F1(this.x.a.peer);
                gh2 gh2Var2 = this.x;
                boolean z2 = gh2Var2.a.self;
                ImageReceiver imageReceiver = this.o0;
                if (z2 && gh2Var2.b) {
                    imageReceiver.f0(new dv7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = this.O;
                if (F1 > 0) {
                    TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(F1));
                    xz5 l = xz5.l(i, 1, a2);
                    int c = a2 != null ? le0.c(a2.id) : or2.f(0.2f, -16777216, -1);
                    imageReceiver.c0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{or2.f(0.2f, c, -16777216), or2.f(0.4f, c, -16777216)}), null, a2, 0);
                    return;
                }
                TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-F1));
                xz5 a = xz5.a(1, N0);
                int c2 = N0 != null ? le0.c(N0.id) : or2.f(0.2f, -16777216, -1);
                imageReceiver.c0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{or2.f(0.2f, c2, -16777216), or2.f(0.4f, c2, -16777216)}), null, N0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        zn5 zn5Var = this.y;
        um5 um5Var = this.a;
        if (z) {
            float y = (um5Var.getY() + um5Var.getMeasuredHeight()) - um5Var.R;
            FrameLayout frameLayout = this.N;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.s0;
            boolean z2 = this.h;
            yj9 yj9Var = this.a0;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - zn5Var.n);
                yj9Var.setAlpha(1.0f - zn5Var.n);
            } else if (this.b || this.r) {
                if (!yl5.t5 && !yl5.u5) {
                    measuredHeight = dg9.d(1.0f, zn5Var.d0, cn.M(90.0f) * zn5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                yj9Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - zn5Var.c);
                yj9Var.setAlpha(1.0f - zn5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                yj9Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            p5b p5bVar = this.P;
            if (z3 || this.r) {
                p5bVar.setFullAlpha(zn5Var.c);
            } else {
                p5bVar.setFullAlpha(0.0f);
            }
            yj9Var.setTranslationX(frameLayout.getX());
            yj9Var.setTranslationY(measuredHeight - cn.M(2.0f));
            ImageView imageView = this.b0;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((um5Var.getMeasuredWidth() - (um5Var.S * 2.0f)) - cn.M(32.0f));
                imageView.setTranslationY(measuredHeight - cn.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - zn5Var.c, 1.0f - zn5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.B0 ? 0.0f : cn.M(6.0f) * zn5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            eo5 eo5Var = this.q0;
            if (eo5Var != null) {
                boolean z4 = eo5Var.e;
                float f = this.V;
                if (z4) {
                    if (f != 1.0f) {
                        float f2 = f + 0.053333335f;
                        this.V = f2;
                        if (f2 > 1.0f) {
                            this.V = 1.0f;
                        } else {
                            invalidate();
                        }
                    }
                } else if (f != 0.0f) {
                    float f3 = f - 0.053333335f;
                    this.V = f3;
                    if (f3 < 0.0f) {
                        this.V = 0.0f;
                    } else {
                        invalidate();
                    }
                }
            }
            float f4 = this.V;
            float f5 = (1.0f - zn5Var.n) * (1.0f - zn5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.W;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / cn.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = cn.P;
                rectF.set(um5Var.getX() + um5Var.S, um5Var.getY() + um5Var.R, (um5Var.getX() + um5Var.getMeasuredWidth()) - um5Var.S, (um5Var.getY() + um5Var.getMeasuredHeight()) - um5Var.R);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.s0);
                float f6 = um5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!this.r0 || (view != this.a && view != this.e0)) {
            return super.drawChild(canvas, view, j);
        }
        float max = (Math.max(0.0f, 1.0f - (Math.abs(this.s0) / cn.M(300.0f))) * 0.1f) + 0.9f;
        canvas.save();
        canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        canvas.translate(0.0f, this.s0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        this.a.d.e();
        eo5 eo5Var = this.q0;
        if (eo5Var != null) {
            this.K.k4.add(eo5Var);
            this.q0.b();
            eo5 eo5Var2 = this.q0;
            eo5Var2.c = null;
            eo5Var2.c(false);
        }
        this.q0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        g75 g75Var = new g75((Object) this, (byte) 10);
        m7c m7cVar = this.a.d.c;
        synchronized (m7cVar.c) {
            try {
                c1 c1Var = m7cVar.d;
                if (c1Var != null) {
                    c1Var.post(new fxc(m7cVar, g75Var, (byte) 27));
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public final void g(boolean z, boolean z2) {
        if (this.n != z) {
            this.n = z;
            j(!(this.c == null && this.e == null) && z2);
        }
    }

    public String getName() {
        long F1 = fi7.F1(this.x.a.peer);
        boolean D = km3.D(F1);
        int i = hwc.w0;
        return D ? uwc.r(pq7.v1(k5.a(i).a).a2(Long.valueOf(F1))) : pq7.v1(k5.a(i).a).N0(Long.valueOf(-F1)).title;
    }

    public fm5 getPrimaryView() {
        return this.c;
    }

    public final void h(boolean z, boolean z2) {
        if (this.b != z) {
            this.b = z;
            this.U = true;
            j(z2);
        }
    }

    public final void i(float f, float f2, float f3, float f4, float f5, boolean z) {
        if (this.h0 == f && this.i0 == f2 && this.j0 == f3 && this.k0 == f4 && this.l0 == f5) {
            return;
        }
        this.m0 = z;
        this.h0 = f;
        this.i0 = f2;
        this.j0 = f3;
        this.k0 = f4;
        this.l0 = f5;
        this.a.invalidate();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (!this.T) {
            this.a.invalidate();
        }
        fm5 fm5Var = this.c;
        if (fm5Var != null) {
            fm5Var.invalidate();
            yl5 yl5Var = this.K;
            if (yl5Var.L4 == this.c) {
                yl5Var.b.invalidate();
            }
        }
        dm5 dm5Var = this.d;
        if (dm5Var != null) {
            dm5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:322:0x01ba, code lost:
    
        if (r1 != false) goto L123;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x049c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:231:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c2  */
    /* JADX WARN: Type inference failed for: r4v19, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(boolean z) {
        eo5 eo5Var;
        boolean z2;
        boolean z3;
        gh2 gh2Var;
        gh2 gh2Var2;
        boolean z4;
        String str;
        String str2;
        float f;
        boolean z5;
        boolean z6;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        gh2 gh2Var3;
        boolean z7;
        p9d p9dVar;
        boolean E;
        xm5 xm5Var;
        long F1;
        xz5 a;
        xz5 a2;
        TLRPC.Chat chat;
        boolean z8;
        Drawable y;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        boolean z9;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2;
        ValueAnimator valueAnimator;
        gh2 gh2Var4;
        fm5 fm5Var;
        if (this.S) {
            return;
        }
        if (this.x == null && ((fm5Var = this.c) != null || this.d != null || this.e != null)) {
            if (fm5Var != null) {
                this.x = fm5Var.getParticipant();
            } else {
                fm5 fm5Var2 = this.e;
                if (fm5Var2 != null) {
                    this.x = fm5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z10 = this.w;
        yj9 yj9Var = this.a0;
        fh2 fh2Var = this.J;
        zn5 zn5Var = this.y;
        um5 um5Var = this.a;
        byte b = 1;
        byte b2 = 0;
        if (z10) {
            if (!this.b) {
                boolean z11 = VoIPService.getSharedInstance() == null;
                if (yl5.v5 || (gh2Var4 = this.x) == null || (this.d == null && (!fh2.E(gh2Var4.a, gh2Var4.b, fh2Var) || (!fh2Var.x && this.x != fh2Var.z)))) {
                    z11 = true;
                }
                if (z11 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                    this.w = false;
                    f();
                    boolean z12 = yxa.o() <= 0;
                    if (um5Var.f0 == null && z11) {
                        if (z12) {
                            zn5Var.e(this);
                        }
                        animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new qy((Object) this, (Object) this, z12, (byte) 5)).setDuration(150L).start();
                    } else {
                        if (zn5Var.s) {
                            xn7 xn7Var = this.D0;
                            if (xn7Var != null) {
                                cn.r(xn7Var);
                                this.D0 = null;
                            }
                            xn7 xn7Var2 = new xn7((Object) this, z12, (Object) this, (byte) 24);
                            this.D0 = xn7Var2;
                            cn.g3(xn7Var2);
                        } else {
                            if (z12) {
                                zn5Var.removeView(this);
                            }
                            setVisibility(8);
                        }
                        if (z12) {
                            zn5Var.e(this);
                            e();
                        }
                    }
                    if (this.x.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        gh2 gh2Var5 = this.x;
                        sharedInstance.removeRemoteSink(gh2Var5.a, gh2Var5.b);
                    }
                    invalidate();
                    ValueAnimator valueAnimator2 = this.f0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.removeAllListeners();
                        this.f0.cancel();
                    }
                }
            }
        } else {
            if (VoIPService.getSharedInstance() == null) {
                return;
            }
            fm5 fm5Var3 = this.c;
            if (fm5Var3 != null || this.d != null || this.e != null || this.b) {
                if (fm5Var3 != null) {
                    this.x = fm5Var3.getParticipant();
                } else {
                    dm5 dm5Var = this.d;
                    if (dm5Var != null) {
                        this.x = dm5Var.getVideoParticipant();
                    } else {
                        fm5 fm5Var4 = this.e;
                        if (fm5Var4 != null) {
                            this.x = fm5Var4.getParticipant();
                        }
                    }
                }
                gh2 gh2Var6 = this.x;
                TLRPC.GroupCallParticipant groupCallParticipant = gh2Var6.a;
                boolean z13 = !groupCallParticipant.self ? !((fh2Var.x || gh2Var6 == fh2Var.z) && fh2.E(groupCallParticipant, gh2Var6.b, fh2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    gh2 gh2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(gh2Var7.a, gh2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        gh2 gh2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(gh2Var8.a, gh2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                yl5 yl5Var = this.K;
                if (yl5Var.k4.size() > 0) {
                    eo5Var = (eo5) rl4.n(1, yl5Var.k4);
                    this.q0 = eo5Var;
                } else {
                    eo5Var = new eo5();
                    this.q0 = eo5Var;
                }
                eo5Var.g = this;
                eo5Var.c = yj9Var;
                eo5Var.c(false);
                k(false);
                xn7 xn7Var3 = this.D0;
                if (xn7Var3 != null) {
                    cn.r(xn7Var3);
                    this.D0 = null;
                }
                if (getParent() == null) {
                    zn5Var.addView(this, mgf.e(46, 46, 51));
                    zn5Var.L.add(this);
                    long F12 = fi7.F1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = zn5Var.x;
                    longSparseIntArray.put(F12, longSparseIntArray.get(F12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.U = true;
                this.I = false;
                animate().setListener(null).cancel();
                if (um5Var.f0 != null || this.d == null || this.c != null || um5Var.H == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.I = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new wm5(this, b2)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.b0.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                gh2Var = this.x;
                gh2Var2 = fh2Var.z;
                p5b p5bVar = this.P;
                if (gh2Var != gh2Var2) {
                    if (p5bVar.getVisibility() != 4) {
                        p5bVar.setVisibility(4);
                        yj9Var.setVisibility(4);
                    }
                } else if (p5bVar.getVisibility() != 0) {
                    p5bVar.setVisibility(0);
                    yj9Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.O;
                if (z4) {
                    str = null;
                } else {
                    boolean z14 = yl5.u5 && (!zn5Var.b || (this.d == null && this.c == null));
                    if (!this.b) {
                        dm5 dm5Var2 = this.d;
                        if (dm5Var2 == null || this.c != null || zn5Var.b) {
                            if (!this.h) {
                                if (dm5Var2 == null || this.c != null) {
                                    fm5 fm5Var5 = this.e;
                                    if (fm5Var5 == null || !z14) {
                                        fm5 fm5Var6 = this.c;
                                        if ((fm5Var6 == null || dm5Var2 != null) && this.n) {
                                            if (fm5Var6 != null) {
                                                i = cn.M(80.0f);
                                            }
                                        } else if (fm5Var6 != null) {
                                            f = fm5Var6.a;
                                            z5 = true;
                                            z6 = false;
                                        } else {
                                            i = cn.M(46.0f);
                                        }
                                    } else {
                                        float f2 = fm5Var5.a;
                                        z6 = fm5Var5.b.e.size();
                                        z5 = true;
                                        f = f2;
                                    }
                                    i = -1;
                                    marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                                    if (i != 0 && (marginLayoutParams.height != i || z2 || this.L != z5 || ((z5 && this.M != f) || z6))) {
                                        marginLayoutParams.height = i;
                                        if (z5) {
                                            i = -1;
                                        }
                                        marginLayoutParams.width = i;
                                        this.L = z5;
                                        this.M = f;
                                        this.U = true;
                                        if (z3) {
                                            um5Var.requestLayout();
                                        } else {
                                            um5Var.a();
                                            this.s = true;
                                        }
                                        cn.g3(new rb5(this, (byte) 13));
                                        zn5Var.requestLayout();
                                        invalidate();
                                    }
                                    gh2Var3 = this.x;
                                    if (gh2Var3.a.self || gh2Var3.b || VoIPService.getSharedInstance() == null) {
                                        p9d p9dVar2 = um5Var.d;
                                        p9d p9dVar3 = um5Var.d;
                                        p9dVar2.setMirror(false);
                                        p9dVar3.setRotateTextureWithScreen(true);
                                        p9dVar3.setUseCameraRotation(false);
                                    } else {
                                        p9d p9dVar4 = um5Var.d;
                                        p9d p9dVar5 = um5Var.d;
                                        p9dVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                        p9dVar5.setRotateTextureWithScreen(true);
                                        p9dVar5.setUseCameraRotation(true);
                                    }
                                    z7 = um5Var.a;
                                    p9dVar = um5Var.d;
                                    if (!z7) {
                                        ((WindowManager) um5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                    }
                                    if (this.x.a.self) {
                                        p9dVar.setMaxTextureSize(0);
                                    } else {
                                        p9dVar.setMaxTextureSize(720);
                                    }
                                    gh2 gh2Var9 = this.x;
                                    E = fh2.E(gh2Var9.a, gh2Var9.b, fh2Var);
                                    xm5Var = this.e0;
                                    if (E || !(fh2Var.x || this.x == fh2Var.z)) {
                                        ImageReceiver imageReceiver = xm5Var.a;
                                        le0 le0Var = xm5Var.c;
                                        imageReceiver.d = i2;
                                        F1 = fi7.F1(this.x.a.peer);
                                        if (km3.D(F1)) {
                                            TLRPC.Chat N0 = pq7.v1(k5.a(hwc.w0).a).N0(Long.valueOf(-F1));
                                            le0Var.p(N0);
                                            a = xz5.a(0, N0);
                                            a2 = xz5.a(1, N0);
                                            chat = N0;
                                        } else {
                                            TLRPC.User a22 = pq7.v1(k5.a(i2).a).a2(Long.valueOf(F1));
                                            le0Var.q(a22);
                                            a = xz5.l(i2, 0, a22);
                                            a2 = xz5.l(i2, 1, a22);
                                            chat = a22;
                                        }
                                        TLRPC.Chat chat2 = chat;
                                        xz5 xz5Var = a;
                                        xm5Var.a.c0(xz5Var, null, (a2 != null || (y = wz5.z().y(a2.f)) == null) ? le0Var : y, null, chat2, 0);
                                        xm5Var.b.c0(xz5Var, "50_50_b", new ColorDrawable(l8c.v0(null, l8c.ch, false)), null, chat2, 0);
                                        z8 = false;
                                    } else {
                                        z8 = true;
                                    }
                                    boolean z15 = (z3 || this.d == null || this.b || z8) ? false : true;
                                    if (z8 != this.c0 && !z15) {
                                        this.c0 = z8;
                                        valueAnimator = this.f0;
                                        if (valueAnimator != null) {
                                            valueAnimator.removeAllListeners();
                                            this.f0.cancel();
                                        }
                                        boolean z16 = this.c0;
                                        if (z3) {
                                            this.d0 = z16 ? 0.0f : 1.0f;
                                            xm5Var.setVisibility(z16 ? 8 : 0);
                                            xm5Var.setAlpha(this.d0);
                                            um5Var.invalidate();
                                        } else {
                                            if (!z16 && xm5Var.getVisibility() != 0) {
                                                xm5Var.setVisibility(0);
                                                xm5Var.setAlpha(0.0f);
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, this.c0 ? 0.0f : 1.0f);
                                            this.f0 = ofFloat;
                                            ofFloat.addUpdateListener(new tm5(this, b2));
                                            this.f0.addListener(new wm5(this, b));
                                            this.f0.start();
                                        }
                                        if (this.c0) {
                                            xm5Var.a(false);
                                        }
                                    }
                                    if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().setLocalSink(p9dVar, this.x.b);
                                    }
                                    eo5 eo5Var2 = this.q0;
                                    eo5Var2.h = this.x.a;
                                    eo5Var2.c(z3);
                                    if (xm5Var.getVisibility() == 0) {
                                        xm5Var.a(true);
                                    }
                                    gh2 gh2Var10 = this.x;
                                    boolean z17 = gh2Var10.b;
                                    TLRPC.GroupCallParticipant groupCallParticipant2 = gh2Var10.a;
                                    z9 = z17 ? !((tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused) : !((tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused);
                                    if (this.v0 != z9) {
                                        this.v0 = z9;
                                        p9dVar.animate().alpha(this.v0 ? 0.0f : 1.0f).setDuration(250L).start();
                                        um5Var.invalidate();
                                    }
                                    if (yl5.v5 && this.c0) {
                                        if (!p9dVar.c.S) {
                                            d();
                                        }
                                        if (this.x.a.self) {
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService.getSharedInstance().setLocalSink(p9dVar, this.x.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                            gh2 gh2Var11 = this.x;
                                            str = null;
                                            sharedInstance4.addRemoteSink(gh2Var11.a, gh2Var11.b, p9dVar, null);
                                            VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                            gh2 gh2Var12 = this.x;
                                            sharedInstance5.addRemoteSink(gh2Var12.a, gh2Var12.b, p9dVar, null);
                                        }
                                        str = null;
                                    } else {
                                        if (this.x.a.self) {
                                            str = null;
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                                gh2 gh2Var13 = this.x;
                                                sharedInstance6.removeRemoteSink(gh2Var13.a, gh2Var13.b);
                                                VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                                gh2 gh2Var14 = this.x;
                                                sharedInstance7.removeRemoteSink(gh2Var14.a, gh2Var14.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            str = null;
                                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                        } else {
                                            str = null;
                                        }
                                        if (yl5.v5 && p9dVar.c.S) {
                                            f();
                                            m7c m7cVar = p9dVar.c;
                                            m7cVar.a = false;
                                            m7cVar.S = false;
                                            p9dVar.setAlpha(0.0f);
                                            um5Var.e.setAlpha(0.0f);
                                        }
                                    }
                                    k(true);
                                } else {
                                    i = cn.M(80.0f);
                                }
                                f = 1.0f;
                                z5 = false;
                                z6 = z5;
                                marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                                if (i != 0) {
                                    marginLayoutParams.height = i;
                                    if (z5) {
                                    }
                                    marginLayoutParams.width = i;
                                    this.L = z5;
                                    this.M = f;
                                    this.U = true;
                                    if (z3) {
                                    }
                                    cn.g3(new rb5(this, (byte) 13));
                                    zn5Var.requestLayout();
                                    invalidate();
                                }
                                gh2Var3 = this.x;
                                if (gh2Var3.a.self) {
                                }
                                p9d p9dVar22 = um5Var.d;
                                p9d p9dVar32 = um5Var.d;
                                p9dVar22.setMirror(false);
                                p9dVar32.setRotateTextureWithScreen(true);
                                p9dVar32.setUseCameraRotation(false);
                                z7 = um5Var.a;
                                p9dVar = um5Var.d;
                                if (!z7) {
                                }
                                if (this.x.a.self) {
                                }
                                gh2 gh2Var92 = this.x;
                                E = fh2.E(gh2Var92.a, gh2Var92.b, fh2Var);
                                xm5Var = this.e0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = xm5Var.a;
                                le0 le0Var2 = xm5Var.c;
                                imageReceiver2.d = i2;
                                F1 = fi7.F1(this.x.a.peer);
                                if (km3.D(F1)) {
                                }
                                TLRPC.Chat chat22 = chat;
                                xz5 xz5Var2 = a;
                                xm5Var.a.c0(xz5Var2, null, (a2 != null || (y = wz5.z().y(a2.f)) == null) ? le0Var2 : y, null, chat22, 0);
                                xm5Var.b.c0(xz5Var2, "50_50_b", new ColorDrawable(l8c.v0(null, l8c.ch, false)), null, chat22, 0);
                                z8 = false;
                                if (z3) {
                                }
                                if (z8 != this.c0) {
                                    this.c0 = z8;
                                    valueAnimator = this.f0;
                                    if (valueAnimator != null) {
                                    }
                                    boolean z162 = this.c0;
                                    if (z3) {
                                    }
                                    if (this.c0) {
                                    }
                                }
                                if (this.x.a.self) {
                                    VoIPService.getSharedInstance().setLocalSink(p9dVar, this.x.b);
                                }
                                eo5 eo5Var22 = this.q0;
                                eo5Var22.h = this.x.a;
                                eo5Var22.c(z3);
                                if (xm5Var.getVisibility() == 0) {
                                }
                                gh2 gh2Var102 = this.x;
                                boolean z172 = gh2Var102.b;
                                TLRPC.GroupCallParticipant groupCallParticipant22 = gh2Var102.a;
                                if (z172) {
                                }
                                if (this.v0 != z9) {
                                }
                                if (yl5.v5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (yl5.v5) {
                                    f();
                                    m7c m7cVar2 = p9dVar.c;
                                    m7cVar2.a = false;
                                    m7cVar2.S = false;
                                    p9dVar.setAlpha(0.0f);
                                    um5Var.e.setAlpha(0.0f);
                                }
                                k(true);
                            }
                        }
                        f = 1.0f;
                        i = 0;
                        z5 = false;
                        z6 = z5;
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                        if (i != 0) {
                        }
                        gh2Var3 = this.x;
                        if (gh2Var3.a.self) {
                        }
                        p9d p9dVar222 = um5Var.d;
                        p9d p9dVar322 = um5Var.d;
                        p9dVar222.setMirror(false);
                        p9dVar322.setRotateTextureWithScreen(true);
                        p9dVar322.setUseCameraRotation(false);
                        z7 = um5Var.a;
                        p9dVar = um5Var.d;
                        if (!z7) {
                        }
                        if (this.x.a.self) {
                        }
                        gh2 gh2Var922 = this.x;
                        E = fh2.E(gh2Var922.a, gh2Var922.b, fh2Var);
                        xm5Var = this.e0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = xm5Var.a;
                        le0 le0Var22 = xm5Var.c;
                        imageReceiver22.d = i2;
                        F1 = fi7.F1(this.x.a.peer);
                        if (km3.D(F1)) {
                        }
                        TLRPC.Chat chat222 = chat;
                        xz5 xz5Var22 = a;
                        xm5Var.a.c0(xz5Var22, null, (a2 != null || (y = wz5.z().y(a2.f)) == null) ? le0Var22 : y, null, chat222, 0);
                        xm5Var.b.c0(xz5Var22, "50_50_b", new ColorDrawable(l8c.v0(null, l8c.ch, false)), null, chat222, 0);
                        z8 = false;
                        if (z3) {
                        }
                        if (z8 != this.c0) {
                        }
                        if (this.x.a.self) {
                        }
                        eo5 eo5Var222 = this.q0;
                        eo5Var222.h = this.x.a;
                        eo5Var222.c(z3);
                        if (xm5Var.getVisibility() == 0) {
                        }
                        gh2 gh2Var1022 = this.x;
                        boolean z1722 = gh2Var1022.b;
                        TLRPC.GroupCallParticipant groupCallParticipant222 = gh2Var1022.a;
                        if (z1722) {
                        }
                        if (this.v0 != z9) {
                        }
                        if (yl5.v5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (yl5.v5) {
                        }
                        k(true);
                    }
                    f = 1.0f;
                    z5 = false;
                    z6 = false;
                    i = -1;
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                    if (i != 0) {
                    }
                    gh2Var3 = this.x;
                    if (gh2Var3.a.self) {
                    }
                    p9d p9dVar2222 = um5Var.d;
                    p9d p9dVar3222 = um5Var.d;
                    p9dVar2222.setMirror(false);
                    p9dVar3222.setRotateTextureWithScreen(true);
                    p9dVar3222.setUseCameraRotation(false);
                    z7 = um5Var.a;
                    p9dVar = um5Var.d;
                    if (!z7) {
                    }
                    if (this.x.a.self) {
                    }
                    gh2 gh2Var9222 = this.x;
                    E = fh2.E(gh2Var9222.a, gh2Var9222.b, fh2Var);
                    xm5Var = this.e0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = xm5Var.a;
                    le0 le0Var222 = xm5Var.c;
                    imageReceiver222.d = i2;
                    F1 = fi7.F1(this.x.a.peer);
                    if (km3.D(F1)) {
                    }
                    TLRPC.Chat chat2222 = chat;
                    xz5 xz5Var222 = a;
                    xm5Var.a.c0(xz5Var222, null, (a2 != null || (y = wz5.z().y(a2.f)) == null) ? le0Var222 : y, null, chat2222, 0);
                    xm5Var.b.c0(xz5Var222, "50_50_b", new ColorDrawable(l8c.v0(null, l8c.ch, false)), null, chat2222, 0);
                    z8 = false;
                    if (z3) {
                    }
                    if (z8 != this.c0) {
                    }
                    if (this.x.a.self) {
                    }
                    eo5 eo5Var2222 = this.q0;
                    eo5Var2222.h = this.x.a;
                    eo5Var2222.c(z3);
                    if (xm5Var.getVisibility() == 0) {
                    }
                    gh2 gh2Var10222 = this.x;
                    boolean z17222 = gh2Var10222.b;
                    TLRPC.GroupCallParticipant groupCallParticipant2222 = gh2Var10222.a;
                    if (z17222) {
                    }
                    if (this.v0 != z9) {
                    }
                    if (yl5.v5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (yl5.v5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long F13 = fi7.F1(this.x.a.peer);
                if (km3.D(F13)) {
                    str2 = uwc.r(pq7.v1(k5.a(i2).a).a2(Long.valueOf(F13)));
                } else {
                    TLRPC.Chat N02 = pq7.v1(k5.a(i2).a).N0(Long.valueOf(-F13));
                    str2 = N02 != null ? N02.title : str;
                }
                p5bVar.l(str2, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        gh2Var = this.x;
        gh2Var2 = fh2Var.z;
        p5b p5bVar2 = this.P;
        if (gh2Var != gh2Var2) {
        }
        z4 = this.w;
        int i22 = this.O;
        if (z4) {
        }
        if (this.w) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(boolean z) {
        int v0;
        int i;
        int v02;
        eo5 eo5Var = this.q0;
        if (eo5Var == null) {
            return;
        }
        if (eo5Var.k) {
            v02 = l8c.v0(null, l8c.bh, false);
        } else {
            if (!eo5Var.e) {
                v0 = l8c.v0(null, l8c.Zg, false);
                i = -1;
                if (this.F0 != i) {
                    return;
                }
                ValueAnimator valueAnimator = this.H0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.H0.cancel();
                }
                if (!z) {
                    this.G0 = v0;
                    this.W.setColor(v0);
                    return;
                }
                int i2 = this.E0;
                int i3 = this.G0;
                this.F0 = i;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H0 = ofFloat;
                ofFloat.addUpdateListener(new cm5(this, i2, i, i3, v0, (byte) 1));
                this.H0.addListener(new hz0(this, i, v0, (byte) 2));
                this.H0.start();
                return;
            }
            v02 = l8c.v0(null, l8c.Zg, false);
        }
        i = v02;
        v0 = i;
        if (this.F0 != i) {
        }
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - cn.M(6.0f);
        if ((this.I0 == i || i <= 0) && (this.J0 == measuredWidth || measuredWidth <= 0)) {
            return;
        }
        if (i != 0) {
            this.I0 = i;
        }
        if (measuredWidth != 0) {
            this.J0 = measuredWidth;
        }
        this.P.h(measuredWidth - i, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o0.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o0.J();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0164  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        float size;
        int M;
        fm5 fm5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.N;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.g0;
        boolean z2 = yl5.t5;
        if (z != z2) {
            this.U = true;
            this.g0 = z2;
        }
        int M3 = cn.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        yj9 yj9Var = this.a0;
        p5b p5bVar = this.P;
        if (z3) {
            p5bVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            yj9Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            p5bVar.animate().cancel();
            p5bVar.setScaleX(1.0f);
            p5bVar.setScaleY(1.0f);
            yj9Var.animate().cancel();
            yj9Var.setScaleX(1.0f);
            yj9Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.z0 = 1.0f;
            if (yl5.u5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - cn.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - cn.M(4.0f), TLObject.FLAG_30));
            } else if (yl5.t5) {
                super.onMeasure(j19.g(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - cn.M(92.0f), TLObject.FLAG_30));
            }
        } else if (this.h) {
            this.z0 = 1.0f;
            int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) - (cn.M(14.0f) << 1);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, TLObject.FLAG_30));
        } else if (this.L) {
            this.z0 = 1.0f;
            int i4 = 6;
            if ((!yl5.u5 || this.e == null) && !yl5.t5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - cn.M(344.0f);
            } else if (yl5.u5) {
                M = cn.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (cn.M(14.0f) << 1)) + (yl5.t5 ? -cn.M(90.0f) : 0);
                float f2 = (this.M / i4) * size;
                fm5Var = this.e;
                if (fm5Var == null) {
                    f = fm5Var.getItemHeight() - cn.M(4.0f);
                    M2 = cn.M(4.0f);
                } else {
                    if (yl5.u5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (yl5.t5 ? 3 : 2);
                    }
                    M2 = cn.M(2.0f);
                }
                float f3 = f2 - M2;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                float M4 = this.b0.getVisibility() != 0 ? f3 - cn.M(28.0f) : f3;
                l((int) M4);
                layoutParams2.width = (int) (M4 - (layoutParams2.leftMargin << 1));
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
            }
            size = M;
            float f22 = (this.M / i4) * size;
            fm5Var = this.e;
            if (fm5Var == null) {
            }
            float f32 = f22 - M2;
            FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            if (this.b0.getVisibility() != 0) {
            }
            l((int) M4);
            layoutParams22.width = (int) (M4 - (layoutParams22.leftMargin << 1));
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f32, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
        } else {
            this.z0 = 0.0f;
            super.onMeasure(i, i2);
        }
        int size2 = View.MeasureSpec.getSize(i2) + (View.MeasureSpec.getSize(i) << 16);
        if (this.Q != size2) {
            this.Q = size2;
            this.H.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(120.0f), 0, or2.p(-16777216, j38.E1), Shader.TileMode.CLAMP));
        }
        p5bVar.setPivotX(0.0f);
        p5bVar.setPivotY(p5bVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.q0.a(d);
        xm5 xm5Var = this.e0;
        xm5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        xm5Var.r = f;
        xm5Var.s = (f - xm5Var.n) / 200.0f;
    }

    public void setPrimaryView(fm5 fm5Var) {
        if (this.c != fm5Var) {
            this.c = fm5Var;
            this.U = true;
            j(true);
        }
    }

    public void setSecondaryView(dm5 dm5Var) {
        if (this.d != dm5Var) {
            this.d = dm5Var;
            this.U = true;
            j(true);
        }
    }

    public void setTabletGridView(fm5 fm5Var) {
        if (this.e != fm5Var) {
            this.e = fm5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
