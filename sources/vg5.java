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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vg5 extends FrameLayout implements ai5 {
    public pg7 A0;
    public int B0;
    public int C0;
    public int D0;
    public final Paint E;
    public ValueAnimator E0;
    public boolean F;
    public int F0;
    public final ze2 G;
    public int G0;
    public final uf5 H;
    public ValueAnimator H0;
    public boolean I;
    public boolean I0;
    public float J;
    public final FrameLayout K;
    public final int L;
    public final vva M;
    public int N;
    public final ny0 O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public float S;
    public final Paint T;
    public final gb9 U;
    public final ImageView V;
    public boolean W;
    public final rg5 a;
    public float a0;
    public boolean b;
    public final ug5 b0;
    public bg5 c;
    public ValueAnimator c0;
    public zf5 d;
    public boolean d0;
    public bg5 e;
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
    public bi5 n0;
    public boolean o0;
    public float p0;
    public Bitmap q0;
    public boolean r;
    public Paint r0;
    public boolean s;
    public boolean s0;
    public float t0;
    public final x63 u0;
    public final Drawable v0;
    public boolean w;
    public float w0;
    public af2 x;
    public ImageView x0;
    public final wh5 y;
    public boolean y0;
    public final Rect z0;

    public vg5(wh5 wh5Var, ze2 ze2Var, uf5 uf5Var) {
        super(wh5Var.getContext());
        this.E = new Paint(1);
        Paint paint = new Paint(1);
        this.T = paint;
        this.a0 = 1.0f;
        this.l0 = new ImageReceiver(null);
        this.m0 = new ArrayList();
        this.z0 = new Rect();
        this.G = ze2Var;
        int i = uf5Var.a;
        this.L = i;
        x63 x63Var = new x63(wh5Var.getContext(), R.drawable.calls_video, -1);
        this.u0 = x63Var;
        byte b = 0;
        x63Var.a(true, false);
        float f = -bm.M(4.0f);
        float M = bm.M(6.0f);
        float M2 = bm.M(6.0f);
        x63Var.i = f;
        x63Var.j = M;
        x63Var.k = M2;
        x63Var.invalidateSelf();
        float O = bm.O(3.4f);
        x63Var.c.setStrokeWidth(O);
        x63Var.d.setStrokeWidth(O * 1.47f);
        this.v0 = wh5Var.getContext().getResources().getDrawable(R.drawable.screencast_big).mutate();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(bm.o());
        textPaint.setTextSize(bm.M(13.0f));
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setTypeface(bm.o());
        textPaint2.setTextSize(bm.M(15.0f));
        textPaint2.setColor(-1);
        String M0 = hi6.M0(2131742778, null);
        String M02 = hi6.M0(2131742775, null);
        int M3 = bm.M(400.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        StaticLayout staticLayout = new StaticLayout(M02, textPaint, M3, alignment, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout(hi6.a0("VoipVideoNotAvailable", null, 2131742780, hi6.G(lj7.s1(i).n4.V0.f(), "Participants", new Object[0])), textPaint, bm.M(400.0f), alignment, 1.0f, 0.0f, false);
        String M03 = hi6.M0(2131742776, null);
        rg5 rg5Var = new rg5(this, wh5Var.getContext(), ze2Var, wh5Var, textPaint, staticLayout2, textPaint2, M03, textPaint2.measureText(M03), staticLayout, uf5Var, M0, textPaint.measureText(M0));
        this.a = rg5Var;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        pwc pwcVar = rg5Var.d;
        pwcVar.setScalingType(scalingType);
        this.y = wh5Var;
        this.H = uf5Var;
        pwcVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new sg5(this));
        TextureView textureView = rg5Var.e;
        if (textureView != null) {
            pwcVar.setBackgroundRenderer(textureView);
            if (!pwcVar.c.P) {
                textureView.setAlpha(0.0f);
            }
        }
        setClipChildren(false);
        pwcVar.setAlpha(0.0f);
        addView(rg5Var);
        ug5 ug5Var = new ug5(this, getContext());
        this.b0 = ug5Var;
        addView(ug5Var);
        vva vvaVar = new vva(wh5Var.getContext());
        this.M = vvaVar;
        vvaVar.setTextSize(13);
        vvaVar.setTextColor(hp2.o(-1, rv7.F3));
        vvaVar.setTypeface(bm.o());
        vvaVar.setFullTextMaxLines(1);
        vvaVar.setBuildFullLayout(true);
        FrameLayout frameLayout = new FrameLayout(wh5Var.getContext());
        this.K = frameLayout;
        frameLayout.addView(vvaVar, h3f.d(-1, -2.0f, 19, 32.0f, 0.0f, 8.0f, 0.0f));
        addView(frameLayout, h3f.c(32.0f, -1));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setColor(cyb.v0(null, cyb.Zg, false));
        frameLayout.setClipChildren(false);
        gb9 gb9Var = new gb9(wh5Var.getContext());
        this.U = gb9Var;
        addView(gb9Var, h3f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        ImageView imageView = new ImageView(wh5Var.getContext());
        this.V = imageView;
        addView(imageView, h3f.d(24, 24.0f, 0, 4.0f, 6.0f, 4.0f, 0.0f));
        imageView.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        imageView.setImageDrawable(wh5Var.getContext().getDrawable(R.drawable.voicechat_screencast));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        int M4 = bm.M(19.0f);
        int o = hp2.o(-1, 100);
        wv9 g0 = cyb.g0(M4, M4, M4, M4, 0, o, o);
        ny0 ny0Var = new ny0((byte) 4, wh5Var.getContext(), this);
        this.O = ny0Var;
        ny0Var.setText(hi6.M0(2131742774, null));
        ny0Var.setTextSize(1, 15.0f);
        ny0Var.setTypeface(bm.o());
        ny0Var.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
        ny0Var.setTextColor(-1);
        ny0Var.setBackground(g0);
        ny0Var.setGravity(17);
        ny0Var.setOnClickListener(new qg5(this, b));
        addView(ny0Var, h3f.e(-2, 38, 51));
    }

    public static vg5 c(ArrayList arrayList, qd5 qd5Var, bg5 bg5Var, zf5 zf5Var, bg5 bg5Var2, af2 af2Var, ze2 ze2Var, uf5 uf5Var) {
        vg5 vg5Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                vg5Var = null;
                break;
            }
            if (af2Var.equals(((vg5) arrayList.get(i)).x)) {
                vg5Var = (vg5) arrayList.get(i);
                break;
            }
            i++;
        }
        if (vg5Var == null) {
            vg5Var = new vg5(qd5Var, ze2Var, uf5Var);
        }
        if (bg5Var != null) {
            vg5Var.setPrimaryView(bg5Var);
        }
        if (zf5Var != null) {
            vg5Var.setSecondaryView(zf5Var);
        }
        if (bg5Var2 != null) {
            vg5Var.setTabletGridView(bg5Var2);
        }
        return vg5Var;
    }

    @Override // ai5
    public final void a() {
        invalidate();
        k(true);
        ug5 ug5Var = this.b0;
        if (ug5Var.getVisibility() == 0) {
            ug5Var.a(true);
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
                af2 af2Var = this.x;
                sharedInstance.removeRemoteSink(af2Var.a, af2Var.b);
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
            af2 af2Var = this.x;
            boolean z = af2Var.b;
            TLRPC.GroupCallParticipant groupCallParticipant = af2Var.a;
            Bitmap bitmap = (Bitmap) hashMap.get(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
            this.q0 = bitmap;
            this.a.setThumb(bitmap);
            if (this.q0 == null) {
                long C1 = ab7.C1(this.x.a.peer);
                af2 af2Var2 = this.x;
                boolean z2 = af2Var2.a.self;
                ImageReceiver imageReceiver = this.l0;
                if (z2 && af2Var2.b) {
                    imageReceiver.g0(new xn7(false, -14602694, -13935795, -14395293, -14203560));
                    return;
                }
                int i = this.L;
                if (C1 > 0) {
                    TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(C1));
                    st5 l = st5.l(i, 1, X1);
                    int c = X1 != null ? ad0.c(X1.id) : hp2.f(0.2f, -16777216, -1);
                    imageReceiver.d0(l, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{hp2.f(0.2f, c, -16777216), hp2.f(0.4f, c, -16777216)}), null, X1, 0);
                    return;
                }
                TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-C1));
                st5 a = st5.a(1, M0);
                int c2 = M0 != null ? ad0.c(M0.id) : hp2.f(0.2f, -16777216, -1);
                imageReceiver.d0(a, "50_50_b", new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{hp2.f(0.2f, c2, -16777216), hp2.f(0.4f, c2, -16777216)}), null, M0, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.w;
        wh5 wh5Var = this.y;
        rg5 rg5Var = this.a;
        if (z) {
            float y = (rg5Var.getY() + rg5Var.getMeasuredHeight()) - rg5Var.O;
            FrameLayout frameLayout = this.K;
            float measuredHeight = (y - frameLayout.getMeasuredHeight()) + this.p0;
            boolean z2 = this.h;
            gb9 gb9Var = this.U;
            if (z2 || this.f) {
                frameLayout.setAlpha(1.0f - wh5Var.n);
                gb9Var.setAlpha(1.0f - wh5Var.n);
            } else if (this.b || this.r) {
                if (!uf5.q5 && !uf5.r5) {
                    measuredHeight = d37.z(1.0f, wh5Var.a0, bm.M(90.0f) * wh5Var.c, measuredHeight);
                }
                frameLayout.setAlpha(1.0f);
                gb9Var.setAlpha(1.0f);
            } else if (this.d != null) {
                frameLayout.setAlpha(1.0f - wh5Var.c);
                gb9Var.setAlpha(1.0f - wh5Var.c);
            } else {
                frameLayout.setAlpha(1.0f);
                gb9Var.setAlpha(1.0f);
            }
            boolean z3 = this.b;
            vva vvaVar = this.M;
            if (z3 || this.r) {
                vvaVar.setFullAlpha(wh5Var.c);
            } else {
                vvaVar.setFullAlpha(0.0f);
            }
            gb9Var.setTranslationX(frameLayout.getX());
            gb9Var.setTranslationY(measuredHeight - bm.M(2.0f));
            ImageView imageView = this.V;
            if (imageView.getVisibility() == 0) {
                imageView.setTranslationX((rg5Var.getMeasuredWidth() - (rg5Var.P * 2.0f)) - bm.M(32.0f));
                imageView.setTranslationY(measuredHeight - bm.M(2.0f));
                imageView.setAlpha(Math.min(1.0f - wh5Var.c, 1.0f - wh5Var.n));
            }
            frameLayout.setTranslationY(measuredHeight);
            frameLayout.setTranslationX(this.y0 ? 0.0f : bm.M(6.0f) * wh5Var.c);
        }
        super.dispatchDraw(canvas);
        if (this.w) {
            bi5 bi5Var = this.n0;
            if (bi5Var != null) {
                boolean z4 = bi5Var.e;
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
            float f5 = (1.0f - wh5Var.n) * (1.0f - wh5Var.c) * f4;
            if (f4 > 0.0f) {
                int i = (int) (f5 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i);
                float max = (Math.max(0.0f, 1.0f - (Math.abs(this.p0) / bm.M(300.0f))) * 0.1f) + 0.9f;
                canvas.save();
                RectF rectF = bm.P;
                rectF.set(rg5Var.getX() + rg5Var.P, rg5Var.getY() + rg5Var.O, (rg5Var.getX() + rg5Var.getMeasuredWidth()) - rg5Var.P, (rg5Var.getY() + rg5Var.getMeasuredHeight()) - rg5Var.O);
                canvas.scale(max, max, rectF.centerX(), rectF.centerY());
                canvas.translate(0.0f, this.p0);
                float f6 = rg5Var.b;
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
        bi5 bi5Var = this.n0;
        if (bi5Var != null) {
            this.H.h4.add(bi5Var);
            this.n0.b();
            bi5 bi5Var2 = this.n0;
            bi5Var2.c = null;
            bi5Var2.c(false);
        }
        this.n0 = null;
    }

    public final void f() {
        if (this.x == null || this.a.d.getMeasuredHeight() == 0 || this.a.d.getMeasuredWidth() == 0) {
            return;
        }
        z55 z55Var = new z55((Object) this, (byte) 7);
        exb exbVar = this.a.d.c;
        synchronized (exbVar.c) {
            try {
                d1 d1Var = exbVar.d;
                if (d1Var != null) {
                    d1Var.post(new hlc(exbVar, z55Var, (byte) 24));
                }
            } catch (Exception e) {
                bg4.g(e, true);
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
        long C1 = ab7.C1(this.x.a.peer);
        boolean D = si3.D(C1);
        int i = dlc.t0;
        return D ? rlc.r(lj7.s1(k5.a(i).a).X1(Long.valueOf(C1))) : lj7.s1(k5.a(i).a).M0(Long.valueOf(-C1)).title;
    }

    public bg5 getPrimaryView() {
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
        bg5 bg5Var = this.c;
        if (bg5Var != null) {
            bg5Var.invalidate();
            uf5 uf5Var = this.H;
            if (uf5Var.I4 == this.c) {
                uf5Var.b.invalidate();
            }
        }
        zf5 zf5Var = this.d;
        if (zf5Var != null) {
            zf5Var.invalidate();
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
    /* JADX WARN: Removed duplicated region for block: B:129:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x049b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:231:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c2  */
    /* JADX WARN: Type inference failed for: r4v19, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(boolean z) {
        bi5 bi5Var;
        boolean z2;
        boolean z3;
        af2 af2Var;
        af2 af2Var2;
        boolean z4;
        String str;
        String str2;
        float f;
        boolean z5;
        boolean z6;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        af2 af2Var3;
        boolean z7;
        pwc pwcVar;
        boolean E;
        ug5 ug5Var;
        long C1;
        st5 a;
        st5 a2;
        TLRPC.Chat chat;
        boolean z8;
        Drawable y;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        boolean z9;
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo2;
        ValueAnimator valueAnimator;
        af2 af2Var4;
        bg5 bg5Var;
        if (this.P) {
            return;
        }
        if (this.x == null && ((bg5Var = this.c) != null || this.d != null || this.e != null)) {
            if (bg5Var != null) {
                this.x = bg5Var.getParticipant();
            } else {
                bg5 bg5Var2 = this.e;
                if (bg5Var2 != null) {
                    this.x = bg5Var2.getParticipant();
                } else {
                    this.x = this.d.getVideoParticipant();
                }
            }
        }
        boolean z10 = this.w;
        gb9 gb9Var = this.U;
        ze2 ze2Var = this.G;
        wh5 wh5Var = this.y;
        rg5 rg5Var = this.a;
        byte b = 1;
        byte b2 = 0;
        if (z10) {
            if (!this.b) {
                boolean z11 = VoIPService.getSharedInstance() == null;
                if (uf5.s5 || (af2Var4 = this.x) == null || (this.d == null && (!ze2.E(af2Var4.a, af2Var4.b, ze2Var) || (!ze2Var.x && this.x != ze2Var.z)))) {
                    z11 = true;
                }
                if (z11 || (this.c == null && this.d == null && this.e == null && !this.h && !this.f)) {
                    this.w = false;
                    f();
                    boolean z12 = goa.o() <= 0;
                    if (rg5Var.c0 == null && z11) {
                        if (z12) {
                            wh5Var.e(this);
                        }
                        animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new nx((Object) this, (Object) this, z12, (byte) 5)).setDuration(150L).start();
                    } else {
                        if (wh5Var.s) {
                            pg7 pg7Var = this.A0;
                            if (pg7Var != null) {
                                bm.r(pg7Var);
                                this.A0 = null;
                            }
                            pg7 pg7Var2 = new pg7((Object) this, z12, (Object) this, (byte) 23);
                            this.A0 = pg7Var2;
                            bm.f3(pg7Var2);
                        } else {
                            if (z12) {
                                wh5Var.removeView(this);
                            }
                            setVisibility(8);
                        }
                        if (z12) {
                            wh5Var.e(this);
                            e();
                        }
                    }
                    if (this.x.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        af2 af2Var5 = this.x;
                        sharedInstance.removeRemoteSink(af2Var5.a, af2Var5.b);
                    }
                    invalidate();
                    ValueAnimator valueAnimator2 = this.c0;
                    if (valueAnimator2 != null) {
                        valueAnimator2.removeAllListeners();
                        this.c0.cancel();
                    }
                }
            }
        } else {
            if (VoIPService.getSharedInstance() == null) {
                return;
            }
            bg5 bg5Var3 = this.c;
            if (bg5Var3 != null || this.d != null || this.e != null || this.b) {
                if (bg5Var3 != null) {
                    this.x = bg5Var3.getParticipant();
                } else {
                    zf5 zf5Var = this.d;
                    if (zf5Var != null) {
                        this.x = zf5Var.getVideoParticipant();
                    } else {
                        bg5 bg5Var4 = this.e;
                        if (bg5Var4 != null) {
                            this.x = bg5Var4.getParticipant();
                        }
                    }
                }
                af2 af2Var6 = this.x;
                TLRPC.GroupCallParticipant groupCallParticipant = af2Var6.a;
                boolean z13 = !groupCallParticipant.self ? !((ze2Var.x || af2Var6 == ze2Var.z) && ze2.E(groupCallParticipant, af2Var6.b, ze2Var)) : !(VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(this.x.b) == 2);
                if (!this.b) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    af2 af2Var7 = this.x;
                    if (!sharedInstance2.isFullscreen(af2Var7.a, af2Var7.b)) {
                        VoIPService sharedInstance3 = VoIPService.getSharedInstance();
                        af2 af2Var8 = this.x;
                        if (!sharedInstance3.isFullscreen(af2Var8.a, af2Var8.b)) {
                        }
                    }
                }
                this.w = true;
                uf5 uf5Var = this.H;
                if (uf5Var.h4.size() > 0) {
                    bi5Var = (bi5) io4.l(1, uf5Var.h4);
                    this.n0 = bi5Var;
                } else {
                    bi5Var = new bi5();
                    this.n0 = bi5Var;
                }
                bi5Var.g = this;
                bi5Var.c = gb9Var;
                bi5Var.c(false);
                k(false);
                pg7 pg7Var3 = this.A0;
                if (pg7Var3 != null) {
                    bm.r(pg7Var3);
                    this.A0 = null;
                }
                if (getParent() == null) {
                    wh5Var.addView(this, h3f.e(46, 46, 51));
                    wh5Var.I.add(this);
                    long C12 = ab7.C1(this.x.a.peer);
                    LongSparseIntArray longSparseIntArray = wh5Var.x;
                    longSparseIntArray.put(C12, longSparseIntArray.get(C12, 0) + 1);
                    setVisibility(0);
                } else if (getVisibility() == 8) {
                    setVisibility(0);
                }
                this.R = true;
                this.F = false;
                animate().setListener(null).cancel();
                if (rg5Var.c0 != null || this.d == null || this.c != null || rg5Var.E == 1.0f) {
                    setScaleY(1.0f);
                    setScaleX(1.0f);
                    setAlpha(1.0f);
                } else {
                    setScaleX(0.5f);
                    setScaleY(0.5f);
                    setAlpha(0.0f);
                    this.F = true;
                    invalidate();
                    animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new tg5(this, b2)).setDuration(100L).start();
                    invalidate();
                }
                d();
                this.V.setVisibility(this.x.b ? 0 : 8);
                z2 = true;
                z3 = false;
                af2Var = this.x;
                af2Var2 = ze2Var.z;
                vva vvaVar = this.M;
                if (af2Var != af2Var2) {
                    if (vvaVar.getVisibility() != 4) {
                        vvaVar.setVisibility(4);
                        gb9Var.setVisibility(4);
                    }
                } else if (vvaVar.getVisibility() != 0) {
                    vvaVar.setVisibility(0);
                    gb9Var.setVisibility(0);
                }
                z4 = this.w;
                int i2 = this.L;
                if (z4) {
                    str = null;
                } else {
                    boolean z14 = uf5.r5 && (!wh5Var.b || (this.d == null && this.c == null));
                    if (!this.b) {
                        zf5 zf5Var2 = this.d;
                        if (zf5Var2 == null || this.c != null || wh5Var.b) {
                            if (!this.h) {
                                if (zf5Var2 == null || this.c != null) {
                                    bg5 bg5Var5 = this.e;
                                    if (bg5Var5 == null || !z14) {
                                        bg5 bg5Var6 = this.c;
                                        if ((bg5Var6 == null || zf5Var2 != null) && this.n) {
                                            if (bg5Var6 != null) {
                                                i = bm.M(80.0f);
                                            }
                                        } else if (bg5Var6 != null) {
                                            f = bg5Var6.a;
                                            z5 = true;
                                            z6 = false;
                                        } else {
                                            i = bm.M(46.0f);
                                        }
                                    } else {
                                        float f2 = bg5Var5.a;
                                        z6 = bg5Var5.b.e.size();
                                        z5 = true;
                                        f = f2;
                                    }
                                    i = -1;
                                    marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                                    if (i != 0 && (marginLayoutParams.height != i || z2 || this.I != z5 || ((z5 && this.J != f) || z6))) {
                                        marginLayoutParams.height = i;
                                        if (z5) {
                                            i = -1;
                                        }
                                        marginLayoutParams.width = i;
                                        this.I = z5;
                                        this.J = f;
                                        this.R = true;
                                        if (z3) {
                                            rg5Var.requestLayout();
                                        } else {
                                            rg5Var.a();
                                            this.s = true;
                                        }
                                        bm.f3(new wb5(this, (byte) 6));
                                        wh5Var.requestLayout();
                                        invalidate();
                                    }
                                    af2Var3 = this.x;
                                    if (af2Var3.a.self || af2Var3.b || VoIPService.getSharedInstance() == null) {
                                        pwc pwcVar2 = rg5Var.d;
                                        pwc pwcVar3 = rg5Var.d;
                                        pwcVar2.setMirror(false);
                                        pwcVar3.setRotateTextureWithScreen(true);
                                        pwcVar3.setUseCameraRotation(false);
                                    } else {
                                        pwc pwcVar4 = rg5Var.d;
                                        pwc pwcVar5 = rg5Var.d;
                                        pwcVar4.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
                                        pwcVar5.setRotateTextureWithScreen(true);
                                        pwcVar5.setUseCameraRotation(true);
                                    }
                                    z7 = rg5Var.a;
                                    pwcVar = rg5Var.d;
                                    if (!z7) {
                                        ((WindowManager) rg5Var.getContext().getSystemService("window")).getDefaultDisplay();
                                    }
                                    if (this.x.a.self) {
                                        pwcVar.setMaxTextureSize(0);
                                    } else {
                                        pwcVar.setMaxTextureSize(720);
                                    }
                                    af2 af2Var9 = this.x;
                                    E = ze2.E(af2Var9.a, af2Var9.b, ze2Var);
                                    ug5Var = this.b0;
                                    if (E || !(ze2Var.x || this.x == ze2Var.z)) {
                                        ImageReceiver imageReceiver = ug5Var.a;
                                        ad0 ad0Var = ug5Var.c;
                                        imageReceiver.d = i2;
                                        C1 = ab7.C1(this.x.a.peer);
                                        if (si3.D(C1)) {
                                            TLRPC.Chat M0 = lj7.s1(k5.a(dlc.t0).a).M0(Long.valueOf(-C1));
                                            ad0Var.p(M0);
                                            a = st5.a(0, M0);
                                            a2 = st5.a(1, M0);
                                            chat = M0;
                                        } else {
                                            TLRPC.User X1 = lj7.s1(k5.a(i2).a).X1(Long.valueOf(C1));
                                            ad0Var.q(X1);
                                            a = st5.l(i2, 0, X1);
                                            a2 = st5.l(i2, 1, X1);
                                            chat = X1;
                                        }
                                        TLRPC.Chat chat2 = chat;
                                        st5 st5Var = a;
                                        ug5Var.a.d0(st5Var, null, (a2 != null || (y = rt5.z().y(a2.f)) == null) ? ad0Var : y, null, chat2, 0);
                                        ug5Var.b.d0(st5Var, "50_50_b", new ColorDrawable(cyb.v0(null, cyb.ch, false)), null, chat2, 0);
                                        z8 = false;
                                    } else {
                                        z8 = true;
                                    }
                                    boolean z15 = (z3 || this.d == null || this.b || z8) ? false : true;
                                    if (z8 != this.W && !z15) {
                                        this.W = z8;
                                        valueAnimator = this.c0;
                                        if (valueAnimator != null) {
                                            valueAnimator.removeAllListeners();
                                            this.c0.cancel();
                                        }
                                        boolean z16 = this.W;
                                        if (z3) {
                                            this.a0 = z16 ? 0.0f : 1.0f;
                                            ug5Var.setVisibility(z16 ? 8 : 0);
                                            ug5Var.setAlpha(this.a0);
                                            rg5Var.invalidate();
                                        } else {
                                            if (!z16 && ug5Var.getVisibility() != 0) {
                                                ug5Var.setVisibility(0);
                                                ug5Var.setAlpha(0.0f);
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, this.W ? 0.0f : 1.0f);
                                            this.c0 = ofFloat;
                                            ofFloat.addUpdateListener(new pg5(this, b2));
                                            this.c0.addListener(new tg5(this, b));
                                            this.c0.start();
                                        }
                                        if (this.W) {
                                            ug5Var.a(false);
                                        }
                                    }
                                    if (this.x.a.self && VoIPService.getSharedInstance() != null) {
                                        VoIPService.getSharedInstance().setLocalSink(pwcVar, this.x.b);
                                    }
                                    bi5 bi5Var2 = this.n0;
                                    bi5Var2.h = this.x.a;
                                    bi5Var2.c(z3);
                                    if (ug5Var.getVisibility() == 0) {
                                        ug5Var.a(true);
                                    }
                                    af2 af2Var10 = this.x;
                                    boolean z17 = af2Var10.b;
                                    TLRPC.GroupCallParticipant groupCallParticipant2 = af2Var10.a;
                                    z9 = z17 ? !((tL_groupCallParticipantVideo = groupCallParticipant2.video) == null || !tL_groupCallParticipantVideo.paused) : !((tL_groupCallParticipantVideo2 = groupCallParticipant2.presentation) == null || !tL_groupCallParticipantVideo2.paused);
                                    if (this.s0 != z9) {
                                        this.s0 = z9;
                                        pwcVar.animate().alpha(this.s0 ? 0.0f : 1.0f).setDuration(250L).start();
                                        rg5Var.invalidate();
                                    }
                                    if (uf5.s5 && this.W) {
                                        if (!pwcVar.c.P) {
                                            d();
                                        }
                                        if (this.x.a.self) {
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService.getSharedInstance().setLocalSink(pwcVar, this.x.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            VoIPService sharedInstance4 = VoIPService.getSharedInstance();
                                            af2 af2Var11 = this.x;
                                            str = null;
                                            sharedInstance4.addRemoteSink(af2Var11.a, af2Var11.b, pwcVar, null);
                                            VoIPService sharedInstance5 = VoIPService.getSharedInstance();
                                            af2 af2Var12 = this.x;
                                            sharedInstance5.addRemoteSink(af2Var12.a, af2Var12.b, pwcVar, null);
                                        }
                                        str = null;
                                    } else {
                                        if (this.x.a.self) {
                                            str = null;
                                            if (VoIPService.getSharedInstance() != null) {
                                                VoIPService sharedInstance6 = VoIPService.getSharedInstance();
                                                af2 af2Var13 = this.x;
                                                sharedInstance6.removeRemoteSink(af2Var13.a, af2Var13.b);
                                                VoIPService sharedInstance7 = VoIPService.getSharedInstance();
                                                af2 af2Var14 = this.x;
                                                sharedInstance7.removeRemoteSink(af2Var14.a, af2Var14.b);
                                            }
                                        } else if (VoIPService.getSharedInstance() != null) {
                                            str = null;
                                            VoIPService.getSharedInstance().setLocalSink(null, this.x.b);
                                        } else {
                                            str = null;
                                        }
                                        if (uf5.s5 && pwcVar.c.P) {
                                            f();
                                            exb exbVar = pwcVar.c;
                                            exbVar.a = false;
                                            exbVar.P = false;
                                            pwcVar.setAlpha(0.0f);
                                            rg5Var.e.setAlpha(0.0f);
                                        }
                                    }
                                    k(true);
                                } else {
                                    i = bm.M(80.0f);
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
                                    this.I = z5;
                                    this.J = f;
                                    this.R = true;
                                    if (z3) {
                                    }
                                    bm.f3(new wb5(this, (byte) 6));
                                    wh5Var.requestLayout();
                                    invalidate();
                                }
                                af2Var3 = this.x;
                                if (af2Var3.a.self) {
                                }
                                pwc pwcVar22 = rg5Var.d;
                                pwc pwcVar32 = rg5Var.d;
                                pwcVar22.setMirror(false);
                                pwcVar32.setRotateTextureWithScreen(true);
                                pwcVar32.setUseCameraRotation(false);
                                z7 = rg5Var.a;
                                pwcVar = rg5Var.d;
                                if (!z7) {
                                }
                                if (this.x.a.self) {
                                }
                                af2 af2Var92 = this.x;
                                E = ze2.E(af2Var92.a, af2Var92.b, ze2Var);
                                ug5Var = this.b0;
                                if (E) {
                                }
                                ImageReceiver imageReceiver2 = ug5Var.a;
                                ad0 ad0Var2 = ug5Var.c;
                                imageReceiver2.d = i2;
                                C1 = ab7.C1(this.x.a.peer);
                                if (si3.D(C1)) {
                                }
                                TLRPC.Chat chat22 = chat;
                                st5 st5Var2 = a;
                                ug5Var.a.d0(st5Var2, null, (a2 != null || (y = rt5.z().y(a2.f)) == null) ? ad0Var2 : y, null, chat22, 0);
                                ug5Var.b.d0(st5Var2, "50_50_b", new ColorDrawable(cyb.v0(null, cyb.ch, false)), null, chat22, 0);
                                z8 = false;
                                if (z3) {
                                }
                                if (z8 != this.W) {
                                    this.W = z8;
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
                                    VoIPService.getSharedInstance().setLocalSink(pwcVar, this.x.b);
                                }
                                bi5 bi5Var22 = this.n0;
                                bi5Var22.h = this.x.a;
                                bi5Var22.c(z3);
                                if (ug5Var.getVisibility() == 0) {
                                }
                                af2 af2Var102 = this.x;
                                boolean z172 = af2Var102.b;
                                TLRPC.GroupCallParticipant groupCallParticipant22 = af2Var102.a;
                                if (z172) {
                                }
                                if (this.s0 != z9) {
                                }
                                if (uf5.s5) {
                                }
                                if (this.x.a.self) {
                                }
                                if (uf5.s5) {
                                    f();
                                    exb exbVar2 = pwcVar.c;
                                    exbVar2.a = false;
                                    exbVar2.P = false;
                                    pwcVar.setAlpha(0.0f);
                                    rg5Var.e.setAlpha(0.0f);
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
                        af2Var3 = this.x;
                        if (af2Var3.a.self) {
                        }
                        pwc pwcVar222 = rg5Var.d;
                        pwc pwcVar322 = rg5Var.d;
                        pwcVar222.setMirror(false);
                        pwcVar322.setRotateTextureWithScreen(true);
                        pwcVar322.setUseCameraRotation(false);
                        z7 = rg5Var.a;
                        pwcVar = rg5Var.d;
                        if (!z7) {
                        }
                        if (this.x.a.self) {
                        }
                        af2 af2Var922 = this.x;
                        E = ze2.E(af2Var922.a, af2Var922.b, ze2Var);
                        ug5Var = this.b0;
                        if (E) {
                        }
                        ImageReceiver imageReceiver22 = ug5Var.a;
                        ad0 ad0Var22 = ug5Var.c;
                        imageReceiver22.d = i2;
                        C1 = ab7.C1(this.x.a.peer);
                        if (si3.D(C1)) {
                        }
                        TLRPC.Chat chat222 = chat;
                        st5 st5Var22 = a;
                        ug5Var.a.d0(st5Var22, null, (a2 != null || (y = rt5.z().y(a2.f)) == null) ? ad0Var22 : y, null, chat222, 0);
                        ug5Var.b.d0(st5Var22, "50_50_b", new ColorDrawable(cyb.v0(null, cyb.ch, false)), null, chat222, 0);
                        z8 = false;
                        if (z3) {
                        }
                        if (z8 != this.W) {
                        }
                        if (this.x.a.self) {
                        }
                        bi5 bi5Var222 = this.n0;
                        bi5Var222.h = this.x.a;
                        bi5Var222.c(z3);
                        if (ug5Var.getVisibility() == 0) {
                        }
                        af2 af2Var1022 = this.x;
                        boolean z1722 = af2Var1022.b;
                        TLRPC.GroupCallParticipant groupCallParticipant222 = af2Var1022.a;
                        if (z1722) {
                        }
                        if (this.s0 != z9) {
                        }
                        if (uf5.s5) {
                        }
                        if (this.x.a.self) {
                        }
                        if (uf5.s5) {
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
                    af2Var3 = this.x;
                    if (af2Var3.a.self) {
                    }
                    pwc pwcVar2222 = rg5Var.d;
                    pwc pwcVar3222 = rg5Var.d;
                    pwcVar2222.setMirror(false);
                    pwcVar3222.setRotateTextureWithScreen(true);
                    pwcVar3222.setUseCameraRotation(false);
                    z7 = rg5Var.a;
                    pwcVar = rg5Var.d;
                    if (!z7) {
                    }
                    if (this.x.a.self) {
                    }
                    af2 af2Var9222 = this.x;
                    E = ze2.E(af2Var9222.a, af2Var9222.b, ze2Var);
                    ug5Var = this.b0;
                    if (E) {
                    }
                    ImageReceiver imageReceiver222 = ug5Var.a;
                    ad0 ad0Var222 = ug5Var.c;
                    imageReceiver222.d = i2;
                    C1 = ab7.C1(this.x.a.peer);
                    if (si3.D(C1)) {
                    }
                    TLRPC.Chat chat2222 = chat;
                    st5 st5Var222 = a;
                    ug5Var.a.d0(st5Var222, null, (a2 != null || (y = rt5.z().y(a2.f)) == null) ? ad0Var222 : y, null, chat2222, 0);
                    ug5Var.b.d0(st5Var222, "50_50_b", new ColorDrawable(cyb.v0(null, cyb.ch, false)), null, chat2222, 0);
                    z8 = false;
                    if (z3) {
                    }
                    if (z8 != this.W) {
                    }
                    if (this.x.a.self) {
                    }
                    bi5 bi5Var2222 = this.n0;
                    bi5Var2222.h = this.x.a;
                    bi5Var2222.c(z3);
                    if (ug5Var.getVisibility() == 0) {
                    }
                    af2 af2Var10222 = this.x;
                    boolean z17222 = af2Var10222.b;
                    TLRPC.GroupCallParticipant groupCallParticipant2222 = af2Var10222.a;
                    if (z17222) {
                    }
                    if (this.s0 != z9) {
                    }
                    if (uf5.s5) {
                    }
                    if (this.x.a.self) {
                    }
                    if (uf5.s5) {
                    }
                    k(true);
                }
                if (this.w) {
                    return;
                }
                long C13 = ab7.C1(this.x.a.peer);
                if (si3.D(C13)) {
                    str2 = rlc.r(lj7.s1(k5.a(i2).a).X1(Long.valueOf(C13)));
                } else {
                    TLRPC.Chat M02 = lj7.s1(k5.a(i2).a).M0(Long.valueOf(-C13));
                    str2 = M02 != null ? M02.title : str;
                }
                vvaVar.l(str2, false);
                return;
            }
        }
        z3 = z;
        z2 = false;
        af2Var = this.x;
        af2Var2 = ze2Var.z;
        vva vvaVar2 = this.M;
        if (af2Var != af2Var2) {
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
        int v0;
        int i;
        int v02;
        bi5 bi5Var = this.n0;
        if (bi5Var == null) {
            return;
        }
        if (bi5Var.k) {
            v02 = cyb.v0(null, cyb.bh, false);
        } else {
            if (!bi5Var.e) {
                v0 = cyb.v0(null, cyb.Zg, false);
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
                    this.D0 = v0;
                    this.T.setColor(v0);
                    return;
                }
                int i2 = this.B0;
                int i3 = this.D0;
                this.C0 = i;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.E0 = ofFloat;
                ofFloat.addUpdateListener(new yf5(this, i2, i, i3, v0, (byte) 1));
                this.E0.addListener(new ux0(this, i, v0, (byte) 2));
                this.E0.start();
                return;
            }
            v02 = cyb.v0(null, cyb.Zg, false);
        }
        i = v02;
        v0 = i;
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
        bg5 bg5Var;
        float f;
        int M2;
        FrameLayout frameLayout = this.K;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        int i3 = layoutParams.leftMargin;
        boolean z = this.d0;
        boolean z2 = uf5.q5;
        if (z != z2) {
            this.R = true;
            this.d0 = z2;
        }
        int M3 = bm.M(2.0f);
        layoutParams.rightMargin = M3;
        layoutParams.leftMargin = M3;
        boolean z3 = this.s;
        gb9 gb9Var = this.U;
        vva vvaVar = this.M;
        if (z3) {
            vvaVar.animate().scaleX(1.0f).scaleY(1.0f).start();
            gb9Var.animate().scaleX(1.0f).scaleY(1.0f).start();
        } else {
            vvaVar.animate().cancel();
            vvaVar.setScaleX(1.0f);
            vvaVar.setScaleY(1.0f);
            gb9Var.animate().cancel();
            gb9Var.setScaleX(1.0f);
            gb9Var.setScaleY(1.0f);
            frameLayout.animate().cancel();
        }
        this.s = false;
        if (this.b) {
            l(0);
            this.w0 = 1.0f;
            if (uf5.r5) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - bm.M(328.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) - bm.M(4.0f), TLObject.FLAG_30));
            } else if (uf5.q5) {
                super.onMeasure(ct8.f(92.0f, View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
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
            if ((!uf5.r5 || this.e == null) && !uf5.q5) {
                i4 = 2;
            }
            if (this.e != null) {
                M = View.MeasureSpec.getSize(i) - bm.M(344.0f);
            } else if (uf5.r5) {
                M = bm.M(320.0f);
            } else {
                size = (View.MeasureSpec.getSize(i) - (bm.M(14.0f) << 1)) + (uf5.q5 ? -bm.M(90.0f) : 0);
                float f2 = (this.J / i4) * size;
                bg5Var = this.e;
                if (bg5Var == null) {
                    f = bg5Var.getItemHeight() - bm.M(4.0f);
                    M2 = bm.M(4.0f);
                } else {
                    if (uf5.r5) {
                        f = size / 2.0f;
                    } else {
                        f = size / (uf5.q5 ? 3 : 2);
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
            bg5Var = this.e;
            if (bg5Var == null) {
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
            this.E.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(120.0f), 0, hp2.o(-16777216, rv7.E1), Shader.TileMode.CLAMP));
        }
        vvaVar.setPivotX(0.0f);
        vvaVar.setPivotY(vvaVar.getMeasuredHeight() / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r2 < 0.0f) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setAmplitude(double d) {
        this.n0.a(d);
        ug5 ug5Var = this.b0;
        ug5Var.getClass();
        float f = ((float) d) / 80.0f;
        float f2 = f <= 1.0f ? 0.0f : 1.0f;
        f = f2;
        ug5Var.r = f;
        ug5Var.s = (f - ug5Var.n) / 200.0f;
    }

    public void setPrimaryView(bg5 bg5Var) {
        if (this.c != bg5Var) {
            this.c = bg5Var;
            this.R = true;
            j(true);
        }
    }

    public void setSecondaryView(zf5 zf5Var) {
        if (this.d != zf5Var) {
            this.d = zf5Var;
            this.R = true;
            j(true);
        }
    }

    public void setTabletGridView(bg5 bg5Var) {
        if (this.e != bg5Var) {
            this.e = bg5Var;
            j(true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
