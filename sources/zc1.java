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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class zc1 extends qc1 {
    public static final int[] Q1 = {21600, 43200, 86400, 172800};
    public asb A1;
    public fkc B1;
    public fkc C1;
    public xc1 D1;
    public float E1;
    public float F1;
    public final um G1;
    public final um H1;
    public final um I1;
    public final um J1;
    public boolean K1;
    public boolean L1;
    public boolean M1;
    public boolean N1;
    public boolean O1;
    public final vc1 P1;
    public final ImageView S0;
    public final ImageView T0;
    public final pc1 U0;
    public ny5 V0;
    public boolean W0;
    public int X0;
    public Drawable Y0;
    public boolean Z0;
    public final yc1 a1;
    public final un b1;
    public float c1;
    public float d1;
    public long e1;
    public final Paint f1;
    public final Paint g1;
    public final el0 h1;
    public final el0 i1;
    public final Drawable j1;
    public float k1;
    public final um l1;
    private final Path m1;
    private final Path n1;
    public final Paint o1;
    public final Paint p1;
    public final Paint q1;
    public final Paint r1;
    public final um s1;
    public final RectF t1;
    public final RectF u1;
    public final RectF v1;
    private final Path w1;
    public asb x1;
    private Path y1;
    public Paint z1;

    public zc1(Activity activity, FrameLayout frameLayout, bua buaVar, FrameLayout frameLayout2, w73 w73Var, rm0 rm0Var) {
        super(activity, frameLayout, buaVar, frameLayout2, w73Var, rm0Var);
        this.W0 = true;
        byte b = 0;
        this.X0 = 0;
        rib ribVar = (rib) this;
        this.a1 = new yc1(ribVar, ribVar);
        un unVar = new un(false, true, true);
        this.b1 = unVar;
        j63 j63Var = j63.f;
        unVar.n(0.16f, 50L, j63Var);
        unVar.w(pl.M(15.0f));
        unVar.x(pl.o());
        unVar.t("0:00.0", true, true);
        unVar.u(-1);
        Paint paint = new Paint(1);
        this.f1 = paint;
        Paint paint2 = new Paint(1);
        this.g1 = paint2;
        el0 el0Var = new el0(11, 360928);
        this.h1 = el0Var;
        el0 el0Var2 = new el0(12, 360928);
        this.i1 = el0Var2;
        paint.setColor(-1);
        paint2.setColor(-15033089);
        el0Var.a = pl.M(47.0f);
        el0Var.b = pl.M(55.0f);
        el0Var.b();
        el0Var2.a = pl.M(47.0f);
        el0Var2.b = pl.M(55.0f);
        el0Var2.b();
        this.j1 = getContext().getResources().getDrawable(R.drawable.input_video_pressed).mutate();
        this.l1 = new um(new vc1(ribVar, b), 200L, j63Var, 0);
        this.m1 = new Path();
        this.n1 = new Path();
        this.o1 = new Paint(1);
        this.p1 = new Paint(1);
        this.q1 = new Paint(1);
        Paint paint3 = new Paint(1);
        this.r1 = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        vc1 vc1Var = new vc1(ribVar, b);
        j63 j63Var2 = j63.h;
        this.s1 = new um(vc1Var, 350L, j63Var2);
        this.t1 = new RectF();
        this.u1 = new RectF();
        this.v1 = new RectF();
        this.w1 = new Path();
        this.G1 = new um(this, 0L, 350L, j63Var2);
        this.H1 = new um(new vc1(ribVar, b), 420L, j63Var2, 0);
        this.I1 = new um(this, 0L, 350L, j63Var2);
        this.J1 = new um(new vc1(ribVar, b), 350L, j63Var2, 0);
        this.P1 = new vc1(ribVar, (byte) 1);
        ImageView imageView = new ImageView(activity);
        this.S0 = imageView;
        imageView.setImageResource(R.drawable.input_video_story);
        imageView.setBackground(lvb.f0(1090519039, 1, pl.M(18.0f)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setContentDescription(ag6.M0(2131754731, null));
        addView(imageView, j0f.d(44, 44.0f, 85, 0.0f, 0.0f, 11.0f, 6.0f));
        imageView.setOnClickListener(new s91(ribVar, (byte) 5));
        ImageView imageView2 = new ImageView(activity);
        this.T0 = imageView2;
        pc1 pc1Var = new pc1(5);
        this.U0 = pc1Var;
        imageView2.setImageDrawable(pc1Var);
        imageView2.setBackground(lvb.f0(1090519039, 1, pl.M(18.0f)));
        imageView2.setScaleType(scaleType);
        imageView2.setContentDescription(ag6.M0(2131744185, null));
        A(86400, false);
        addView(imageView2, j0f.d(44, 44.0f, 85, 0.0f, 0.0f, 51.0f, 6.0f));
        imageView2.setOnClickListener(new c0(ribVar, frameLayout, w73Var, (byte) 13));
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
            String M0 = ag6.M0(2131744093, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.M0(2131744094, null);
            alertDialog$Builder.j(ag6.M0(2131745995, null), new bh0(this, (byte) 28));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().c(-1);
            if (textView != null) {
                jwb.X(textView, lvb.q7, this.a);
            }
        }
    }

    @Override // qc1
    public final int b() {
        return 36;
    }

    @Override // qc1
    public final void c(boolean z) {
        int i = (z || !this.W0) ? 8 : 0;
        ImageView imageView = this.T0;
        imageView.setVisibility(i);
        this.S0.setVisibility(z ? 8 : 0);
        if (z) {
            imageView.setVisibility(8);
        }
    }

    @Override // qc1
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
    @Override // qc1, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        xc1 xc1Var;
        Drawable drawable;
        if (this.O1 && (xc1Var = this.D1) != null && xc1Var.a != null && (drawable = this.Y0) != null) {
            RectF rectF = pl.P;
            rectF.set(drawable.getBounds());
            rectF.inset(-pl.M(12.0f), -pl.M(12.0f));
            int i = 0;
            while (true) {
                if (i >= motionEvent.getPointerCount()) {
                    break;
                }
                if (!pl.P.contains(motionEvent.getX(i), motionEvent.getY(i))) {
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
        RectF rectF2 = pl.P;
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
        yc1 yc1Var = this.a1;
        vc1 vc1Var = this.P1;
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
                        yc1Var.g = true;
                        u89 u89Var = yc1Var.h;
                        u89Var.P(true, 0.0f);
                        if (yc1Var.f) {
                            u89Var.start();
                        }
                        xc1 xc1Var2 = this.D1;
                        if (xc1Var2 != null) {
                            xc1Var2.y = true;
                            pl.r(xc1Var2.h);
                            CameraController.getInstance().stopVideoRecording(xc1Var2.a.getCameraSessionRecording(), false, false);
                            xc1Var2.a(false);
                        }
                        pl.f3(vc1Var, 800L);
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
        rib ribVar = (rib) this;
        boolean isCameraAllowed = CameraView.isCameraAllowed();
        bjb bjbVar = ribVar.S1;
        if (!isCameraAllowed ? false : bjbVar.Z()) {
            pl.r(vc1Var);
            this.E1 = motionEvent.getX();
            this.F1 = motionEvent.getY();
            this.k1 = 0.0f;
            this.c1 = 0.0f;
            this.G1.e(true, 0.0f);
            this.H1.e(true, 0.0f);
            this.K1 = false;
            this.L1 = false;
            this.M1 = false;
            yc1Var.g = false;
            u89 u89Var2 = yc1Var.h;
            u89Var2.stop();
            u89Var2.P(true, 0.0f);
            this.O1 = true;
            this.e1 = System.currentTimeMillis();
            this.K0 = true;
            this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            invalidate();
            n();
            xc1 xc1Var3 = new xc1(this, getContext());
            this.D1 = xc1Var3;
            xc1 xc1Var4 = bjbVar.r1;
            if (xc1Var4 != null) {
                xc1Var4.a(true);
            }
            qib qibVar = bjbVar.Y0;
            if (qibVar != null) {
                qibVar.P = true;
                qibVar.b();
                qib qibVar2 = bjbVar.Y0;
                qibVar2.m(0L);
                xzb xzbVar = qibVar2.G;
                if (xzbVar != null) {
                    xzbVar.setProgress(0L);
                }
            }
            xc1Var3.n = new op0(ribVar, xc1Var3, (byte) 6);
            xc1Var3.r = new vc1(ribVar, b);
            oib oibVar = bjbVar.i0;
            bjbVar.r1 = xc1Var3;
            oibVar.addView(xc1Var3, j0f.c(-1.0f, -1));
            return true;
        }
        return true;
    }

    @Override // qc1
    public int getCaptionDefaultLimit() {
        return kh7.s1(this.V).n4.t1.f();
    }

    @Override // qc1
    public int getCaptionPremiumLimit() {
        return kh7.s1(this.V).n4.u1.f();
    }

    public int getTimelineHeight() {
        return 0;
    }

    @Override // qc1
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
            float M = rectF.left + pl.M(21.0f);
            float M2 = rectF.bottom - pl.M(20.0f);
            yc1 yc1Var = this.a1;
            yc1Var.setBounds((int) (M - pl.M(12.0f)), (int) (M2 - pl.M(12.0f)), (int) (M + pl.M(12.0f)), (int) (M2 + pl.M(12.0f)));
            yc1Var.draw(canvas3);
            int M3 = (int) ((rectF.left + pl.M(33.3f)) - (pl.M(10.0f) * d));
            int M4 = (int) ((rectF.bottom - pl.M(20.0f)) - pl.M(9.0f));
            int M5 = (int) (rectF.left + pl.M(133.3f));
            int M6 = (int) ((rectF.bottom - pl.M(20.0f)) + pl.M(9.0f));
            un unVar = this.b1;
            unVar.setBounds(M3, M4, M5, M6);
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
            unVar.t(sb.toString(), true, true);
            unVar.C = (int) ((1.0f - d) * 255.0f);
            unVar.draw(canvas3);
            float f5 = 1.0f - d2;
            float f6 = (1.0f - this.c1) * f5;
            Paint c = this.Q.c(1.0f);
            if (c != null) {
                f2 = 10.0f;
                paint = c;
                f = 12.0f;
                f3 = f6;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, rt7.d4, 31);
                canvas3 = canvas;
            } else {
                f = 12.0f;
                f2 = 10.0f;
                f3 = f6;
                paint = c;
            }
            if (f3 > 0.0f) {
                if (this.x1 == null) {
                    this.x1 = new asb(ag6.M0(2131744985, null), 15.0f, null);
                }
                if (this.y1 == null) {
                    Path path = new Path();
                    this.y1 = path;
                    path.moveTo(pl.M(3.83f), 0.0f);
                    this.y1.lineTo(0.0f, pl.M(5.0f));
                    this.y1.lineTo(pl.M(3.83f), pl.M(f2));
                    Paint paint2 = new Paint(1);
                    this.z1 = paint2;
                    paint2.setStyle(Paint.Style.STROKE);
                    this.z1.setStrokeCap(Paint.Cap.ROUND);
                    this.z1.setStrokeJoin(Paint.Join.ROUND);
                }
                this.z1.setStrokeWidth(pl.M(1.33f));
                this.x1.p = (int) ((rectF.width() - pl.M(116.0f)) - unVar.c());
                float B = wx6.B(1.0f, this.c1, pl.M(6.0f) * sin, (rectF.centerX() - ((this.x1.j() + pl.M(11.33f)) / 2.0f)) - (pl.T1(this.c1, 1.0f, d2) * (rectF.width() / 6.0f)));
                int p1 = lvb.p1(f3, paint != null ? -1 : -2130706433);
                canvas3.save();
                canvas3.translate(B, rectF.centerY() - pl.M(5.0f));
                this.z1.setColor(p1);
                canvas3.drawPath(this.y1, this.z1);
                canvas3.restore();
                str = null;
                f4 = 15.0f;
                this.x1.c(B + pl.M(11.33f), rectF.centerY(), 1.0f, p1, canvas3);
            } else {
                f4 = 15.0f;
                str = null;
            }
            if (d2 > 0.0f) {
                asb asbVar = this.A1;
                if (asbVar == null) {
                    asbVar = new asb(ag6.M0(2131752543, str), f4, pl.o());
                    this.A1 = asbVar;
                }
                asbVar.p = (int) ((rectF.width() - pl.M(116.0f)) - unVar.c());
                float width = ((rectF.width() / 4.0f) * f5) + (rectF.centerX() - (this.A1.j() / 2.0f));
                canvas2 = canvas;
                this.A1.c(width, rectF.centerY(), 1.0f, lvb.p1(d2, paint != null ? -1 : -2130706433), canvas2);
                this.u1.set(width - pl.M(f), rectF.top, this.A1.j() + width + pl.M(f), rectF.bottom);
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

    @Override // qc1
    public final void k(Canvas canvas, RectF rectF, float f) {
        float f2;
        float f3;
        float f4;
        if (f <= 0.0f) {
            return;
        }
        boolean z = this.K1;
        um umVar = this.H1;
        float d = umVar.d(z);
        boolean z2 = this.M1;
        um umVar2 = this.J1;
        float d2 = umVar2.d(z2);
        float e = this.l1.e(false, this.k1);
        float f5 = 1.0f - d;
        float A = tg4.A(1.0f, this.c1, pl.M(30.0f) * e, pl.M(41.0f)) * f5 * f;
        float T1 = pl.T1(wx6.B(1.0f, d2, getWidth() * 0.35f * this.c1, rectF.right - pl.M(20.0f)), rectF.left + pl.M(20.0f), d);
        float M = rectF.bottom - pl.M(20.0f);
        boolean e2 = rc6.e(360928);
        Paint paint = this.g1;
        if (e2) {
            float M2 = pl.M(47.0f);
            el0 el0Var = this.h1;
            el0Var.a = M2;
            Paint paint2 = el0Var.d;
            f2 = 0.0f;
            el0Var.b = (pl.M(15.0f) * 0.6f) + pl.M(47.0f);
            float M3 = pl.M(50.0f);
            f3 = d2;
            el0 el0Var2 = this.i1;
            el0Var2.a = M3;
            Paint paint3 = el0Var2.d;
            f4 = f5;
            el0Var2.b = (pl.M(12.0f) * 0.6f) + pl.M(50.0f);
            el0Var2.e(e, 1.01f);
            el0Var.e(e, 1.02f);
            paint3.setColor(lvb.p1(0.15f * f, paint.getColor()));
            canvas.save();
            float f6 = A / el0Var2.a;
            canvas.scale(f6, f6, T1, M);
            el0Var2.a(T1, M, canvas, paint3);
            canvas.restore();
            paint2.setColor(lvb.p1(0.3f * f, paint.getColor()));
            canvas.save();
            float f7 = A / el0Var.a;
            canvas.scale(f7, f7, T1, M);
            el0Var.a(T1, M, canvas, paint2);
            canvas.restore();
        } else {
            f2 = 0.0f;
            f3 = d2;
            f4 = f5;
        }
        float min = Math.min(A, pl.M(55.0f));
        float f8 = f * 255.0f;
        paint.setAlpha((int) f8);
        canvas.drawCircle(T1, M, min, paint);
        canvas.save();
        this.m1.rewind();
        Path path = this.m1;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(T1, M, min, direction);
        canvas.clipPath(this.m1);
        Drawable drawable = this.j1;
        drawable.setBounds((int) (T1 - (((drawable.getIntrinsicWidth() / 2.0f) * f4) * (this.L1 ? f : 1.0f))), (int) (M - (((drawable.getIntrinsicHeight() / 2.0f) * f4) * (this.L1 ? f : 1.0f))), (int) (((drawable.getIntrinsicWidth() / 2.0f) * f4 * (this.L1 ? f : 1.0f)) + T1), (int) (((drawable.getIntrinsicHeight() / 2.0f) * f4 * (this.L1 ? f : 1.0f)) + M));
        drawable.setAlpha((int) (f4 * 255.0f * (this.L1 ? f : 1.0f)));
        drawable.draw(canvas);
        if (f3 > f2) {
            float O = (pl.O(19.33f) / 2.0f) * f3 * f;
            RectF rectF2 = pl.P;
            rectF2.set(T1 - O, M - O, T1 + O, M + O);
            canvas.drawRoundRect(rectF2, pl.M(5.33f), pl.M(5.33f), this.f1);
        }
        canvas.restore();
        float f9 = umVar.c;
        float f10 = umVar2.c;
        float z3 = tg4.z(1.0f, f9, pl.T1(this.s1.d(this.c1 < 0.4f), f2, f10), f);
        float M4 = rectF.right - pl.M(20.0f);
        float W1 = (pl.W1(f10, pl.M(50.0f), pl.M(36.0f)) * z3) / 2.0f;
        float f11 = 1.0f - f10;
        float T12 = pl.T1(((rectF.bottom - pl.M(80.0f)) - W1) - ((pl.M(120.0f) * this.d1) * f11), rectF.bottom - pl.M(20.0f), 1.0f - z3);
        float M5 = (pl.M(36.0f) * z3) / 2.0f;
        RectF rectF3 = this.t1;
        rectF3.set(M4 - M5, T12 - W1, M5 + M4, W1 + T12);
        float W12 = pl.W1(f10, pl.M(18.0f), pl.M(14.0f));
        float M6 = pl.M(1.0f);
        float M7 = pl.M(0.66f);
        int p1 = lvb.p1(z3, TLObject.FLAG_29);
        Paint paint4 = this.p1;
        paint4.setShadowLayer(M6, 0.0f, M7, p1);
        paint4.setColor(0);
        canvas.drawRoundRect(rectF3, W12, W12, paint4);
        Paint c = this.S.c(z3);
        if (c == null) {
            Paint paint5 = this.o1;
            paint5.setColor(TLObject.FLAG_30);
            paint5.setAlpha((int) (64.0f * z3));
            canvas.drawRoundRect(rectF3, W12, W12, paint5);
        } else {
            canvas.drawRoundRect(rectF3, W12, W12, c);
            Paint paint6 = this.e;
            paint6.setAlpha((int) (51.0f * z3));
            canvas.drawRoundRect(rectF3, W12, W12, paint6);
        }
        canvas.save();
        canvas.scale(z3, z3, M4, T12);
        int p12 = lvb.p1(z3, -1);
        Paint paint7 = this.q1;
        paint7.setColor(p12);
        int p13 = lvb.p1(z3 * f11, -1);
        Paint paint8 = this.r1;
        paint8.setColor(p13);
        float W13 = pl.W1(f10, pl.M(15.33f), pl.M(13.0f));
        float W14 = pl.W1(f10, pl.M(12.66f), pl.M(13.0f));
        float M8 = (pl.M(4.0f) * f11) + T12;
        canvas.rotate(this.d1 * 12.0f * f11, M4, M8);
        float f12 = W13 / 2.0f;
        float f13 = W14 / 2.0f;
        float f14 = M8 - f13;
        RectF rectF4 = this.v1;
        rectF4.set(M4 - f12, f14, f12 + M4, M8 + f13);
        canvas.drawRoundRect(rectF4, pl.M(3.66f), pl.M(3.66f), paint7);
        if (f10 < 1.0f) {
            canvas.save();
            canvas.rotate(this.d1 * 12.0f * f11, M4, f14);
            canvas.translate(0.0f, f13 * f10);
            canvas.scale(f11, f11, M4, f14);
            this.w1.rewind();
            float M9 = pl.M(4.33f);
            float M10 = f14 - pl.M(3.66f);
            float f15 = M4 + M9;
            this.w1.moveTo(f15, pl.M(3.66f) + M10);
            this.w1.lineTo(f15, M10);
            RectF rectF5 = pl.P;
            float f16 = M4 - M9;
            rectF5.set(f16, M10 - M9, f15, M9 + M10);
            this.w1.arcTo(rectF5, 0.0f, -180.0f, false);
            this.w1.lineTo(f16, (pl.T1(pl.T1(0.4f, 0.0f, this.d1), 1.0f, f10) * pl.M(3.66f)) + M10);
            paint8.setStrokeWidth(pl.M(2.0f));
            canvas.drawPath(this.w1, paint8);
            canvas.restore();
        }
        canvas.restore();
        if (this.K1) {
            ImageView imageView = this.S0;
            int visibility = imageView.getVisibility();
            um umVar3 = this.M0;
            ImageView imageView2 = this.T0;
            if (visibility == 4 || imageView2.getVisibility() == 4 || umVar3.c > 0.0f) {
                canvas.saveLayerAlpha(rectF, (int) ((1.0f - this.o0) * 255.0f), 31);
                this.n1.rewind();
                this.n1.addRoundRect(rectF, pl.M(21.0f), pl.M(21.0f), direction);
                canvas.clipPath(this.n1);
                if (imageView.getVisibility() == 4 || umVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((pl.M(180.0f) * f4) + imageView.getX(), imageView.getY());
                    imageView.draw(canvas);
                    canvas.restore();
                }
                if (imageView2.getVisibility() == 4 || umVar3.c > 0.0f) {
                    canvas.save();
                    canvas.translate((pl.M(180.0f) * f4) + imageView2.getX(), imageView2.getY());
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
        this.Y0.setBounds(pl.M(4.0f) + ((int) rectF.left), (int) ((rectF.top - timelineHeight) - pl.M(48.0f)), (int) (rectF.left + pl.M(40.0f)), (int) ((rectF.top - timelineHeight) - pl.M(12.0f)));
        this.Y0.draw(canvas);
    }

    @Override // qc1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yc1 yc1Var = this.a1;
        u89 u89Var = yc1Var.h;
        yc1Var.f = true;
        if (yc1Var.g) {
            u89Var.start();
        }
        u89Var.N(yc1Var.i);
    }

    @Override // qc1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yc1 yc1Var = this.a1;
        yc1Var.f = false;
        u89 u89Var = yc1Var.h;
        u89Var.stop();
        u89Var.N(null);
    }

    public void setAmplitude(double d) {
        this.k1 = (float) (Math.min(1800.0d, d) / 1800.0d);
        invalidate();
    }

    public void setHasRoundVideo(boolean z) {
        int i = z ? R.drawable.input_video_story_remove : R.drawable.input_video_story;
        ImageView imageView = this.S0;
        imageView.setImageResource(i);
        imageView.setContentDescription(ag6.M0(z ? 2131754783 : 2131754731, null));
        this.Z0 = z;
    }

    public void setOnPeriodUpdate(fkc fkcVar) {
        this.B1 = fkcVar;
    }

    public void setOnPremiumHint(fkc fkcVar) {
        this.C1 = fkcVar;
    }

    public void setPeriod(int i) {
        A(i, true);
    }

    public void setPeriodVisible(boolean z) {
        this.W0 = z;
        this.T0.setVisibility((!z || this.p0) ? 8 : 0);
    }

    @Override // qc1
    public final void u(float f) {
        float f2 = 1.0f - f;
        this.T0.setAlpha(f2);
        this.S0.setAlpha(f2);
    }

    public final void z(boolean z, boolean z2) {
        pl.r(this.P1);
        this.L1 = true;
        this.O1 = false;
        int M = (int) ((getBounds().right - pl.M(20.0f)) - ((getWidth() * 0.35f) * this.c1));
        this.K0 = false;
        this.L0 = M;
        invalidate();
        xc1 xc1Var = this.D1;
        if (xc1Var != null) {
            if (!z) {
                if (z2) {
                    xc1Var.y = true;
                    pl.r(xc1Var.h);
                    CameraController.getInstance().stopVideoRecording(xc1Var.a.getCameraSessionRecording(), false, false);
                    xc1Var.a(false);
                } else {
                    xc1Var.c();
                }
            }
            this.D1 = null;
        }
        n();
    }
}
