// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public abstract class yc1 extends pc1 {
    public static final int[] Q1 = {21600, 43200, 86400, 172800};
    public nqb A1;
    public qic B1;
    public qic C1;
    public wc1 D1;
    public float E1;
    public float F1;
    public final tm G1;
    public final tm H1;
    public final tm I1;
    public final tm J1;
    public boolean K1;
    public boolean L1;
    public boolean M1;
    public boolean N1;
    public boolean O1;
    public final uc1 P1;
    public final ImageView S0;
    public final ImageView T0;
    public final oc1 U0;
    public cy5 V0;
    public boolean W0;
    public int X0;
    public Drawable Y0;
    public boolean Z0;
    public final xc1 a1;
    public final tn b1;
    public float c1;
    public float d1;
    public long e1;
    public final Paint f1;
    public final Paint g1;
    public final dl0 h1;
    public final dl0 i1;
    public final Drawable j1;
    public float k1;
    public final tm l1;
    private final Path m1;
    private final Path n1;
    public final Paint o1;
    public final Paint p1;
    public final Paint q1;
    public final Paint r1;
    public final tm s1;
    public final RectF t1;
    public final RectF u1;
    public final RectF v1;
    private final Path w1;
    public nqb x1;
    private Path y1;
    public Paint z1;

    public yc1(Activity activity, FrameLayout frameLayout, psa psaVar, FrameLayout frameLayout2, w73 w73Var, qm0 qm0Var) {
        super(activity, frameLayout, psaVar, frameLayout2, w73Var, qm0Var);
        this.W0 = true;
        byte b = 0;
        this.X0 = 0;
        ehb ehbVar = (ehb) this;
        this.a1 = new xc1(ehbVar, ehbVar);
        tn tnVar = new tn(false, true, true);
        this.b1 = tnVar;
        j63 j63Var = j63.f;
        tnVar.n(0.16f, 50L, j63Var);
        tnVar.w(ol.M(15.0f));
        tnVar.x(ol.o());
        tnVar.t("0:00.0", true, true);
        tnVar.u(-1);
        Paint paint = new Paint(1);
        this.f1 = paint;
        Paint paint2 = new Paint(1);
        this.g1 = paint2;
        dl0 dl0Var = new dl0(11, 360928);
        this.h1 = dl0Var;
        dl0 dl0Var2 = new dl0(12, 360928);
        this.i1 = dl0Var2;
        paint.setColor(-1);
        paint2.setColor(-15033089);
        dl0Var.a = ol.M(47.0f);
        dl0Var.b = ol.M(55.0f);
        dl0Var.b();
        dl0Var2.a = ol.M(47.0f);
        dl0Var2.b = ol.M(55.0f);
        dl0Var2.b();
        this.j1 = getContext().getResources().getDrawable(R.drawable.input_video_pressed).mutate();
        this.l1 = new tm(new uc1(ehbVar, b), 200L, j63Var, 0);
        this.m1 = new Path();
        this.n1 = new Path();
        this.o1 = new Paint(1);
        this.p1 = new Paint(1);
        this.q1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.r1 = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        uc1 uc1Var = new uc1(ehbVar, b);
        j63 j63Var2 = j63.h;
        this.s1 = new tm(uc1Var, 350L, j63Var2);
        this.t1 = new RectF();
        this.u1 = new RectF();
        this.v1 = new RectF();
        this.w1 = new Path();
        this.G1 = new tm(this, 0L, 350L, j63Var2);
        this.H1 = new tm(new uc1(ehbVar, b), 420L, j63Var2, 0);
        this.I1 = new tm(this, 0L, 350L, j63Var2);
        this.J1 = new tm(new uc1(ehbVar, b), 350L, j63Var2, 0);
        this.P1 = new uc1(ehbVar, (byte) 1);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        imageView.setImageResource(R.drawable.input_video_story);
        imageView.setBackground(xtb.f0(1090519039, 1, ol.M(18.0f)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(pf6.M0(2131754731, null));
        addView(imageView, tye.d(44, 44.0f, 85, 0.0f, 0.0f, 11.0f, 6.0f));
        imageView.setOnClickListener(new r91(ehbVar, (byte) 5));
        ImageView imageView2 = new ImageView(activity);
        this.T0 = imageView2;
        oc1 oc1Var = new oc1(5);
        this.U0 = oc1Var;
        imageView2.setImageDrawable(oc1Var);
        imageView2.setBackground(xtb.f0(1090519039, 1, ol.M(18.0f)));
        imageView2.setScaleType(scaleType);
        imageView2.setContentDescription(pf6.M0(2131744230, null));
        A(86400, false);
        addView(imageView2, tye.d(44, 44.0f, 85, 0.0f, 0.0f, 51.0f, 6.0f));
        imageView2.setOnClickListener(new c0(ehbVar, frameLayout, w73Var, (byte) 13));
    }

    public final void A(int i, boolean z) {
        int i2 = 0;
        while (true) {
            if (i2 >= 4) {
                i2 = 2;
                break;
            } else if (Q1[i2] == i) {
                break;
            } else {
                i2++;
            }
        }
        if (this.X0 == i2) {
            return;
        }
        this.X0 = i2;
        this.U0.f(i / 3600, false, z);
    }

    public final void B() {
        if (this.Z0) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
            String M0 = pf6.M0(2131744138, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = pf6.M0(2131744139, null);
            alertDialog$Builder.j(pf6.M0(2131746035, null), new ah0(this, (byte) 28));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().c(-1);
            if (textView != null) {
                vub.X(textView, xtb.q7, this.a);
            }
        }
    }

    @Override // pc1
    public final int b() {
        return 36;
    }

    @Override // pc1
    public final void c(boolean z) {
        int i = (z || !this.W0) ? 8 : 0;
        ImageView imageView = this.T0;
        imageView.setVisibility(i);
        this.S0.setVisibility(z ? 8 : 0);
        if (z) {
            imageView.setVisibility(8);
        }
    }

    @Override // pc1
    public final void d(boolean z) {
        if (z) {
            return;
        }
        this.T0.setVisibility(this.W0 ? 0 : 8);
        this.S0.setVisibility(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r10.N1 == false) goto L66;
     */
    @Override // pc1, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wc1 wc1Var;
        Drawable drawable;
        if (this.O1 && (wc1Var = this.D1) != null && wc1Var.a != null && (drawable = this.Y0) != null) {
            RectF rectF = ol.P;
            rectF.set(drawable.getBounds());
            rectF.inset(-ol.M(12.0f), -ol.M(12.0f));
            int i = 0;
            while (true) {
                if (i >= motionEvent.getPointerCount()) {
                    break;
                }
                if (!ol.P.contains(motionEvent.getX(i), motionEvent.getY(i))) {
                    i++;
                } else if (motionEvent.getAction() == 0 || motionEvent.getActionMasked() == 5) {
                    this.D1.a.switchCamera();
                    Drawable drawable2 = this.Y0;
                    if (drawable2 instanceof AnimatedVectorDrawable) {
                        ((AnimatedVectorDrawable) drawable2).start();
                    }
                }
            }
        }
        RectF rectF2 = ol.P;
        ImageView imageView = this.S0;
        rectF2.set(imageView.getX(), imageView.getY(), imageView.getX() + imageView.getMeasuredWidth(), imageView.getY() + imageView.getMeasuredHeight());
        if (!this.N1 && (this.Z0 || this.p0 || !rectF2.contains(motionEvent.getX(), motionEvent.getY()))) {
            if (this.O1 && this.M1) {
                if (this.u1.contains(motionEvent.getX(), motionEvent.getY())) {
                    z(false, true);
                    this.N1 = false;
                    return true;
                }
            }
            if (this.O1) {
                if (this.t1.contains(motionEvent.getX(), motionEvent.getY()) || getBounds().contains(motionEvent.getX(), motionEvent.getY())) {
                    z(false, false);
                    this.N1 = false;
                    return true;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        byte b = 2;
        xc1 xc1Var = this.a1;
        uc1 uc1Var = this.P1;
        if (action != 0) {
            if (motionEvent.getAction() == 2) {
                if (!this.K1) {
                    this.c1 = Utilities.i((this.E1 - motionEvent.getX()) / (getWidth() * 0.35f), 1.0f, 0.0f);
                    float i2 = Utilities.i((this.F1 - motionEvent.getY()) / (getWidth() * 0.3f), 1.0f, 0.0f);
                    this.d1 = i2;
                    boolean z = this.M1;
                    if (!z && !this.K1 && this.c1 >= 1.0f) {
                        this.K1 = true;
                        this.O1 = false;
                        imageView.setVisibility(4);
                        this.T0.setVisibility(4);
                        xc1Var.g = true;
                        l79 l79Var = xc1Var.h;
                        l79Var.O(true, 0.0f);
                        if (xc1Var.f) {
                            l79Var.start();
                        }
                        wc1 wc1Var2 = this.D1;
                        if (wc1Var2 != null) {
                            wc1Var2.y = true;
                            ol.r(wc1Var2.h);
                            CameraController.getInstance().stopVideoRecording(wc1Var2.a.getCameraSessionRecording(), false, false);
                            wc1Var2.a(false);
                        }
                        ol.e3(uc1Var, 800L);
                    } else if (!z && !this.K1 && i2 >= 1.0f && this.c1 < 0.4f) {
                        this.M1 = true;
                        try {
                            performHapticFeedback(3, 1);
                        } catch (Exception unused) {
                        }
                    }
                    invalidate();
                    n();
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (!this.K1 && !this.M1) {
                    z(false, false);
                }
                this.N1 = false;
            }
            return this.N1;
        }
        if (this.O1) {
            this.N1 = false;
            z(false, false);
            return true;
        }
        this.N1 = true;
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        ehb ehbVar = (ehb) this;
        boolean isCameraAllowed = CameraView.isCameraAllowed();
        ohb ohbVar = ehbVar.S1;
        if (!isCameraAllowed ? false : ohbVar.Z()) {
            ol.r(uc1Var);
            this.E1 = motionEvent.getX();
            this.F1 = motionEvent.getY();
            this.k1 = 0.0f;
            this.c1 = 0.0f;
            this.G1.e(true, 0.0f);
            this.H1.e(true, 0.0f);
            this.K1 = false;
            this.L1 = false;
            this.M1 = false;
            xc1Var.g = false;
            l79 l79Var2 = xc1Var.h;
            l79Var2.stop();
            l79Var2.O(true, 0.0f);
            this.O1 = true;
            this.e1 = System.currentTimeMillis();
            this.K0 = true;
            this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            invalidate();
            n();
            wc1 wc1Var3 = new wc1(this, getContext());
            this.D1 = wc1Var3;
            wc1 wc1Var4 = ohbVar.r1;
            if (wc1Var4 != null) {
                wc1Var4.a(true);
            }
            dhb dhbVar = ohbVar.Y0;
            if (dhbVar != null) {
                dhbVar.P = true;
                dhbVar.b();
                dhb dhbVar2 = ohbVar.Y0;
                dhbVar2.m(0L);
                iyb iybVar = dhbVar2.G;
                if (iybVar != null) {
                    iybVar.setProgress(0L);
                }
            }
            wc1Var3.n = new np0(ehbVar, wc1Var3, (byte) 6);
            wc1Var3.r = new uc1(ehbVar, b);
            bhb bhbVar = ohbVar.i0;
            ohbVar.r1 = wc1Var3;
            bhbVar.addView(wc1Var3, tye.c(-1.0f, -1));
            return true;
        }
        return true;
    }

    @Override // pc1
    public int getCaptionDefaultLimit() {
        return zg7.s1(this.V).l4.r1.f();
    }

    @Override // pc1
    public int getCaptionPremiumLimit() {
        return zg7.s1(this.V).l4.s1.f();
    }

    public int getTimelineHeight() {
        return 0;
    }

    @Override // pc1
    public final void j(Canvas canvas, RectF rectF) {
        float f;
        float f2;
        float f3;
        Paint paint;
        float f4;
        String str;
        Canvas canvas2;
        Canvas canvas3 = canvas;
        if (this.D1 != null) {
            float d = this.G1.d(this.K1);
            float d2 = this.I1.d(this.M1);
            if (this.e1 <= 0) {
                this.e1 = System.currentTimeMillis();
            }
            float sin = (((float) Math.sin(((System.currentTimeMillis() - this.e1) / 900.0f) * 3.141592653589793d)) + 1.0f) / 2.0f;
            float M = rectF.left + ol.M(21.0f);
            float M2 = rectF.bottom - ol.M(20.0f);
            xc1 xc1Var = this.a1;
            xc1Var.setBounds((int) (M - ol.M(12.0f)), (int) (M2 - ol.M(12.0f)), (int) (M + ol.M(12.0f)), (int) (M2 + ol.M(12.0f)));
            xc1Var.draw(canvas3);
            int M3 = (int) ((rectF.left + ol.M(33.3f)) - (ol.M(10.0f) * d));
            int M4 = (int) ((rectF.bottom - ol.M(20.0f)) - ol.M(9.0f));
            int M5 = (int) (rectF.left + ol.M(133.3f));
            int M6 = (int) ((rectF.bottom - ol.M(20.0f)) + ol.M(9.0f));
            tn tnVar = this.b1;
            tnVar.setBounds(M3, M4, M5, M6);
            long b = this.D1.b();
            int i = (int) (b / 1000);
            int i2 = (int) ((b - (i * 1000)) / 100);
            int i3 = i / 60;
            int i4 = i % 60;
            StringBuilder sb = new StringBuilder();
            sb.append(i3);
            sb.append(":");
            sb.append(i4 < 10 ? "0" : "");
            sb.append(i4);
            sb.append(".");
            sb.append(i2);
            tnVar.t(sb.toString(), true, true);
            tnVar.C = (int) ((1.0f - d) * 255.0f);
            tnVar.draw(canvas3);
            float f5 = 1.0f - d2;
            float f6 = (1.0f - this.c1) * f5;
            Paint c = this.Q.c(1.0f);
            if (c != null) {
                f2 = 10.0f;
                paint = c;
                f = 12.0f;
                f3 = f6;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, es7.d4, 31);
                canvas3 = canvas;
            } else {
                f = 12.0f;
                f2 = 10.0f;
                f3 = f6;
                paint = c;
            }
            if (f3 > 0.0f) {
                if (this.x1 == null) {
                    this.x1 = new nqb(pf6.M0(2131745028, null), 15.0f, null);
                }
                if (this.y1 == null) {
                    Path path = new Path();
                    this.y1 = path;
                    path.moveTo(ol.M(3.83f), 0.0f);
                    this.y1.lineTo(0.0f, ol.M(5.0f));
                    this.y1.lineTo(ol.M(3.83f), ol.M(f2));
                    Paint paint2 = new Paint(1);
                    this.z1 = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.z1.setStrokeCap(Paint.Cap.ROUND);
                    this.z1.setStrokeJoin(Paint.Join.ROUND);
                }
                this.z1.setStrokeWidth(ol.M(1.33f));
                this.x1.p = (int) ((rectF.width() - ol.M(116.0f)) - tnVar.c());
                float B = ny6.B(1.0f, this.c1, ol.M(6.0f) * sin, (rectF.centerX() - ((this.x1.j() + ol.M(11.33f)) / 2.0f)) - (ol.S1(this.c1, 1.0f, d2) * (rectF.width() / 6.0f)));
                int p1 = xtb.p1(f3, paint != null ? -1 : -2130706433);
                canvas3.save();
                canvas3.translate(B, rectF.centerY() - ol.M(5.0f));
                this.z1.setColor(p1);
                canvas3.drawPath(this.y1, this.z1);
                canvas3.restore();
                str = null;
                f4 = 15.0f;
                this.x1.c(B + ol.M(11.33f), rectF.centerY(), 1.0f, p1, canvas3);
            } else {
                f4 = 15.0f;
                str = null;
            }
            if (d2 > 0.0f) {
                nqb nqbVar = this.A1;
                if (nqbVar == null) {
                    nqbVar = new nqb(pf6.M0(2131752543, str), f4, ol.o());
                    this.A1 = nqbVar;
                }
                nqbVar.p = (int) ((rectF.width() - ol.M(116.0f)) - tnVar.c());
                float width = ((rectF.width() / 4.0f) * f5) + (rectF.centerX() - (this.A1.j() / 2.0f));
                canvas2 = canvas;
                this.A1.c(width, rectF.centerY(), 1.0f, xtb.p1(d2, paint != null ? -1 : -2130706433), canvas2);
                this.u1.set(width - ol.M(f), rectF.top, this.A1.j() + width + ol.M(f), rectF.bottom);
            } else {
                canvas2 = canvas;
            }
            if (paint != null) {
                canvas2.drawRect(rectF, paint);
                canvas2.restore();
            }
            invalidate();
        }
    }

    @Override // pc1
    public final void k(Canvas canvas, RectF rectF, float f) {
        float f2;
        float f3;
        float f4;
        if (f <= 0.0f) {
            return;
        }
        boolean z = this.K1;
        tm tmVar = this.H1;
        float d = tmVar.d(z);
        boolean z2 = this.M1;
        tm tmVar2 = this.J1;
        float d2 = tmVar2.d(z2);
        float e = this.l1.e(false, this.k1);
        float f5 = 1.0f - d;
        float A = jg4.A(1.0f, this.c1, ol.M(30.0f) * e, ol.M(41.0f)) * f5 * f;
        float S1 = ol.S1(ny6.B(1.0f, d2, getWidth() * 0.35f * this.c1, rectF.right - ol.M(20.0f)), rectF.left + ol.M(20.0f), d);
        float M = rectF.bottom - ol.M(20.0f);
        boolean e2 = gc6.e(360928);
        Paint paint = this.g1;
        if (e2) {
            float M2 = ol.M(47.0f);
            dl0 dl0Var = this.h1;
            dl0Var.a = M2;
            Paint paint2 = dl0Var.d;
            f2 = 0.0f;
            dl0Var.b = (ol.M(15.0f) * 0.6f) + ol.M(47.0f);
            float M3 = ol.M(50.0f);
            f3 = d2;
            dl0 dl0Var2 = this.i1;
            dl0Var2.a = M3;
            Paint paint3 = dl0Var2.d;
            f4 = f5;
            dl0Var2.b = (ol.M(12.0f) * 0.6f) + ol.M(50.0f);
            dl0Var2.e(e, 1.01f);
            dl0Var.e(e, 1.02f);
            paint3.setColor(xtb.p1(0.15f * f, paint.getColor()));
            canvas.save();
            float f6 = A / dl0Var2.a;
            canvas.scale(f6, f6, S1, M);
            dl0Var2.a(S1, M, canvas, paint3);
            canvas.restore();
            paint2.setColor(xtb.p1(0.3f * f, paint.getColor()));
            canvas.save();
            float f7 = A / dl0Var.a;
            canvas.scale(f7, f7, S1, M);
            dl0Var.a(S1, M, canvas, paint2);
            canvas.restore();
        } else {
            f2 = 0.0f;
            f3 = d2;
            f4 = f5;
        }
        float min = Math.min(A, ol.M(55.0f));
        float f8 = f * 255.0f;
        paint.setAlpha((int) f8);
        canvas.drawCircle(S1, M, min, paint);
        canvas.save();
        this.m1.rewind();
        Path path = this.m1;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(S1, M, min, direction);
        canvas.clipPath(this.m1);
        Drawable drawable = this.j1;
        drawable.setBounds((int) (S1 - (((drawable.getIntrinsicWidth() / 2.0f) * f4) * (this.L1 ? f : 1.0f))), (int) (M - (((drawable.getIntrinsicHeight() / 2.0f) * f4) * (this.L1 ? f : 1.0f))), (int) (((drawable.getIntrinsicWidth() / 2.0f) * f4 * (this.L1 ? f : 1.0f)) + S1), (int) (((drawable.getIntrinsicHeight() / 2.0f) * f4 * (this.L1 ? f : 1.0f)) + M));
        drawable.setAlpha((int) (f4 * 255.0f * (this.L1 ? f : 1.0f)));
        drawable.draw(canvas);
        if (f3 > f2) {
            float O = (ol.O(19.33f) / 2.0f) * f3 * f;
            RectF rectF2 = ol.P;
            rectF2.set(S1 - O, M - O, S1 + O, M + O);
            canvas.drawRoundRect(rectF2, ol.M(5.33f), ol.M(5.33f), this.f1);
        }
        canvas.restore();
        float f9 = tmVar.c;
        float f10 = tmVar2.c;
        float z3 = jg4.z(1.0f, f9, ol.S1(this.s1.d(this.c1 < 0.4f), f2, f10), f);
        float M4 = rectF.right - ol.M(20.0f);
        float V1 = (ol.V1(f10, ol.M(50.0f), ol.M(36.0f)) * z3) / 2.0f;
        float f11 = 1.0f - f10;
        float S12 = ol.S1(((rectF.bottom - ol.M(80.0f)) - V1) - ((ol.M(120.0f) * this.d1) * f11), rectF.bottom - ol.M(20.0f), 1.0f - z3);
        float M5 = (ol.M(36.0f) * z3) / 2.0f;
        RectF rectF3 = this.t1;
        rectF3.set(M4 - M5, S12 - V1, M5 + M4, V1 + S12);
        float V12 = ol.V1(f10, ol.M(18.0f), ol.M(14.0f));
        float M6 = ol.M(1.0f);
        float M7 = ol.M(0.66f);
        int p1 = xtb.p1(z3, TLObject.FLAG_29);
        Paint paint4 = this.p1;
        paint4.setShadowLayer(M6, 0.0f, M7, p1);
        paint4.setColor(0);
        canvas.drawRoundRect(rectF3, V12, V12, paint4);
        Paint c = this.S.c(z3);
        if (c == null) {
            Paint paint5 = this.o1;
            paint5.setColor(TLObject.FLAG_30);
            paint5.setAlpha((int) (64.0f * z3));
            canvas.drawRoundRect(rectF3, V12, V12, paint5);
        } else {
            canvas.drawRoundRect(rectF3, V12, V12, c);
            Paint paint6 = this.e;
            paint6.setAlpha((int) (51.0f * z3));
            canvas.drawRoundRect(rectF3, V12, V12, paint6);
        }
        canvas.save();
        canvas.scale(z3, z3, M4, S12);
        int p12 = xtb.p1(z3, -1);
        Paint paint7 = this.q1;
        paint7.setColor(p12);
        int p13 = xtb.p1(z3 * f11, -1);
        Paint paint8 = this.r1;
        paint8.setColor(p13);
        float V13 = ol.V1(f10, ol.M(15.33f), ol.M(13.0f));
        float V14 = ol.V1(f10, ol.M(12.66f), ol.M(13.0f));
        float M8 = (ol.M(4.0f) * f11) + S12;
        canvas.rotate(this.d1 * 12.0f * f11, M4, M8);
        float f12 = V13 / 2.0f;
        float f13 = V14 / 2.0f;
        float f14 = M8 - f13;
        RectF rectF4 = this.v1;
        rectF4.set(M4 - f12, f14, f12 + M4, M8 + f13);
        canvas.drawRoundRect(rectF4, ol.M(3.66f), ol.M(3.66f), paint7);
        if (f10 < 1.0f) {
            canvas.save();
            canvas.rotate(this.d1 * 12.0f * f11, M4, f14);
            canvas.translate(0.0f, f13 * f10);
            canvas.scale(f11, f11, M4, f14);
            this.w1.rewind();
            float M9 = ol.M(4.33f);
            float M10 = f14 - ol.M(3.66f);
            float f15 = M4 + M9;
            this.w1.moveTo(f15, ol.M(3.66f) + M10);
            this.w1.lineTo(f15, M10);
            RectF rectF5 = ol.P;
            float f16 = M4 - M9;
            rectF5.set(f16, M10 - M9, f15, M9 + M10);
            this.w1.arcTo(rectF5, 0.0f, -180.0f, false);
            this.w1.lineTo(f16, (ol.S1(ol.S1(0.4f, 0.0f, this.d1), 1.0f, f10) * ol.M(3.66f)) + M10);
            paint8.setStrokeWidth(ol.M(2.0f));
            canvas.drawPath(this.w1, paint8);
            canvas.restore();
        }
        canvas.restore();
        if (this.K1) {
            ImageView imageView = this.S0;
            int visibility = imageView.getVisibility();
            tm tmVar3 = this.M0;
            ImageView imageView2 = this.T0;
            if (visibility == 4 || imageView2.getVisibility() == 4 || tmVar3.c > 0.0f) {
                canvas.saveLayerAlpha(rectF, (int) ((1.0f - this.o0) * 255.0f), 31);
                this.n1.rewind();
                this.n1.addRoundRect(rectF, ol.M(21.0f), ol.M(21.0f), direction);
                canvas.clipPath(this.n1);
                if (imageView.getVisibility() == 4 || tmVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((ol.M(180.0f) * f4) + imageView.getX(), imageView.getY());
                    imageView.draw(canvas);
                    canvas.restore();
                }
                if (imageView2.getVisibility() == 4 || tmVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((ol.M(180.0f) * f4) + imageView2.getX(), imageView2.getY());
                    imageView2.draw(canvas);
                    canvas.restore();
                }
                canvas.restore();
            }
        }
        Drawable drawable2 = this.Y0;
        if (drawable2 == null) {
            drawable2 = getContext().getDrawable(R.drawable.avd_flip);
            this.Y0 = drawable2;
        }
        drawable2.setAlpha((int) (f8 * f4));
        float timelineHeight = getTimelineHeight();
        this.Y0.setBounds(ol.M(4.0f) + ((int) rectF.left), (int) ((rectF.top - timelineHeight) - ol.M(48.0f)), (int) (rectF.left + ol.M(40.0f)), (int) ((rectF.top - timelineHeight) - ol.M(12.0f)));
        this.Y0.draw(canvas);
    }

    @Override // pc1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xc1 xc1Var = this.a1;
        l79 l79Var = xc1Var.h;
        xc1Var.f = true;
        if (xc1Var.g) {
            l79Var.start();
        }
        l79Var.M(xc1Var.i);
    }

    @Override // pc1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xc1 xc1Var = this.a1;
        xc1Var.f = false;
        l79 l79Var = xc1Var.h;
        l79Var.stop();
        l79Var.M(null);
    }

    public void setAmplitude(double d) {
        this.k1 = (float) (Math.min(1800.0d, d) / 1800.0d);
        invalidate();
    }

    public void setHasRoundVideo(boolean z) {
        int i = z ? R.drawable.input_video_story_remove : R.drawable.input_video_story;
        ImageView imageView = this.S0;
        imageView.setImageResource(i);
        imageView.setContentDescription(pf6.M0(z ? 2131754783 : 2131754731, null));
        this.Z0 = z;
    }

    public void setOnPeriodUpdate(qic qicVar) {
        this.B1 = qicVar;
    }

    public void setOnPremiumHint(qic qicVar) {
        this.C1 = qicVar;
    }

    public void setPeriod(int i) {
        A(i, true);
    }

    public void setPeriodVisible(boolean z) {
        this.W0 = z;
        this.T0.setVisibility((!z || this.p0) ? 8 : 0);
    }

    @Override // pc1
    public final void u(float f) {
        float f2 = 1.0f - f;
        this.T0.setAlpha(f2);
        this.S0.setAlpha(f2);
    }

    public final void z(boolean z, boolean z2) {
        ol.r(this.P1);
        this.L1 = true;
        this.O1 = false;
        int M = (int) ((getBounds().right - ol.M(20.0f)) - ((getWidth() * 0.35f) * this.c1));
        this.K0 = false;
        this.L0 = M;
        invalidate();
        wc1 wc1Var = this.D1;
        if (wc1Var != null) {
            if (!z) {
                if (z2) {
                    wc1Var.y = true;
                    ol.r(wc1Var.h);
                    CameraController.getInstance().stopVideoRecording(wc1Var.a.getCameraSessionRecording(), false, false);
                    wc1Var.a(false);
                } else {
                    wc1Var.c();
                }
            }
            this.D1 = null;
        }
        n();
    }
}
