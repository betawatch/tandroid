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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yf5 extends FrameLayout implements dh5 {
    public bg7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final ue2 G;
    public int G0;
    public final xe5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final qua M;
    public int N;
    public final ny0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final la9 U;
    public final ImageView V;
    public boolean W;
    public final uf5 a;
    public float a0;
    public boolean b;
    public final xf5 b0;
    public ef5 c;
    public ValueAnimator c0;
    public cf5 d;
    public boolean d0;
    public ef5 e;
    public float e0;
    public boolean f;
    public float f0;
    public float g0;
    public boolean h;
    public float h0;
    public float i0;
    public boolean j0;
    public float k0;
    public final ImageReceiver l0;
    public final ArrayList m0;
    public boolean n;
    public eh5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final l63 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public ve2 x;
    public ImageView x0;
    public final zg5 y;
    public boolean y0;
    public final Rect z0;

    public yf5(zg5 zg5Var, ue2 ue2Var, xe5 xe5Var) {
        super(zg5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = ue2Var;
        int i = xe5Var.a;
        this.L = i;
        l63 l63Var = new l63(zg5Var.getContext(), R.drawable.calls_video, -1);
        this.u0 = l63Var;
        byte b = 0;
        l63Var.a(true, false);
        float f = -bm.M(4.0f);
        float M = bm.M(6.0f);
        float M2 = bm.M(6.0f);
        l63Var.i = f;
        l63Var.j = M;
        l63Var.k = M2;
        l63Var.invalidateSelf();
        float O = bm.O(3.4f);
        l63Var.c.setStrokeWidth(O);
        l63Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = zg5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(bm.o());
        textPaint.setTextSize(bm.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(bm.o());
        textPaint2.setTextSize(bm.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = kh6.M0(2131742809, null);
        String M02 = kh6.M0(2131742806, null);
        int M3 = bm.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(kh6.a0("VoipVideoNotAvailable", null, 2131742811, kh6.G(xi7.s1(i).n4.X0.f(), "Participants", new Object[0])), textPaint, bm.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = kh6.M0(2131742807, null);
        uf5 uf5Var = new uf5(this, zg5Var.getContext(), ue2Var, zg5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, xe5Var, M0, textPaint.measureText(M0));
        this.a = uf5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        xuc xucVar = uf5Var.d;
        xucVar.setScalingType(scalingType);
        this.y = zg5Var;
        this.H = xe5Var;
        xucVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new vf5(this));
        TextureView textureView = uf5Var.e;
        if (textureView != null) {
            xucVar.setBackgroundRenderer(textureView);
            if (!xucVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        xucVar.setAlpha(0.0f);
        addView(uf5Var);
        xf5 xf5Var = new xf5(this, getContext());
        this.b0 = xf5Var;
        addView(xf5Var);
        qua quaVar = new qua(zg5Var.getContext());
        this.M = quaVar;
        quaVar.setTextSize(13);
        quaVar.setTextColor(vo2.o(-1, dv7.F3));
        quaVar.setTypeface(bm.o());
        quaVar.setFullTextMaxLines(1);
        quaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(zg5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(quaVar, k1f.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, k1f.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setColor(nwb.x0(null, nwb.fh, false));
        frameLayout.setClipChildren(false);
        la9 la9Var = new la9(zg5Var.getContext());
        this.U = la9Var;
        addView(la9Var, k1f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(zg5Var.getContext());
        this.V = imageView;
        addView(imageView, k1f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        imageView.setImageDrawable(zg5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = bm.M(19.0f);
        int o = vo2.o(-1, 100);
        pg0 i0 = nwb.i0(M4, M4, M4, M4, 0, o, o);
        ny0 ny0Var = new ny0((byte) 4, zg5Var.getContext(), this);
        this.O = ny0Var;
        ny0Var.setText(kh6.M0(2131742805, null));
        ny0Var.setTextSize(1, 15.0f);
        ny0Var.setTypeface(bm.o());
        ny0Var.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
        ny0Var.setTextColor(-1);
        ny0Var.setBackground(i0);
        ny0Var.setGravity(17);
        ny0Var.setOnClickListener(new tf5(this, b));
        addView(ny0Var, k1f.e(-2, 38, 51));
    }

    public static yf5 c(ArrayList arrayList, tc5 tc5Var, ef5 ef5Var, cf5 cf5Var, ef5 ef5Var2, ve2 ve2Var, ue2 ue2Var, xe5 xe5Var) {
        yf5 yf5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                yf5Var = null;
                break;
            }
            if (ve2Var.equals(((yf5) arrayList.get(i)).x)) {
                yf5Var = (yf5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (yf5Var == null) {
            yf5Var = new yf5(tc5Var, ue2Var, xe5Var);
        }
        if (ef5Var != null) {
            yf5Var.setPrimaryView(ef5Var);
        }
        if (cf5Var != null) {
            yf5Var.setSecondaryView(cf5Var);
        }
        if (ef5Var2 != null) {
            yf5Var.setTabletGridView(ef5Var2);
        }
        return yf5Var;
    }

    @Override // dh5
    public final void a() {
        invalidate();
        k(true);
        xf5 xf5Var = this.b0;
        if (xf5Var.getVisibility() == 0) {
            xf5Var.a(true);
        }
    }

    public final void b(boolean z) {
        this.P = true;
        this.w = false;
        this.y.e(this);
        if (z) {
            if (this.x.a.self) {
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                }
            } else if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                ve2 ve2Var = this.x;
                sharedInstance.removeRemoteSink(ve2Var.a, ve2Var.b);
            }
        }
        f();
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.c0.cancel();
        }
        this.a.d.e();
    }

    public final void d() {
        if (this.q0 == null) {
            HashMap hashMap = this.G.h;
            ve2 ve2Var = this.x;
            boolean z = ve2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = ve2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long C1 = pa7.C1(this.x.a.peer);
                ve2 ve2Var2 = this.x;
                boolean z2 = ve2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && ve2Var2.b) {
                    imageReceiver.g0(new kn7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = this.L;
                if (C1 > 0) {
                    TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(C1));
                    ws5 l = ws5.l(i, 1, X1);
                    int c = X1 != null ? zc0.c(X1.id) : vo2.f(0.2f, -16777216, -1);
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{vo2.f(0.2f, c, -16777216), vo2.f(0.4f, c, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-C1));
                ws5 a = ws5.a(1, M0);
                int c2 = M0 != null ? zc0.c(M0.id) : vo2.f(0.2f, -16777216, -1);
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{vo2.f(0.2f, c2, -16777216), vo2.f(0.4f, c2, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        zg5 zg5Var = this.y;
        uf5 uf5Var = this.a;
        if (z) {
            float y = (uf5Var.getY() + uf5Var.getMeasuredHeight()) - uf5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            la9 la9Var = this.U;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - zg5Var.n);
                la9Var.setAlpha(1.0f - zg5Var.n);
            } else if (this.b || this.r) {
                if (!xe5.q5 && !xe5.r5) {
                    measuredHeight = j07.B(1.0f, zg5Var.a0, bm.M(90.0f) * zg5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                la9Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - zg5Var.c);
                la9Var.setAlpha(1.0f - zg5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                la9Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            qua quaVar = this.M;
            if (z3 || this.r) {
                quaVar.setFullAlpha(zg5Var.c);
            } else {
                quaVar.setFullAlpha(0.0f);
            }
            la9Var.setTranslationX(frameLayout.getX());
            la9Var.setTranslationY(measuredHeight - bm.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((uf5Var.getMeasuredWidth() - (uf5Var.P * 2.0f)) - bm.M(32.0f));
                imageView.setTranslationY(measuredHeight - bm.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - zg5Var.c, 1.0f - zg5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.y0 ? 0.0f : bm.M(6.0f) * zg5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            eh5 eh5Var = this.n0;
            if (eh5Var != null) {
                boolean z4 = eh5Var.e;
                float f = this.S;
                if (z4) {
                    if (f != 1.0f) {
                        float f2 = f + 0.053333335f;
                        this.S = f2;
                        if (f2 > 1.0f) {
                            this.S = 1.0f;
                        } else {
                            invalidate();
                        }
                    }
                } else if (f != 0.0f) {
                    float f3 = f - 0.053333335f;
                    this.S = f3;
                    if (f3 < 0.0f) {
                        this.S = 0.0f;
                    } else {
                        invalidate();
                    }
                }
            }
            float f4 = this.S;
            float f5 = (1.0f - zg5Var.n) * (1.0f - zg5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / bm.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = bm.P;
                rectF.set(uf5Var.getX() + uf5Var.P, uf5Var.getY() + uf5Var.O, (uf5Var.getX() + uf5Var.getMeasuredWidth()) - uf5Var.P, (uf5Var.getY() + uf5Var.getMeasuredHeight()) - uf5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = uf5Var.b;
                canvas.drawRoundRect(rectF, f6, f6, paint);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!this.o0 || (view != this.a && view != this.b0)) {
            return super.drawChild(canvas, view, j);
        }
        float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / bm.M(300.0f))) * 0.1f) + 0.9f;
        canvas.save();
        canvas.scale(max, max, (view.getMeasuredWidth() / 2.0f) + view.getX(), (view.getMeasuredHeight() / 2.0f) + view.getY());
        canvas.translate(0.0f, this.p0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e() {
        this.a.d.e();
        eh5 eh5Var = this.n0;
        if (eh5Var != null) {
            this.H.h4.add(eh5Var);
            this.n0.b();
            eh5 eh5Var2 = this.n0;
            eh5Var2.c = null;
            eh5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        c35 c35Var = new c35((Object) this, (byte) 8);
        ovb ovbVar = this.a.d.c;
        synchronized (ovbVar.c) {
            try {
                d1 d1Var = ovbVar.d;
                if (d1Var != null) {
                    d1Var.post(new rjc(ovbVar, c35Var, (byte) 24));
                }
            } catch (Exception e) {
                mf4.g(e, true);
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
        long C1 = pa7.C1(this.x.a.peer);
        boolean D = gi3.D(C1);
        int i = njc.t0;
        return D ? bkc.r(xi7.s1(k5.a(i).a).X1(Long.valueOf(C1))) : xi7.s1(k5.a(i).a).M0(Long.valueOf(-C1)).title;
    }

    public ef5 getPrimaryView() {
        return this.c;
    }

    public final void h(boolean z, boolean z2) {
        if (this.b != z) {
            this.b = z;
            this.R = true;
            j(z2);
        }
    }

    public final void i(float f, float f2, float f3, float f4, float f5, boolean z) {
        if (this.e0 == f && this.f0 == f2 && this.g0 == f3 && this.h0 == f4 && this.i0 == f5) {
            return;
        }
        this.j0 = z;
        this.e0 = f;
        this.f0 = f2;
        this.g0 = f3;
        this.h0 = f4;
        this.i0 = f5;
        this.a.invalidate();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (!this.Q) {
            this.a.invalidate();
        }
        ef5 ef5Var = this.c;
        if (ef5Var != null) {
            ef5Var.invalidate();
            xe5 xe5Var = this.H;
            if (xe5Var.I4 == this.c) {
                xe5Var.b.invalidate();
            }
        }
        cf5 cf5Var = this.d;
        if (cf5Var != null) {
            cf5Var.invalidate();
            if (this.d.getParent() != null) {
                ((View) this.d.getParent()).invalidate();
            }
        }
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:323:0x01ba, code lost:
    
        if (r1 != false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0074, code lost:
    
        if (r25.x != r6.z) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(boolean z) {
        eh5 eh5Var;
        boolean z2;
        boolean z3;
        ve2 ve2Var;
        ve2 ve2Var2;
        boolean z4;
        int M;
        boolean z5;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ve2 ve2Var3;
        boolean z6;
        xuc xucVar;
        boolean E;
        xf5 xf5Var;
        long C1;
        ws5 a;
        ws5 a2;
        TLRPC.Chat chat;
        boolean z7;
        Drawable y;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        boolean z8;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2;
        ValueAnimator valueAnimator;
        byte b;
        boolean z9;
        boolean z10;
        ValueAnimator valueAnimator2;
        ve2 ve2Var4;
        ef5 ef5Var;
        if (this.P) {
            return;
        }
        if (this.x == null && ((ef5Var = this.c) != null || this.d != null || this.e != null)) {
            if (ef5Var != null) {
                this.x = ef5Var.getParticipant();
            } else {
                ef5 ef5Var2 = this.e;
                if (ef5Var2 != null) {
                    this.x = ef5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z11 = this.w;
        la9 la9Var = this.U;
        ue2 ue2Var = this.G;
        zg5 zg5Var = this.y;
        String str = null;
        float f = 1.0f;
        uf5 uf5Var = this.a;
        byte b2 = 1;
        byte b3 = 0;
        if (z11) {
            if (!this.b) {
                boolean z12 = VoIPService.getSharedInstance() == null;
                if (!xe5.s5 && (ve2Var4 = this.x) != null) {
                    z9 = z12;
                    if (this.d == null) {
                        if (ue2.E(ve2Var4.a, ve2Var4.b, ue2Var)) {
                            z9 = z12;
                            if (!ue2Var.x) {
                                z9 = z12;
                            }
                        }
                    }
                    if (!z9 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                        this.w = false;
                        f();
                        z10 = bna.o() > 0;
                        if (uf5Var.c0 == null || !z9) {
                            if (zg5Var.s) {
                                if (z10) {
                                    zg5Var.removeView(this);
                                }
                                setVisibility(8);
                            } else {
                                bg7 bg7Var = this.A0;
                                if (bg7Var != null) {
                                    bm.r(bg7Var);
                                    this.A0 = null;
                                }
                                bg7 bg7Var2 = new bg7((Object) this, z10, (Object) this, (byte) 23);
                                this.A0 = bg7Var2;
                                bm.f3(bg7Var2);
                            }
                            if (z10) {
                                zg5Var.e(this);
                                e();
                            }
                        } else {
                            if (z10) {
                                zg5Var.e(this);
                            }
                            animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new nx((Object) this, (Object) this, z10, (byte) 5)).setDuration(150L).start();
                        }
                        if (this.x.a.self) {
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService sharedInstance = VoIPService.getSharedInstance();
                                ve2 ve2Var5 = this.x;
                                sharedInstance.removeRemoteSink(ve2Var5.a, ve2Var5.b);
                            }
                        } else if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                        invalidate();
                        valueAnimator2 = this.c0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.removeAllListeners();
                            this.c0.cancel();
                        }
                    }
                }
                z9 = true;
                if (!z9) {
                }
                this.w = false;
                f();
                if (bna.o() > 0) {
                }
                if (uf5Var.c0 == null) {
                }
                if (zg5Var.s) {
                }
                if (z10) {
                }
                if (this.x.a.self) {
                }
                invalidate();
                valueAnimator2 = this.c0;
                if (valueAnimator2 != null) {
                }
            }
        } else {
            if (VoIPService.getSharedInstance() == null) {
                return;
            }
            ef5 ef5Var3 = this.c;
            if (ef5Var3 != null || this.d != null || this.e != null || this.b) {
                if (ef5Var3 != null) {
                    this.x = ef5Var3.getParticipant();
                } else {
                    cf5 cf5Var = this.d;
                    if (cf5Var != null) {
                        this.x = cf5Var.getVideoParticipant();
                    } else {
                        ef5 ef5Var4 = this.e;
                        if (ef5Var4 != null) {
                            this.x = ef5Var4.getParticipant();
                        }
                    }
                }
                ve2 ve2Var6 = this.x;
                TLRPC.GroupCallParticipant groupCallParticipant = ve2Var6.a;
                boolean z13 = !groupCallParticipant.self ? !((ue2Var.x || ve2Var6 == ue2Var.z) && ue2.E(groupCallParticipant, ve2Var6.b, ue2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    ve2 ve2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(ve2Var7.a, ve2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        ve2 ve2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(ve2Var8.a, ve2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                xe5 xe5Var = this.H;
                if (xe5Var.h4.size() > 0) {
                    eh5Var = (eh5) bh4.l(1, xe5Var.h4);
                    this.n0 = eh5Var;
                } else {
                    eh5Var = new eh5();
                    this.n0 = eh5Var;
                }
                eh5Var.g = this;
                eh5Var.c = la9Var;
                eh5Var.c(false);
                k(false);
                bg7 bg7Var3 = this.A0;
                if (bg7Var3 != null) {
                    bm.r(bg7Var3);
                    this.A0 = null;
                }
                if (getParent() == null) {
                    zg5Var.addView(this, k1f.e(46, 46, 51));
                    zg5Var.I.add(this);
                    long C12 = pa7.C1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = zg5Var.x;
                    longSparseIntArray.put(C12, longSparseIntArray.get(C12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.R = true;
                this.F = false;
                animate().setListener(null).cancel();
                if (uf5Var.c0 != null || this.d == null || this.c != null || uf5Var.E == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.F = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new wf5(this, b3)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.V.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                ve2Var = this.x;
                ve2Var2 = ue2Var.z;
                qua quaVar = this.M;
                if (ve2Var != ve2Var2) {
                    if (quaVar.getVisibility() != 4) {
                        quaVar.setVisibility(4);
                        la9Var.setVisibility(4);
                    }
                } else if (quaVar.getVisibility() != 0) {
                    quaVar.setVisibility(0);
                    la9Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.L;
                if (z4) {
                    boolean z14 = xe5.r5 && (!zg5Var.b || (this.d == null && this.c == null));
                    if (this.b) {
                        z5 = false;
                        i = 0;
                    } else {
                        cf5 cf5Var2 = this.d;
                        if (cf5Var2 == null || this.c != null || zg5Var.b) {
                            if (this.h) {
                                z5 = false;
                                i = 0;
                                M = -1;
                                f = 1.0f;
                                marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                                if (M != 0 && (marginLayoutParams.height != M || z2 || this.I != z5 || ((z5 && this.J != f) || i != 0))) {
                                    marginLayoutParams.height = M;
                                    if (z5) {
                                        M = -1;
                                    }
                                    marginLayoutParams.width = M;
                                    this.I = z5;
                                    this.J = f;
                                    this.R = true;
                                    if (z3) {
                                        uf5Var.requestLayout();
                                    } else {
                                        uf5Var.a();
                                        this.s = true;
                                    }
                                    bm.f3(new k75(this, r4));
                                    zg5Var.requestLayout();
                                    invalidate();
                                }
                                ve2Var3 = this.x;
                                if (ve2Var3.a.self || ve2Var3.b || VoIPService.getSharedInstance() == null) {
                                    xuc xucVar2 = uf5Var.d;
                                    xuc xucVar3 = uf5Var.d;
                                    xucVar2.setMirror(false);
                                    xucVar3.setRotateTextureWithScreen(true);
                                    xucVar3.setUseCameraRotation(false);
                                } else {
                                    xuc xucVar4 = uf5Var.d;
                                    xuc xucVar5 = uf5Var.d;
                                    xucVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                    xucVar5.setRotateTextureWithScreen(true);
                                    xucVar5.setUseCameraRotation(true);
                                }
                                z6 = uf5Var.a;
                                xucVar = uf5Var.d;
                                if (!z6) {
                                    ((WindowManager) uf5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                }
                                if (this.x.a.self) {
                                    xucVar.setMaxTextureSize(0);
                                } else {
                                    xucVar.setMaxTextureSize(720);
                                }
                                ve2 ve2Var9 = this.x;
                                E = ue2.E(ve2Var9.a, ve2Var9.b, ue2Var);
                                xf5Var = this.b0;
                                if (E || !(ue2Var.x || this.x == ue2Var.z)) {
                                    ImageReceiver imageReceiver = xf5Var.a;
                                    zc0 zc0Var = xf5Var.c;
                                    imageReceiver.d = i2;
                                    C1 = pa7.C1(this.x.a.peer);
                                    if (gi3.D(C1)) {
                                        TLRPC.Chat M0 = xi7.s1(k5.a(njc.t0).a).M0(Long.valueOf(-C1));
                                        zc0Var.p(M0);
                                        a = ws5.a(0, M0);
                                        a2 = ws5.a(1, M0);
                                        chat = M0;
                                    } else {
                                        TLRPC.User X1 = xi7.s1(k5.a(i2).a).X1(Long.valueOf(C1));
                                        zc0Var.q(X1);
                                        a = ws5.l(i2, 0, X1);
                                        a2 = ws5.l(i2, 1, X1);
                                        chat = X1;
                                    }
                                    TLRPC.Chat chat2 = chat;
                                    ws5 ws5Var = a;
                                    xf5Var.a.d0(ws5Var, null, (a2 != null || (y = vs5.z().y(a2.f)) == null) ? zc0Var : y, null, chat2, 0);
                                    xf5Var.b.d0(ws5Var, "50_50_b", new ColorDrawable(nwb.x0(null, nwb.ih, false)), null, chat2, 0);
                                    z7 = false;
                                } else {
                                    z7 = true;
                                }
                                boolean z15 = (z3 || this.d == null || this.b || z7) ? false : true;
                                if (z7 != this.W && !z15) {
                                    this.W = z7;
                                    valueAnimator = this.c0;
                                    if (valueAnimator != null) {
                                        valueAnimator.removeAllListeners();
                                        this.c0.cancel();
                                    }
                                    boolean z16 = this.W;
                                    if (z3) {
                                        this.a0 = z16 ? 0.0f : 1.0f;
                                        xf5Var.setVisibility(z16 ? (byte) 8 : (byte) 0);
                                        xf5Var.setAlpha(this.a0);
                                        uf5Var.invalidate();
                                    } else {
                                        if (z16 || xf5Var.getVisibility() == 0) {
                                            b = 0;
                                        } else {
                                            b = 0;
                                            xf5Var.setVisibility(0);
                                            xf5Var.setAlpha(0.0f);
                                        }
                                        float f2 = this.a0;
                                        float f3 = this.W ? 0.0f : 1.0f;
                                        float[] fArr = new float[2];
                                        fArr[b] = f2;
                                        fArr[1] = f3;
                                        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                                        this.c0 = ofFloat;
                                        ofFloat.addUpdateListener(new sf5(this, b));
                                        this.c0.addListener(new wf5(this, b2));
                                        this.c0.start();
                                    }
                                    if (this.W) {
                                        xf5Var.a(false);
                                    }
                                }
                                if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                    VoIPService.getSharedInstance().setLocalSink(xucVar, this.x.b);
                                }
                                eh5 eh5Var2 = this.n0;
                                eh5Var2.h = this.x.a;
                                eh5Var2.c(z3);
                                if (xf5Var.getVisibility() == 0) {
                                    xf5Var.a(true);
                                }
                                ve2 ve2Var10 = this.x;
                                boolean z17 = ve2Var10.b;
                                TLRPC.GroupCallParticipant groupCallParticipant2 = ve2Var10.a;
                                z8 = z17 ? !((tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused) : !((tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused);
                                if (this.s0 != z8) {
                                    this.s0 = z8;
                                    xucVar.animate().alpha(this.s0 ? 0.0f : 1.0f).setDuration(250L).start();
                                    uf5Var.invalidate();
                                }
                                if (xe5.s5 && this.W) {
                                    if (!xucVar.c.P) {
                                        d();
                                    }
                                    if (this.x.a.self) {
                                        if (VoIPService.getSharedInstance() != null) {
                                            VoIPService.getSharedInstance().setLocalSink(xucVar, this.x.b);
                                        }
                                    } else if (VoIPService.getSharedInstance() != null) {
                                        VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                        ve2 ve2Var11 = this.x;
                                        str = null;
                                        sharedInstance4.addRemoteSink(ve2Var11.a, ve2Var11.b, xucVar, null);
                                        VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                        ve2 ve2Var12 = this.x;
                                        sharedInstance5.addRemoteSink(ve2Var12.a, ve2Var12.b, xucVar, null);
                                    }
                                    str = null;
                                } else {
                                    if (this.x.a.self) {
                                        str = null;
                                        if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                            ve2 ve2Var13 = this.x;
                                            sharedInstance6.removeRemoteSink(ve2Var13.a, ve2Var13.b);
                                            VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                            ve2 ve2Var14 = this.x;
                                            sharedInstance7.removeRemoteSink(ve2Var14.a, ve2Var14.b);
                                        }
                                    } else if (VoIPService.getSharedInstance() != null) {
                                        str = null;
                                        VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                    } else {
                                        str = null;
                                    }
                                    if (xe5.s5 && xucVar.c.P) {
                                        f();
                                        ovb ovbVar = xucVar.c;
                                        ovbVar.a = false;
                                        ovbVar.P = false;
                                        xucVar.setAlpha(0.0f);
                                        uf5Var.e.setAlpha(0.0f);
                                    }
                                }
                                k(true);
                            } else {
                                if (cf5Var2 == null || this.c != null) {
                                    ef5 ef5Var5 = this.e;
                                    if (ef5Var5 == null || !z14) {
                                        ef5 ef5Var6 = this.c;
                                        if ((ef5Var6 == null || cf5Var2 != null) && this.n) {
                                            if (ef5Var6 != null) {
                                                M = bm.M(80.0f);
                                            }
                                        } else if (ef5Var6 != null) {
                                            f = ef5Var6.a;
                                            z5 = true;
                                            i = 0;
                                        } else {
                                            M = bm.M(46.0f);
                                        }
                                    } else {
                                        float f4 = ef5Var5.a;
                                        i = ef5Var5.b.e.size();
                                        z5 = true;
                                        f = f4;
                                    }
                                } else {
                                    M = bm.M(80.0f);
                                }
                                z5 = false;
                                i = z5 ? 1 : 0;
                                f = 1.0f;
                                marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                                if (M != 0) {
                                    marginLayoutParams.height = M;
                                    if (z5) {
                                    }
                                    marginLayoutParams.width = M;
                                    this.I = z5;
                                    this.J = f;
                                    this.R = true;
                                    if (z3) {
                                    }
                                    bm.f3(new k75(this, r4));
                                    zg5Var.requestLayout();
                                    invalidate();
                                }
                                ve2Var3 = this.x;
                                if (ve2Var3.a.self) {
                                }
                                xuc xucVar22 = uf5Var.d;
                                xuc xucVar32 = uf5Var.d;
                                xucVar22.setMirror(false);
                                xucVar32.setRotateTextureWithScreen(true);
                                xucVar32.setUseCameraRotation(false);
                                z6 = uf5Var.a;
                                xucVar = uf5Var.d;
                                if (!z6) {
                                }
                                if (this.x.a.self) {
                                }
                                ve2 ve2Var92 = this.x;
                                E = ue2.E(ve2Var92.a, ve2Var92.b, ue2Var);
                                xf5Var = this.b0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = xf5Var.a;
                                zc0 zc0Var2 = xf5Var.c;
                                imageReceiver2.d = i2;
                                C1 = pa7.C1(this.x.a.peer);
                                if (gi3.D(C1)) {
                                }
                                TLRPC.Chat chat22 = chat;
                                ws5 ws5Var2 = a;
                                xf5Var.a.d0(ws5Var2, null, (a2 != null || (y = vs5.z().y(a2.f)) == null) ? zc0Var2 : y, null, chat22, 0);
                                xf5Var.b.d0(ws5Var2, "50_50_b", new ColorDrawable(nwb.x0(null, nwb.ih, false)), null, chat22, 0);
                                z7 = false;
                                if (z3) {
                                }
                                if (z7 != this.W) {
                                    this.W = z7;
                                    valueAnimator = this.c0;
                                    if (valueAnimator != null) {
                                    }
                                    boolean z162 = this.W;
                                    if (z3) {
                                    }
                                    if (this.W) {
                                    }
                                }
                                if (this.x.a.self) {
                                    VoIPService.getSharedInstance().setLocalSink(xucVar, this.x.b);
                                }
                                eh5 eh5Var22 = this.n0;
                                eh5Var22.h = this.x.a;
                                eh5Var22.c(z3);
                                if (xf5Var.getVisibility() == 0) {
                                }
                                ve2 ve2Var102 = this.x;
                                boolean z172 = ve2Var102.b;
                                TLRPC.GroupCallParticipant groupCallParticipant22 = ve2Var102.a;
                                if (z172) {
                                }
                                if (this.s0 != z8) {
                                }
                                if (xe5.s5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (xe5.s5) {
                                    f();
                                    ovb ovbVar2 = xucVar.c;
                                    ovbVar2.a = false;
                                    ovbVar2.P = false;
                                    xucVar.setAlpha(0.0f);
                                    uf5Var.e.setAlpha(0.0f);
                                }
                                k(true);
                            }
                        }
                        M = 0;
                        z5 = false;
                        i = z5 ? 1 : 0;
                        f = 1.0f;
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                        if (M != 0) {
                        }
                        ve2Var3 = this.x;
                        if (ve2Var3.a.self) {
                        }
                        xuc xucVar222 = uf5Var.d;
                        xuc xucVar322 = uf5Var.d;
                        xucVar222.setMirror(false);
                        xucVar322.setRotateTextureWithScreen(true);
                        xucVar322.setUseCameraRotation(false);
                        z6 = uf5Var.a;
                        xucVar = uf5Var.d;
                        if (!z6) {
                        }
                        if (this.x.a.self) {
                        }
                        ve2 ve2Var922 = this.x;
                        E = ue2.E(ve2Var922.a, ve2Var922.b, ue2Var);
                        xf5Var = this.b0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = xf5Var.a;
                        zc0 zc0Var22 = xf5Var.c;
                        imageReceiver22.d = i2;
                        C1 = pa7.C1(this.x.a.peer);
                        if (gi3.D(C1)) {
                        }
                        TLRPC.Chat chat222 = chat;
                        ws5 ws5Var22 = a;
                        xf5Var.a.d0(ws5Var22, null, (a2 != null || (y = vs5.z().y(a2.f)) == null) ? zc0Var22 : y, null, chat222, 0);
                        xf5Var.b.d0(ws5Var22, "50_50_b", new ColorDrawable(nwb.x0(null, nwb.ih, false)), null, chat222, 0);
                        z7 = false;
                        if (z3) {
                        }
                        if (z7 != this.W) {
                        }
                        if (this.x.a.self) {
                        }
                        eh5 eh5Var222 = this.n0;
                        eh5Var222.h = this.x.a;
                        eh5Var222.c(z3);
                        if (xf5Var.getVisibility() == 0) {
                        }
                        ve2 ve2Var1022 = this.x;
                        boolean z1722 = ve2Var1022.b;
                        TLRPC.GroupCallParticipant groupCallParticipant222 = ve2Var1022.a;
                        if (z1722) {
                        }
                        if (this.s0 != z8) {
                        }
                        if (xe5.s5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (xe5.s5) {
                        }
                        k(true);
                    }
                    M = -1;
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                    if (M != 0) {
                    }
                    ve2Var3 = this.x;
                    if (ve2Var3.a.self) {
                    }
                    xuc xucVar2222 = uf5Var.d;
                    xuc xucVar3222 = uf5Var.d;
                    xucVar2222.setMirror(false);
                    xucVar3222.setRotateTextureWithScreen(true);
                    xucVar3222.setUseCameraRotation(false);
                    z6 = uf5Var.a;
                    xucVar = uf5Var.d;
                    if (!z6) {
                    }
                    if (this.x.a.self) {
                    }
                    ve2 ve2Var9222 = this.x;
                    E = ue2.E(ve2Var9222.a, ve2Var9222.b, ue2Var);
                    xf5Var = this.b0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = xf5Var.a;
                    zc0 zc0Var222 = xf5Var.c;
                    imageReceiver222.d = i2;
                    C1 = pa7.C1(this.x.a.peer);
                    if (gi3.D(C1)) {
                    }
                    TLRPC.Chat chat2222 = chat;
                    ws5 ws5Var222 = a;
                    xf5Var.a.d0(ws5Var222, null, (a2 != null || (y = vs5.z().y(a2.f)) == null) ? zc0Var222 : y, null, chat2222, 0);
                    xf5Var.b.d0(ws5Var222, "50_50_b", new ColorDrawable(nwb.x0(null, nwb.ih, false)), null, chat2222, 0);
                    z7 = false;
                    if (z3) {
                    }
                    if (z7 != this.W) {
                    }
                    if (this.x.a.self) {
                    }
                    eh5 eh5Var2222 = this.n0;
                    eh5Var2222.h = this.x.a;
                    eh5Var2222.c(z3);
                    if (xf5Var.getVisibility() == 0) {
                    }
                    ve2 ve2Var10222 = this.x;
                    boolean z17222 = ve2Var10222.b;
                    TLRPC.GroupCallParticipant groupCallParticipant2222 = ve2Var10222.a;
                    if (z17222) {
                    }
                    if (this.s0 != z8) {
                    }
                    if (xe5.s5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (xe5.s5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long C13 = pa7.C1(this.x.a.peer);
                if (gi3.D(C13)) {
                    str = bkc.r(xi7.s1(k5.a(i2).a).X1(Long.valueOf(C13)));
                } else {
                    TLRPC.Chat M02 = xi7.s1(k5.a(i2).a).M0(Long.valueOf(-C13));
                    if (M02 != null) {
                        str = M02.title;
                    }
                }
                quaVar.l(str, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        ve2Var = this.x;
        ve2Var2 = ue2Var.z;
        qua quaVar2 = this.M;
        if (ve2Var != ve2Var2) {
        }
        z4 = this.w;
        int i22 = this.L;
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
        int x0;
        int i;
        int x02;
        eh5 eh5Var = this.n0;
        if (eh5Var == null) {
            return;
        }
        if (eh5Var.k) {
            x02 = nwb.x0(null, nwb.hh, false);
        } else {
            if (!eh5Var.e) {
                x0 = nwb.x0(null, nwb.fh, false);
                i = -1;
                if (this.C0 != i) {
                    return;
                }
                ValueAnimator valueAnimator = this.E0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.E0.cancel();
                }
                if (!z) {
                    this.D0 = x0;
                    this.T.setColor(x0);
                    return;
                }
                int i2 = this.B0;
                int i3 = this.D0;
                this.C0 = i;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.E0 = ofFloat;
                ofFloat.addUpdateListener(new bf5(this, i2, i, i3, x0, (byte) 1));
                this.E0.addListener(new ux0(this, i, x0, (byte) 2));
                this.E0.start();
                return;
            }
            x02 = nwb.x0(null, nwb.fh, false);
        }
        i = x02;
        x0 = i;
        if (this.C0 != i) {
        }
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - bm.M(6.0f);
        if ((this.F0 == i || i <= 0) && (this.G0 == measuredWidth || measuredWidth <= 0)) {
            return;
        }
        if (i != 0) {
            this.F0 = i;
        }
        if (measuredWidth != 0) {
            this.G0 = measuredWidth;
        }
        this.M.h(measuredWidth - i, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.l0.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.l0.K();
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
        ef5 ef5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.K;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.d0;
        boolean z2 = xe5.q5;
        if (z != z2) {
            this.R = true;
            this.d0 = z2;
        }
        int M3 = bm.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        la9 la9Var = this.U;
        qua quaVar = this.M;
        if (z3) {
            quaVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            la9Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            quaVar.animate().cancel();
            quaVar.setScaleX(1.0f);
            quaVar.setScaleY(1.0f);
            la9Var.animate().cancel();
            la9Var.setScaleX(1.0f);
            la9Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.w0 = 1.0f;
            if (xe5.r5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - bm.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - bm.M(4.0f), TLObject.FLAG_30));
            } else if (xe5.q5) {
                super.onMeasure(js8.f(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - bm.M(92.0f), TLObject.FLAG_30));
            }
        } else if (this.h) {
            this.w0 = 1.0f;
            int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) - (bm.M(14.0f) << 1);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, TLObject.FLAG_30));
        } else if (this.I) {
            this.w0 = 1.0f;
            int i4 = 6;
            if ((!xe5.r5 || this.e == null) && !xe5.q5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - bm.M(344.0f);
            } else if (xe5.r5) {
                M = bm.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (bm.M(14.0f) << 1)) + (xe5.q5 ? -bm.M(90.0f) : 0);
                float f2 = (this.J / i4) * size;
                ef5Var = this.e;
                if (ef5Var == null) {
                    f = ef5Var.getItemHeight() - bm.M(4.0f);
                    M2 = bm.M(4.0f);
                } else {
                    if (xe5.r5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (xe5.q5 ? 3 : 2);
                    }
                    M2 = bm.M(2.0f);
                }
                float f3 = f2 - M2;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                float M4 = this.V.getVisibility() != 0 ? f3 - bm.M(28.0f) : f3;
                l((int) M4);
                layoutParams2.width = (int) (M4 - (layoutParams2.leftMargin << 1));
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
            }
            size = M;
            float f22 = (this.J / i4) * size;
            ef5Var = this.e;
            if (ef5Var == null) {
            }
            float f32 = f22 - M2;
            FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            if (this.V.getVisibility() != 0) {
            }
            l((int) M4);
            layoutParams22.width = (int) (M4 - (layoutParams22.leftMargin << 1));
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f32, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30));
        } else {
            this.w0 = 0.0f;
            super.onMeasure(i, i2);
        }
        int size2 = View.MeasureSpec.getSize(i2) + (View.MeasureSpec.getSize(i) << 16);
        if (this.N != size2) {
            this.N = size2;
            this.E.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(120.0f), 0, vo2.o(-16777216, dv7.E1), Shader.TileMode.CLAMP));
        }
        quaVar.setPivotX(0.0f);
        quaVar.setPivotY(quaVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.n0.a(d);
        xf5 xf5Var = this.b0;
        xf5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        xf5Var.r = f;
        xf5Var.s = (f - xf5Var.n) / 200.0f;
    }

    public void setPrimaryView(ef5 ef5Var) {
        if (this.c != ef5Var) {
            this.c = ef5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(cf5 cf5Var) {
        if (this.d != cf5Var) {
            this.d = cf5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(ef5 ef5Var) {
        if (this.e != ef5Var) {
            this.e = ef5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
