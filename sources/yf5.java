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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yf5 extends FrameLayout implements dh5 {
    public pf7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final te2 G;
    public int G0;
    public final xe5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final kua M;
    public int N;
    public final ny0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final ca9 U;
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
    public final j63 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public ue2 x;
    public ImageView x0;
    public final zg5 y;
    public boolean y0;
    public final Rect z0;

    public yf5(zg5 zg5Var, te2 te2Var, xe5 xe5Var) {
        super(zg5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = te2Var;
        int i = xe5Var.a;
        this.L = i;
        j63 j63Var = new j63(zg5Var.getContext(), R.drawable.calls_video, -1);
        this.u0 = j63Var;
        byte b = 0;
        j63Var.a(true, false);
        float f = -am.M(4.0f);
        float M = am.M(6.0f);
        float M2 = am.M(6.0f);
        j63Var.i = f;
        j63Var.j = M;
        j63Var.k = M2;
        j63Var.invalidateSelf();
        float O = am.O(3.4f);
        j63Var.c.setStrokeWidth(O);
        j63Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = zg5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(am.o());
        textPaint.setTextSize(am.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(am.o());
        textPaint2.setTextSize(am.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = jh6.M0(2131742795, null);
        String M02 = jh6.M0(2131742792, null);
        int M3 = am.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(jh6.a0("VoipVideoNotAvailable", null, 2131742797, jh6.G(li7.s1(i).n4.W0.f(), "Participants", new Object[0])), textPaint, am.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = jh6.M0(2131742793, null);
        uf5 uf5Var = new uf5(this, zg5Var.getContext(), te2Var, zg5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, xe5Var, M0, textPaint.measureText(M0));
        this.a = uf5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        ouc oucVar = uf5Var.d;
        oucVar.setScalingType(scalingType);
        this.y = zg5Var;
        this.H = xe5Var;
        oucVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new vf5(this));
        TextureView textureView = uf5Var.e;
        if (textureView != null) {
            oucVar.setBackgroundRenderer(textureView);
            if (!oucVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        oucVar.setAlpha(0.0f);
        addView(uf5Var);
        xf5 xf5Var = new xf5(this, getContext());
        this.b0 = xf5Var;
        addView(xf5Var);
        kua kuaVar = new kua(zg5Var.getContext());
        this.M = kuaVar;
        kuaVar.setTextSize(13);
        kuaVar.setTextColor(vo2.o(-1, ru7.F3));
        kuaVar.setTypeface(am.o());
        kuaVar.setFullTextMaxLines(1);
        kuaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(zg5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(kuaVar, b1f.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, b1f.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(am.M(2.0f));
        paint.setColor(jwb.x0(null, jwb.fh, false));
        frameLayout.setClipChildren(false);
        ca9 ca9Var = new ca9(zg5Var.getContext());
        this.U = ca9Var;
        addView(ca9Var, b1f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(zg5Var.getContext());
        this.V = imageView;
        addView(imageView, b1f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
        imageView.setImageDrawable(zg5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = am.M(19.0f);
        int o = vo2.o(-1, 100);
        pg0 i0 = jwb.i0(M4, M4, M4, M4, 0, o, o);
        ny0 ny0Var = new ny0((byte) 4, zg5Var.getContext(), this);
        this.O = ny0Var;
        ny0Var.setText(jh6.M0(2131742791, null));
        ny0Var.setTextSize(1, 15.0f);
        ny0Var.setTypeface(am.o());
        ny0Var.setPadding(am.M(21.0f), 0, am.M(21.0f), 0);
        ny0Var.setTextColor(-1);
        ny0Var.setBackground(i0);
        ny0Var.setGravity(17);
        ny0Var.setOnClickListener(new tf5(this, b));
        addView(ny0Var, b1f.e(-2, 38, 51));
    }

    public static yf5 c(ArrayList arrayList, tc5 tc5Var, ef5 ef5Var, cf5 cf5Var, ef5 ef5Var2, ue2 ue2Var, te2 te2Var, xe5 xe5Var) {
        yf5 yf5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                yf5Var = null;
                break;
            }
            if (ue2Var.equals(((yf5) arrayList.get(i)).x)) {
                yf5Var = (yf5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (yf5Var == null) {
            yf5Var = new yf5(tc5Var, te2Var, xe5Var);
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
                ue2 ue2Var = this.x;
                sharedInstance.removeRemoteSink(ue2Var.a, ue2Var.b);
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
            ue2 ue2Var = this.x;
            boolean z = ue2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = ue2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long C1 = ca7.C1(this.x.a.peer);
                ue2 ue2Var2 = this.x;
                boolean z2 = ue2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && ue2Var2.b) {
                    imageReceiver.g0(new xm7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = this.L;
                if (C1 > 0) {
                    TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(C1));
                    vs5 l = vs5.l(i, 1, X1);
                    int c = X1 != null ? zc0.c(X1.id) : vo2.f(0.2f, -16777216, -1);
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{vo2.f(0.2f, c, -16777216), vo2.f(0.4f, c, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-C1));
                vs5 a = vs5.a(1, M0);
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
            ca9 ca9Var = this.U;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - zg5Var.n);
                ca9Var.setAlpha(1.0f - zg5Var.n);
            } else if (this.b || this.r) {
                if (!xe5.q5 && !xe5.r5) {
                    measuredHeight = xz6.B(1.0f, zg5Var.a0, am.M(90.0f) * zg5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                ca9Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - zg5Var.c);
                ca9Var.setAlpha(1.0f - zg5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                ca9Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            kua kuaVar = this.M;
            if (z3 || this.r) {
                kuaVar.setFullAlpha(zg5Var.c);
            } else {
                kuaVar.setFullAlpha(0.0f);
            }
            ca9Var.setTranslationX(frameLayout.getX());
            ca9Var.setTranslationY(measuredHeight - am.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((uf5Var.getMeasuredWidth() - (uf5Var.P * 2.0f)) - am.M(32.0f));
                imageView.setTranslationY(measuredHeight - am.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - zg5Var.c, 1.0f - zg5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.y0 ? 0.0f : am.M(6.0f) * zg5Var.c);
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
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / am.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = am.P;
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
        float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / am.M(300.0f))) * 0.1f) + 0.9f;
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
        kvb kvbVar = this.a.d.c;
        synchronized (kvbVar.c) {
            try {
                d1 d1Var = kvbVar.d;
                if (d1Var != null) {
                    d1Var.post(new hjc(kvbVar, c35Var, (byte) 24));
                }
            } catch (Exception e) {
                lf4.g(e, true);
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
        long C1 = ca7.C1(this.x.a.peer);
        boolean D = fi3.D(C1);
        int i = djc.t0;
        return D ? rjc.r(li7.s1(k5.a(i).a).X1(Long.valueOf(C1))) : li7.s1(k5.a(i).a).M0(Long.valueOf(-C1)).title;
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

    /* JADX WARN: Code restructure failed: missing block: B:324:0x01c3, code lost:
    
        if (r1 != false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0075, code lost:
    
        if (r27.x != r7.z) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x04bf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:260:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(boolean z) {
        float f;
        eh5 eh5Var;
        boolean z2;
        float f2;
        boolean z3;
        boolean z4;
        ue2 ue2Var;
        ue2 ue2Var2;
        boolean z5;
        int M;
        boolean z6;
        int i;
        int size;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ue2 ue2Var3;
        boolean z7;
        ouc oucVar;
        boolean E;
        xf5 xf5Var;
        long C1;
        vs5 a;
        vs5 a2;
        TLRPC.Chat chat;
        boolean z8;
        Drawable y;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        boolean z9;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2;
        ValueAnimator valueAnimator;
        byte b;
        boolean z10;
        ValueAnimator valueAnimator2;
        ue2 ue2Var4;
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
        byte b2 = 5;
        ca9 ca9Var = this.U;
        te2 te2Var = this.G;
        zg5 zg5Var = this.y;
        String str = null;
        uf5 uf5Var = this.a;
        byte b3 = 1;
        if (!z11) {
            f = 1.0f;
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
                ue2 ue2Var5 = this.x;
                TLRPC.GroupCallParticipant groupCallParticipant = ue2Var5.a;
                boolean z12 = !groupCallParticipant.self ? !((te2Var.x || ue2Var5 == te2Var.z) && te2.E(groupCallParticipant, ue2Var5.b, te2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    ue2 ue2Var6 = this.x;
                    if (!sharedInstance.isFullscreen(ue2Var6.a, ue2Var6.b)) {
                        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                        ue2 ue2Var7 = this.x;
                        if (!sharedInstance2.isFullscreen(ue2Var7.a, ue2Var7.b)) {
                        }
                    }
                }
                this.w = true;
                xe5 xe5Var = this.H;
                if (xe5Var.h4.size() > 0) {
                    eh5Var = (eh5) ah4.l(1, xe5Var.h4);
                    this.n0 = eh5Var;
                } else {
                    eh5Var = new eh5();
                    this.n0 = eh5Var;
                }
                eh5Var.g = this;
                eh5Var.c = ca9Var;
                eh5Var.c(false);
                k(false);
                pf7 pf7Var = this.A0;
                if (pf7Var != null) {
                    am.r(pf7Var);
                    this.A0 = null;
                }
                if (getParent() == null) {
                    zg5Var.addView(this, b1f.e(46, 46, 51));
                    zg5Var.I.add(this);
                    long C12 = ca7.C1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = zg5Var.x;
                    z2 = false;
                    longSparseIntArray.put(C12, longSparseIntArray.get(C12, 0) + 1);
                    setVisibility(0);
                } else {
                    z2 = false;
                    if (getVisibility() == 8) {
                        setVisibility(0);
                    }
                }
                this.R = true;
                this.F = z2;
                animate().setListener(null).cancel();
                if (uf5Var.c0 != null || this.d == null || this.c != null) {
                    f2 = 1.0f;
                } else {
                    if (uf5Var.E != 1.0f) {
                        setScaleX(0.5f);
                        setScaleY(0.5f);
                        setAlpha(0.0f);
                        this.F = true;
                        invalidate();
                        animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new wf5(this, (byte) 0)).setDuration(100L).start();
                        invalidate();
                        f2 = 1.0f;
                        d();
                        this.V.setVisibility(!this.x.b ? 0 : 8);
                        z3 = true;
                        z4 = false;
                        ue2Var = this.x;
                        ue2Var2 = te2Var.z;
                        kua kuaVar = this.M;
                        if (ue2Var == ue2Var2) {
                            if (kuaVar.getVisibility() != 4) {
                                kuaVar.setVisibility(4);
                                ca9Var.setVisibility(4);
                            }
                        } else if (kuaVar.getVisibility() != 0) {
                            kuaVar.setVisibility(0);
                            ca9Var.setVisibility(0);
                        }
                        z5 = this.w;
                        int i2 = this.L;
                        if (z5) {
                            boolean z13 = xe5.r5 && (!zg5Var.b || (this.d == null && this.c == null));
                            if (this.b) {
                                i = -1;
                            } else {
                                cf5 cf5Var2 = this.d;
                                if (cf5Var2 == null || this.c != null || zg5Var.b) {
                                    if (this.h) {
                                        i = -1;
                                    } else {
                                        if (cf5Var2 == null || this.c != null) {
                                            ef5 ef5Var5 = this.e;
                                            if (ef5Var5 == null || !z13) {
                                                ef5 ef5Var6 = this.c;
                                                if ((ef5Var6 == null || cf5Var2 != null) && this.n) {
                                                    if (ef5Var6 != null) {
                                                        M = am.M(80.0f);
                                                    }
                                                } else if (ef5Var6 != null) {
                                                    f2 = ef5Var6.a;
                                                    z6 = true;
                                                    i = -1;
                                                    size = 0;
                                                    marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                                                    if (i != 0 && (marginLayoutParams.height != i || z3 || this.I != z6 || ((z6 && this.J != f2) || size != 0))) {
                                                        marginLayoutParams.height = i;
                                                        if (z6) {
                                                            i = -1;
                                                        }
                                                        marginLayoutParams.width = i;
                                                        this.I = z6;
                                                        this.J = f2;
                                                        this.R = true;
                                                        if (z4) {
                                                            uf5Var.requestLayout();
                                                        } else {
                                                            uf5Var.a();
                                                            this.s = true;
                                                        }
                                                        am.f3(new cb5(this, b2));
                                                        zg5Var.requestLayout();
                                                        invalidate();
                                                    }
                                                    ue2Var3 = this.x;
                                                    if (ue2Var3.a.self || ue2Var3.b || VoIPService.getSharedInstance() == null) {
                                                        ouc oucVar2 = uf5Var.d;
                                                        ouc oucVar3 = uf5Var.d;
                                                        oucVar2.setMirror(false);
                                                        oucVar3.setRotateTextureWithScreen(true);
                                                        oucVar3.setUseCameraRotation(false);
                                                    } else {
                                                        ouc oucVar4 = uf5Var.d;
                                                        ouc oucVar5 = uf5Var.d;
                                                        oucVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                                        oucVar5.setRotateTextureWithScreen(true);
                                                        oucVar5.setUseCameraRotation(true);
                                                    }
                                                    z7 = uf5Var.a;
                                                    oucVar = uf5Var.d;
                                                    if (!z7) {
                                                        ((WindowManager) uf5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                                    }
                                                    if (this.x.a.self) {
                                                        oucVar.setMaxTextureSize(720);
                                                    } else {
                                                        oucVar.setMaxTextureSize(0);
                                                    }
                                                    ue2 ue2Var8 = this.x;
                                                    E = te2.E(ue2Var8.a, ue2Var8.b, te2Var);
                                                    xf5Var = this.b0;
                                                    if (E || !(te2Var.x || this.x == te2Var.z)) {
                                                        ImageReceiver imageReceiver = xf5Var.a;
                                                        zc0 zc0Var = xf5Var.c;
                                                        imageReceiver.d = i2;
                                                        C1 = ca7.C1(this.x.a.peer);
                                                        if (fi3.D(C1)) {
                                                            TLRPC.User X1 = li7.s1(k5.a(i2).a).X1(Long.valueOf(C1));
                                                            zc0Var.q(X1);
                                                            a = vs5.l(i2, 0, X1);
                                                            a2 = vs5.l(i2, 1, X1);
                                                            chat = X1;
                                                        } else {
                                                            TLRPC.Chat M0 = li7.s1(k5.a(djc.t0).a).M0(Long.valueOf(-C1));
                                                            zc0Var.p(M0);
                                                            a = vs5.a(0, M0);
                                                            a2 = vs5.a(1, M0);
                                                            chat = M0;
                                                        }
                                                        TLRPC.Chat chat2 = chat;
                                                        vs5 vs5Var = a;
                                                        xf5Var.a.d0(vs5Var, null, (a2 != null || (y = us5.z().y(a2.f)) == null) ? zc0Var : y, null, chat2, 0);
                                                        xf5Var.b.d0(vs5Var, "50_50_b", new ColorDrawable(jwb.x0(null, jwb.ih, false)), null, chat2, 0);
                                                        z8 = false;
                                                    } else {
                                                        z8 = true;
                                                    }
                                                    boolean z14 = (z4 || this.d == null || this.b || z8) ? false : true;
                                                    if (z8 != this.W && !z14) {
                                                        this.W = z8;
                                                        valueAnimator = this.c0;
                                                        if (valueAnimator != null) {
                                                            valueAnimator.removeAllListeners();
                                                            this.c0.cancel();
                                                        }
                                                        boolean z15 = this.W;
                                                        if (z4) {
                                                            this.a0 = z15 ? 0.0f : 1.0f;
                                                            xf5Var.setVisibility(z15 ? 8 : 0);
                                                            xf5Var.setAlpha(this.a0);
                                                            uf5Var.invalidate();
                                                        } else {
                                                            if (z15 || xf5Var.getVisibility() == 0) {
                                                                b = 0;
                                                            } else {
                                                                b = 0;
                                                                xf5Var.setVisibility(0);
                                                                xf5Var.setAlpha(0.0f);
                                                            }
                                                            float f3 = this.a0;
                                                            float f4 = this.W ? 0.0f : 1.0f;
                                                            float[] fArr = new float[2];
                                                            fArr[b] = f3;
                                                            fArr[1] = f4;
                                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                                                            this.c0 = ofFloat;
                                                            ofFloat.addUpdateListener(new sf5(this, b));
                                                            this.c0.addListener(new wf5(this, b3));
                                                            this.c0.start();
                                                        }
                                                        if (this.W) {
                                                            xf5Var.a(false);
                                                        }
                                                    }
                                                    if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                                        VoIPService.getSharedInstance().setLocalSink(oucVar, this.x.b);
                                                    }
                                                    eh5 eh5Var2 = this.n0;
                                                    eh5Var2.h = this.x.a;
                                                    eh5Var2.c(z4);
                                                    if (xf5Var.getVisibility() == 0) {
                                                        xf5Var.a(true);
                                                    }
                                                    ue2 ue2Var9 = this.x;
                                                    boolean z16 = ue2Var9.b;
                                                    TLRPC.GroupCallParticipant groupCallParticipant2 = ue2Var9.a;
                                                    z9 = !z16 ? (tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused : (tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused;
                                                    if (this.s0 != z9) {
                                                        this.s0 = z9;
                                                        oucVar.animate().alpha(this.s0 ? 0.0f : 1.0f).setDuration(250L).start();
                                                        uf5Var.invalidate();
                                                    }
                                                    if (xe5.s5 && this.W) {
                                                        if (!oucVar.c.P) {
                                                            d();
                                                        }
                                                        if (this.x.a.self) {
                                                            if (VoIPService.getSharedInstance() != null) {
                                                                VoIPService.getSharedInstance().setLocalSink(oucVar, this.x.b);
                                                            }
                                                        } else if (VoIPService.getSharedInstance() != null) {
                                                            VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                                                            ue2 ue2Var10 = this.x;
                                                            sharedInstance3.addRemoteSink(ue2Var10.a, ue2Var10.b, oucVar, null);
                                                            VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                                            ue2 ue2Var11 = this.x;
                                                            sharedInstance4.addRemoteSink(ue2Var11.a, ue2Var11.b, oucVar, null);
                                                        }
                                                    } else {
                                                        if (this.x.a.self) {
                                                            if (VoIPService.getSharedInstance() != null) {
                                                                VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                                            }
                                                        } else if (VoIPService.getSharedInstance() != null) {
                                                            VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                                            ue2 ue2Var12 = this.x;
                                                            sharedInstance5.removeRemoteSink(ue2Var12.a, ue2Var12.b);
                                                            VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                                            ue2 ue2Var13 = this.x;
                                                            sharedInstance6.removeRemoteSink(ue2Var13.a, ue2Var13.b);
                                                        }
                                                        if (xe5.s5 && oucVar.c.P) {
                                                            f();
                                                            kvb kvbVar = oucVar.c;
                                                            kvbVar.a = false;
                                                            kvbVar.P = false;
                                                            oucVar.setAlpha(0.0f);
                                                            uf5Var.e.setAlpha(0.0f);
                                                        }
                                                    }
                                                    k(true);
                                                } else {
                                                    M = am.M(46.0f);
                                                }
                                            } else {
                                                float f5 = ef5Var5.a;
                                                size = ef5Var5.b.e.size();
                                                f2 = f5;
                                                z6 = true;
                                                i = -1;
                                                marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                                                if (i != 0) {
                                                    marginLayoutParams.height = i;
                                                    if (z6) {
                                                    }
                                                    marginLayoutParams.width = i;
                                                    this.I = z6;
                                                    this.J = f2;
                                                    this.R = true;
                                                    if (z4) {
                                                    }
                                                    am.f3(new cb5(this, b2));
                                                    zg5Var.requestLayout();
                                                    invalidate();
                                                }
                                                ue2Var3 = this.x;
                                                if (ue2Var3.a.self) {
                                                }
                                                ouc oucVar22 = uf5Var.d;
                                                ouc oucVar32 = uf5Var.d;
                                                oucVar22.setMirror(false);
                                                oucVar32.setRotateTextureWithScreen(true);
                                                oucVar32.setUseCameraRotation(false);
                                                z7 = uf5Var.a;
                                                oucVar = uf5Var.d;
                                                if (!z7) {
                                                }
                                                if (this.x.a.self) {
                                                }
                                                ue2 ue2Var82 = this.x;
                                                E = te2.E(ue2Var82.a, ue2Var82.b, te2Var);
                                                xf5Var = this.b0;
                                                if (E) {
                                                }
                                                ImageReceiver imageReceiver2 = xf5Var.a;
                                                zc0 zc0Var2 = xf5Var.c;
                                                imageReceiver2.d = i2;
                                                C1 = ca7.C1(this.x.a.peer);
                                                if (fi3.D(C1)) {
                                                }
                                                TLRPC.Chat chat22 = chat;
                                                vs5 vs5Var2 = a;
                                                xf5Var.a.d0(vs5Var2, null, (a2 != null || (y = us5.z().y(a2.f)) == null) ? zc0Var2 : y, null, chat22, 0);
                                                xf5Var.b.d0(vs5Var2, "50_50_b", new ColorDrawable(jwb.x0(null, jwb.ih, false)), null, chat22, 0);
                                                z8 = false;
                                                if (z4) {
                                                }
                                                if (z8 != this.W) {
                                                    this.W = z8;
                                                    valueAnimator = this.c0;
                                                    if (valueAnimator != null) {
                                                    }
                                                    boolean z152 = this.W;
                                                    if (z4) {
                                                    }
                                                    if (this.W) {
                                                    }
                                                }
                                                if (this.x.a.self) {
                                                    VoIPService.getSharedInstance().setLocalSink(oucVar, this.x.b);
                                                }
                                                eh5 eh5Var22 = this.n0;
                                                eh5Var22.h = this.x.a;
                                                eh5Var22.c(z4);
                                                if (xf5Var.getVisibility() == 0) {
                                                }
                                                ue2 ue2Var92 = this.x;
                                                boolean z162 = ue2Var92.b;
                                                TLRPC.GroupCallParticipant groupCallParticipant22 = ue2Var92.a;
                                                if (z162) {
                                                }
                                                if (this.s0 != z9) {
                                                }
                                                if (xe5.s5) {
                                                }
                                                if (this.x.a.self) {
                                                }
                                                if (xe5.s5) {
                                                    f();
                                                    kvb kvbVar2 = oucVar.c;
                                                    kvbVar2.a = false;
                                                    kvbVar2.P = false;
                                                    oucVar.setAlpha(0.0f);
                                                    uf5Var.e.setAlpha(0.0f);
                                                }
                                                k(true);
                                            }
                                        } else {
                                            M = am.M(80.0f);
                                        }
                                        i = M;
                                    }
                                    f2 = 1.0f;
                                }
                                f2 = 1.0f;
                                i = 0;
                            }
                            z6 = false;
                            size = 0;
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                            if (i != 0) {
                            }
                            ue2Var3 = this.x;
                            if (ue2Var3.a.self) {
                            }
                            ouc oucVar222 = uf5Var.d;
                            ouc oucVar322 = uf5Var.d;
                            oucVar222.setMirror(false);
                            oucVar322.setRotateTextureWithScreen(true);
                            oucVar322.setUseCameraRotation(false);
                            z7 = uf5Var.a;
                            oucVar = uf5Var.d;
                            if (!z7) {
                            }
                            if (this.x.a.self) {
                            }
                            ue2 ue2Var822 = this.x;
                            E = te2.E(ue2Var822.a, ue2Var822.b, te2Var);
                            xf5Var = this.b0;
                            if (E) {
                            }
                            ImageReceiver imageReceiver22 = xf5Var.a;
                            zc0 zc0Var22 = xf5Var.c;
                            imageReceiver22.d = i2;
                            C1 = ca7.C1(this.x.a.peer);
                            if (fi3.D(C1)) {
                            }
                            TLRPC.Chat chat222 = chat;
                            vs5 vs5Var22 = a;
                            xf5Var.a.d0(vs5Var22, null, (a2 != null || (y = us5.z().y(a2.f)) == null) ? zc0Var22 : y, null, chat222, 0);
                            xf5Var.b.d0(vs5Var22, "50_50_b", new ColorDrawable(jwb.x0(null, jwb.ih, false)), null, chat222, 0);
                            z8 = false;
                            if (z4) {
                            }
                            if (z8 != this.W) {
                            }
                            if (this.x.a.self) {
                            }
                            eh5 eh5Var222 = this.n0;
                            eh5Var222.h = this.x.a;
                            eh5Var222.c(z4);
                            if (xf5Var.getVisibility() == 0) {
                            }
                            ue2 ue2Var922 = this.x;
                            boolean z1622 = ue2Var922.b;
                            TLRPC.GroupCallParticipant groupCallParticipant222 = ue2Var922.a;
                            if (z1622) {
                            }
                            if (this.s0 != z9) {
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
                            long C13 = ca7.C1(this.x.a.peer);
                            if (fi3.D(C13)) {
                                str = rjc.r(li7.s1(k5.a(i2).a).X1(Long.valueOf(C13)));
                            } else {
                                TLRPC.Chat M02 = li7.s1(k5.a(i2).a).M0(Long.valueOf(-C13));
                                if (M02 != null) {
                                    str = M02.title;
                                }
                            }
                            kuaVar.l(str, false);
                            return;
                        }
                        return;
                    }
                    f2 = 1.0f;
                }
                setScaleY(f2);
                setScaleX(f2);
                setAlpha(f2);
                d();
                this.V.setVisibility(!this.x.b ? 0 : 8);
                z3 = true;
                z4 = false;
                ue2Var = this.x;
                ue2Var2 = te2Var.z;
                kua kuaVar2 = this.M;
                if (ue2Var == ue2Var2) {
                }
                z5 = this.w;
                int i22 = this.L;
                if (z5) {
                }
                if (this.w) {
                }
            }
        } else if (this.b) {
            f = 1.0f;
        } else {
            boolean z17 = VoIPService.getSharedInstance() == null;
            if (xe5.s5 || (ue2Var4 = this.x) == null) {
                f = 1.0f;
            } else {
                f = 1.0f;
                if (this.d == null) {
                    if (te2.E(ue2Var4.a, ue2Var4.b, te2Var)) {
                        if (!te2Var.x) {
                        }
                    }
                }
                if (!z17 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                    this.w = false;
                    f();
                    z10 = uma.o() > 0;
                    if (uf5Var.c0 == null || !z17) {
                        if (zg5Var.s) {
                            if (z10) {
                                zg5Var.removeView(this);
                            }
                            setVisibility(8);
                        } else {
                            pf7 pf7Var2 = this.A0;
                            if (pf7Var2 != null) {
                                am.r(pf7Var2);
                                this.A0 = null;
                            }
                            pf7 pf7Var3 = new pf7((Object) this, z10, (Object) this, (byte) 23);
                            this.A0 = pf7Var3;
                            am.f3(pf7Var3);
                        }
                        if (z10) {
                            zg5Var.e(this);
                            e();
                        }
                    } else {
                        if (z10) {
                            zg5Var.e(this);
                        }
                        animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new mx(this, this, z10, b2)).setDuration(150L).start();
                    }
                    if (this.x.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                            ue2 ue2Var14 = this.x;
                            sharedInstance7.removeRemoteSink(ue2Var14.a, ue2Var14.b);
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
            z17 = true;
            if (!z17) {
            }
            this.w = false;
            f();
            if (uma.o() > 0) {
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
        z4 = z;
        f2 = f;
        z3 = false;
        ue2Var = this.x;
        ue2Var2 = te2Var.z;
        kua kuaVar22 = this.M;
        if (ue2Var == ue2Var2) {
        }
        z5 = this.w;
        int i222 = this.L;
        if (z5) {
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
            x02 = jwb.x0(null, jwb.hh, false);
        } else {
            if (!eh5Var.e) {
                x0 = jwb.x0(null, jwb.fh, false);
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
            x02 = jwb.x0(null, jwb.fh, false);
        }
        i = x02;
        x0 = i;
        if (this.C0 != i) {
        }
    }

    public final void l(int i) {
        int measuredWidth = this.y.getMeasuredWidth() - am.M(6.0f);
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
        int M3 = am.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        ca9 ca9Var = this.U;
        kua kuaVar = this.M;
        if (z3) {
            kuaVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            ca9Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            kuaVar.animate().cancel();
            kuaVar.setScaleX(1.0f);
            kuaVar.setScaleY(1.0f);
            ca9Var.animate().cancel();
            ca9Var.setScaleX(1.0f);
            ca9Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.w0 = 1.0f;
            if (xe5.r5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - am.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - am.M(4.0f), TLObject.FLAG_30));
            } else if (xe5.q5) {
                super.onMeasure(zr8.f(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            } else {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - am.M(92.0f), TLObject.FLAG_30));
            }
        } else if (this.h) {
            this.w0 = 1.0f;
            int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2)) - (am.M(14.0f) << 1);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, TLObject.FLAG_30));
        } else if (this.I) {
            this.w0 = 1.0f;
            int i4 = 6;
            if ((!xe5.r5 || this.e == null) && !xe5.q5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - am.M(344.0f);
            } else if (xe5.r5) {
                M = am.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (am.M(14.0f) << 1)) + (xe5.q5 ? -am.M(90.0f) : 0);
                float f2 = (this.J / i4) * size;
                ef5Var = this.e;
                if (ef5Var == null) {
                    f = ef5Var.getItemHeight() - am.M(4.0f);
                    M2 = am.M(4.0f);
                } else {
                    if (xe5.r5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (xe5.q5 ? 3 : 2);
                    }
                    M2 = am.M(2.0f);
                }
                float f3 = f2 - M2;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                float M4 = this.V.getVisibility() != 0 ? f3 - am.M(28.0f) : f3;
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
            this.E.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, am.M(120.0f), 0, vo2.o(-16777216, ru7.E1), Shader.TileMode.CLAMP));
        }
        kuaVar.setPivotX(0.0f);
        kuaVar.setPivotY(kuaVar.getMeasuredHeight() / 2.0f);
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
