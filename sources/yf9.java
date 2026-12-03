// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class yf9 extends TextureView {
    public boolean E;
    public xf9 a;
    public afc b;
    public final l28 c;
    public wf9 d;
    public final ut5 e;
    public final pia f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public t11 y;

    public yf9(Context context, l28 l28Var, Bitmap bitmap, Bitmap bitmap2, qm0 qm0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = l28Var;
        l28Var.f = this;
        setSurfaceTextureListener(new uf9(this, qm0Var));
        this.e = new ut5(this);
        sf9 sf9Var = new sf9(this, (byte) 0);
        pia piaVar = new pia();
        Paint paint = new Paint(1);
        piaVar.c = paint;
        Paint paint2 = new Paint(1);
        piaVar.d = paint2;
        Paint paint3 = new Paint(1);
        piaVar.e = paint3;
        Paint paint4 = new Paint(1);
        piaVar.f = paint4;
        Paint paint5 = new Paint(1);
        piaVar.g = paint5;
        piaVar.m = new ArrayList();
        piaVar.n = new ArrayList();
        piaVar.p = new float[2];
        piaVar.a = this;
        piaVar.b = sf9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(ol.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(ol.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(ol.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{ol.M(8.0f), ol.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, TLObject.FLAG_30);
        this.f = piaVar;
        l28Var.a = new xt8(this, (byte) 6);
    }

    public final void a() {
        sf9 sf9Var = new sf9(this, (byte) 2);
        ut5 ut5Var = this.e;
        ut5Var.g = new am8(ut5Var.a.getPainting().g.a, 0.0d, 1.0d);
        ut5Var.l = true;
        ut5Var.a(new p11(), false, sf9Var);
    }

    public final void b() {
        yf9 yf9Var;
        pia piaVar = this.f;
        if (piaVar == null || (yf9Var = piaVar.a) == null || yf9Var.getPainting() == null || piaVar.h == null) {
            return;
        }
        l28 painting = yf9Var.getPainting();
        painting.f.f(new i28(painting, (byte) 0));
        piaVar.m.clear();
        piaVar.n.clear();
        piaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof s11) {
            this.f.e();
        }
        wf9 wf9Var = this.d;
        if (wf9Var == null || !wf9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            wf9Var.postRunnable(new i27(wf9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            ue4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof s11) {
            pia piaVar = this.f;
            Paint paint = piaVar.c;
            ArrayList arrayList = piaVar.m;
            yf9 yf9Var = piaVar.a;
            if (yf9Var == null || yf9Var.getPainting() == null) {
                return;
            }
            fsa fsaVar = yf9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                oia oiaVar = (oia) arrayList.get(i);
                if (oiaVar.c && !oiaVar.b) {
                    piaVar.b(canvas, fsaVar, oiaVar);
                }
            }
            gia giaVar = piaVar.h;
            if (giaVar != null && giaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (piaVar.h.b / fsaVar.a) * canvas.getWidth(), (piaVar.h.c / fsaVar.b) * canvas.getHeight());
            }
            gia giaVar2 = piaVar.h;
            if (giaVar2 == null || giaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (piaVar.h.b / fsaVar.a), canvas.getHeight() * (piaVar.h.c / fsaVar.b), canvas.getWidth() * (piaVar.h.i / fsaVar.a), canvas.getHeight() * (piaVar.h.j / fsaVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (piaVar.h.d / fsaVar.a), canvas2.getHeight() * (piaVar.h.e / fsaVar.b), canvas2.getWidth() * (piaVar.h.i / fsaVar.a), canvas2.getHeight() * (piaVar.h.j / fsaVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                oia oiaVar2 = (oia) arrayList.get(i2);
                if (oiaVar2.c && oiaVar2.b) {
                    piaVar.b(canvas2, fsaVar, oiaVar2);
                }
            }
            gia giaVar3 = piaVar.h;
            if (giaVar3 == null || giaVar3.h == 0.0f) {
                return;
            }
            canvas2.restore();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x024e, code lost:
    
        if (((r7 - java.lang.Math.min(r0.d, r0.e)) - (r1.h.f / 2.0f)) >= ol.M(30.0f)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0212, code lost:
    
        if (r5 < ol.M(r34)) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:296:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v52 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(MotionEvent motionEvent) {
        wf9 wf9Var;
        boolean z;
        boolean z2;
        ?? r5;
        int i;
        byte b;
        float f;
        float f2;
        float f3;
        float sqrt;
        int i2;
        int i3 = 1;
        if (motionEvent.getPointerCount() > 1 || (wf9Var = this.d) == null || !wf9Var.f || !wf9Var.h) {
            return;
        }
        oia oiaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof s11) {
            pia piaVar = this.f;
            getScaleX();
            ArrayList arrayList = piaVar.n;
            ArrayList arrayList2 = piaVar.m;
            sf9 sf9Var = piaVar.b;
            float[] fArr = piaVar.p;
            yf9 yf9Var = piaVar.a;
            if (yf9Var == null || yf9Var.getPainting() == null || piaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = yf9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            piaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            sf9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        piaVar.k = null;
                        return;
                    }
                    return;
                }
                oia oiaVar2 = piaVar.k;
                if (oiaVar2 == null) {
                    lia liaVar = piaVar.l;
                    if (liaVar != null) {
                        if (liaVar.b) {
                            piaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + piaVar.i;
                        lia liaVar2 = piaVar.l;
                        float f7 = f6 - liaVar2.d;
                        float f8 = (fArr[1] + piaVar.j) - liaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            oia oiaVar3 = (oia) arrayList.get(i4);
                            oiaVar3.b(oiaVar3.d + f7, oiaVar3.e + f8);
                        }
                    }
                } else {
                    if (oiaVar2.b) {
                        piaVar.d(false);
                    }
                    piaVar.k.b(fArr[0] + piaVar.i, fArr[1] + piaVar.j);
                }
                yf9Var.getPainting().k(piaVar.h);
                sf9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                oia oiaVar4 = (oia) arrayList2.get(i5);
                if (oiaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (oiaVar4.b) {
                        piaVar.c(f4, f5, false);
                    }
                    double a = xze.a(oiaVar4.d, oiaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < ol.M(40.0f) && (oiaVar == null || a < d)) {
                        oiaVar = oiaVar4;
                        d = a;
                    }
                } else {
                    i2 = i3;
                }
                i5++;
                i3 = i2;
            }
            int i6 = i3;
            fArr[0] = f4;
            fArr[i6] = f5;
            piaVar.c(f4, f5, false);
            if (oiaVar == null) {
                gia giaVar = piaVar.h;
                if (giaVar != null) {
                    if (giaVar.a.n() == 0 || piaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - piaVar.h.c, 2.0d) + Math.pow(f - piaVar.h.b, 2.0d));
                        gia giaVar2 = piaVar.h;
                    } else if (piaVar.h.a.n() == i6 || piaVar.h.a.n() == 3) {
                        gia giaVar3 = piaVar.h;
                        float f9 = giaVar3.b;
                        float f10 = giaVar3.d;
                        float f11 = giaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = giaVar3.c;
                        float f14 = giaVar3.e;
                        float f15 = (f13 - f14) - f11;
                        float f16 = f9 + f10 + f11;
                        float f17 = f13 + f14 + f11;
                        if (f5 > f15 && f5 < f17) {
                            if (f4 < f12) {
                                sqrt = f12 - f4;
                            } else {
                                if (f4 > f16) {
                                    sqrt = f4 - f16;
                                }
                                f3 = 30.0f;
                                sqrt = 0.0f;
                            }
                            f3 = 30.0f;
                        } else if (f4 >= f12 || f4 <= f16) {
                            double d2 = f4 - f12;
                            f3 = 30.0f;
                            double d3 = f5 - f15;
                            double d4 = f4 - f16;
                            double d5 = f5 - f17;
                            sqrt = (float) Math.sqrt(Math.min(Math.min(Math.pow(d3, 2.0d) + Math.pow(d2, 2.0d), Math.pow(d3, 2.0d) + Math.pow(d4, 2.0d)), Math.min(Math.pow(d2, 2.0d) + Math.pow(d5, 2.0d), Math.pow(d5, 2.0d) + Math.pow(d4, 2.0d))));
                        } else {
                            if (f5 < f15) {
                                sqrt = f15 - f5;
                            } else {
                                if (f5 > f17) {
                                    sqrt = f5 - f17;
                                }
                                f3 = 30.0f;
                                sqrt = 0.0f;
                            }
                            f3 = 30.0f;
                        }
                        if (piaVar.h.a.n() == 3) {
                            gia giaVar4 = piaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, pia.a(f4, f5, giaVar4.b, giaVar4.c, giaVar4.i, giaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (piaVar.h.a.n() == 4) {
                        fsa fsaVar = yf9Var.getPainting().g;
                        gia giaVar5 = piaVar.h;
                        float a2 = pia.a(f4, f5, giaVar5.b, giaVar5.c, giaVar5.i, giaVar5.j);
                        gia giaVar6 = piaVar.h;
                        if (Math.min(a2, pia.a(f4, f5, giaVar6.d, giaVar6.e, giaVar6.i, giaVar6.j)) - (piaVar.h.f / 2.0f) < Math.min(fsaVar.a, fsaVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                piaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            piaVar.k = oiaVar;
            if (oiaVar != null) {
                if (oiaVar.b) {
                    piaVar.c(f, f2, false);
                }
                oia oiaVar5 = piaVar.k;
                piaVar.i = oiaVar5.d - fArr[0];
                piaVar.j = oiaVar5.e - fArr[1];
                return;
            }
            lia liaVar3 = piaVar.l;
            if (liaVar3 != null) {
                if (liaVar3.b) {
                    piaVar.c(f, f2, false);
                }
                lia liaVar4 = piaVar.l;
                piaVar.i = liaVar4.d - fArr[0];
                piaVar.j = liaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final ut5 ut5Var = this.e;
        float scaleX = getScaleX();
        if (ut5Var.x != null || ut5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = ut5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = ut5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        ut5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - ut5Var.v;
        ut5Var.w = yze.a(ut5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (ut5Var.a.getCurrentBrush() != null && (ut5Var.a.getCurrentBrush() instanceof m11)) {
            ut5Var.w = 1.0f - ut5Var.w;
        }
        ut5Var.v = System.currentTimeMillis();
        float f18 = ut5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, ut5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (ut5Var.a.getCurrentBrush() != null) {
                    f18 = (ol.S1(ut5Var.a.getCurrentBrush().i(), 1.0f, yze.a(ut5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = ut5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                am8 am8Var = new am8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (ut5Var.z) {
                            ut5Var.z = false;
                            return;
                        }
                        ut5Var.l = false;
                        ut5Var.s.c();
                        ol.r(ut5Var.y);
                        l28 painting = ut5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!ut5Var.e) {
                                xf9 xf9Var = ut5Var.a.a;
                                if (xf9Var == null || xf9Var.x()) {
                                    am8Var.d = true;
                                    i68 i68Var = new i68();
                                    Vector vector = new Vector();
                                    i68Var.b = vector;
                                    vector.add(am8Var);
                                    ut5Var.b(i68Var);
                                }
                                ut5Var.n = 0;
                            } else if (ut5Var.n > 0) {
                                ut5Var.c(true, ut5Var.a.getCurrentBrush().i());
                                if (ut5Var.a.getCurrentBrush() instanceof m11) {
                                    final float f19 = ut5Var.k;
                                    final am8 am8Var2 = ut5Var.m[ut5Var.n - 1];
                                    am8 am8Var3 = ut5Var.h;
                                    double d9 = am8Var3 == null ? d8 : am8Var3.c;
                                    final float currentWeight = ut5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = ut5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ut5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qt5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            ut5 ut5Var2 = ut5.this;
                                            ut5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            am8 am8Var4 = am8Var2;
                                            double d12 = am8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = am8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            ut5Var2.b(new i68(new am8[]{new am8(d16, d19, d20), new am8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = am8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            ut5Var2.b(new i68(new am8[]{new am8((d23 * d24) + d22, (d24 * d25) + d17, d20), new am8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                vx0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    ut5Var.r.addListener(new zd5((Object) ut5Var, (byte) 4));
                                    ut5Var.r.setDuration(240L);
                                    ut5Var.r.setInterpolator(j63.h);
                                    ut5Var.r.start();
                                }
                            }
                            ut5Var.a.getPainting().c(null, ut5Var.a.getCurrentColor(), true, new rt5(ut5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new g28(painting, b2));
                            painting.L.addListener(new k28(painting, b2));
                            painting.L.setInterpolator(j63.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            vx0.n.a();
                        }
                        ut5Var.n = 0;
                        ut5Var.o = 0;
                        ut5Var.j = false;
                        ut5Var.b = false;
                        ut5Var.p = 0.0d;
                        ut5Var.q = 0.0d;
                        xf9 xf9Var2 = ut5Var.a.a;
                        if (xf9Var2 != null) {
                            xf9Var2.B();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (ut5Var.z) {
                                ut5Var.z = false;
                                return;
                            }
                            ut5Var.l = false;
                            ut5Var.s.c();
                            l28 painting2 = ut5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new h28(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            ol.r(ut5Var.y);
                            l28 painting3 = ut5Var.a.getPainting();
                            painting3.f.f(new i28(painting3, b));
                            ut5Var.n = 0;
                            ut5Var.o = 0;
                            ut5Var.j = false;
                            ut5Var.b = false;
                            ut5Var.p = 0.0d;
                            ut5Var.q = 0.0d;
                            t11 t11Var = ut5Var.A;
                            if (t11Var != null) {
                                ut5Var.a.g(t11Var);
                                ut5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (ut5Var.z) {
                    if (!ut5Var.b) {
                        ut5Var.b = true;
                        ut5Var.e = false;
                        ut5Var.c = true;
                        ut5Var.g = am8Var;
                        ut5Var.d = System.currentTimeMillis();
                        ut5Var.m[0] = am8Var;
                        ut5Var.n = 1;
                        ut5Var.o = 1;
                        ut5Var.j = false;
                        ut5Var.f = true;
                        ut5Var.l = true;
                        ol.e3(ut5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = am8Var.a(ut5Var.g);
                    if (a3 >= ol.M(5.0f) / scaleX) {
                        if (ut5Var.l && (a3 > ol.M(6.0f) / scaleX || ut5Var.n > 4)) {
                            ut5Var.l = false;
                            ol.r(ut5Var.y);
                        }
                        if (!ut5Var.e) {
                            xf9 xf9Var3 = ut5Var.a.a;
                            if (xf9Var3 != null) {
                                xf9Var3.E();
                            }
                            ut5Var.e = true;
                            if (z && (ut5Var.a.getCurrentBrush() instanceof r11)) {
                                ut5Var.A = ut5Var.a.getCurrentBrush();
                                ut5Var.a.g((t11) cq1.m(1, t11.a));
                            }
                        }
                        ut5Var.m[ut5Var.n] = am8Var;
                        if (ut5Var.a.getPainting() == null || !ut5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - ut5Var.d > 3000) {
                                ut5Var.s.c();
                                l28 painting4 = ut5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new h28(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((ut5Var.a.getCurrentBrush() instanceof r11) || (ut5Var.a.getCurrentBrush() instanceof o11)) {
                                kia kiaVar = ut5Var.s;
                                boolean z3 = a3 > ((float) ol.M(6.0f)) / scaleX;
                                synchronized (kiaVar) {
                                    kiaVar.b.add(new iia(d6, d7));
                                    z2 = kiaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    vq3 vq3Var = kia.m;
                                    hia hiaVar = kiaVar.l;
                                    AtomicBoolean atomicBoolean = kiaVar.k;
                                    if (!kiaVar.j.get()) {
                                        if (atomicBoolean.get() && !kiaVar.d && z3) {
                                            vq3Var.cancelRunnable(hiaVar);
                                            vq3Var.postRunnable(hiaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            vq3Var.postRunnable(hiaVar, 150L);
                                            i = ut5Var.n + r5;
                                            ut5Var.n = i;
                                            ut5Var.o += r5;
                                            if (i == 3) {
                                                am8[] am8VarArr = ut5Var.m;
                                                am8 am8Var4 = am8VarArr[2];
                                                double d11 = am8Var4.b;
                                                am8 am8Var5 = am8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - am8Var5.b, am8Var4.a - am8Var5.a);
                                                if (ut5Var.j) {
                                                    float a4 = yze.a(a3 / (ol.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = ut5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        ut5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), np8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    ut5Var.k = atan2;
                                                    ut5Var.j = r5;
                                                }
                                                ut5Var.c(false, ut5Var.a.getCurrentBrush().i());
                                            }
                                            ut5Var.g = am8Var;
                                            if (a3 > ol.M(8.0f) / scaleX) {
                                                ut5Var.h = am8Var;
                                            }
                                            ut5Var.w = yze.a((currentTimeMillis / 75.0f) + ut5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = ut5Var.n + r5;
                        ut5Var.n = i;
                        ut5Var.o += r5;
                        if (i == 3) {
                        }
                        ut5Var.g = am8Var;
                        if (a3 > ol.M(8.0f) / scaleX) {
                        }
                        ut5Var.w = yze.a((currentTimeMillis / 75.0f) + ut5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (ut5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = ut5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        am8 am8Var6 = new am8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (ut5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        wf9 wf9Var = this.d;
        if (wf9Var == null) {
            return;
        }
        wf9Var.postRunnable(new r49(this, runnable, (byte) 14));
    }

    public t11 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public l28 getPainting() {
        return this.c;
    }

    public afc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new sf9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        l28 l28Var = this.c;
        float width = l28Var != null ? getWidth() / l28Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        fsa fsaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-fsaVar.a) / 2.0f, (-fsaVar.b) / 2.0f);
        if (this.y instanceof s11) {
            pia piaVar = this.f;
            piaVar.getClass();
            Matrix matrix2 = new Matrix();
            piaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            ut5 ut5Var = this.e;
            ut5Var.getClass();
            Matrix matrix3 = new Matrix();
            ut5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        wf9 wf9Var = this.d;
        l28Var.y = eue.c(eue.b(wf9Var.n, wf9Var.r), eue.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(t11 t11Var) {
        boolean z = this.y instanceof s11;
        pia piaVar = this.f;
        if (z) {
            piaVar.e();
        }
        this.y = t11Var;
        i();
        this.c.q(this.y);
        t11 t11Var2 = this.y;
        if (t11Var2 instanceof s11) {
            int n = ((s11) t11Var2).n();
            ArrayList arrayList = piaVar.n;
            ArrayList arrayList2 = piaVar.m;
            yf9 yf9Var = piaVar.a;
            if (yf9Var == null || yf9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            piaVar.h = new gia(s11.o(n));
            fsa fsaVar = yf9Var.getPainting().g;
            gia giaVar = piaVar.h;
            float f = fsaVar.a;
            giaVar.b = f / 2.0f;
            float f2 = fsaVar.b;
            giaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            giaVar.e = min;
            giaVar.d = min;
            piaVar.h.f = yf9Var.getCurrentWeight();
            piaVar.h.g = ol.M(32.0f);
            piaVar.h.l = zb8.e(xgc.t0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (piaVar.h.a.n() == 4) {
                gia giaVar2 = piaVar.h;
                float f3 = fsaVar.a / 2.0f;
                giaVar2.d = f3;
                giaVar2.b = f3;
                giaVar2.i = f3 + 1.0f;
                float f4 = fsaVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                giaVar2.c = f6;
                float f7 = f4 / 2.0f;
                giaVar2.j = f7;
                giaVar2.e = f5 * 2.0f;
                giaVar2.k = Math.abs(f6 - f7);
                lia liaVar = new lia(piaVar, b3);
                arrayList2.add(liaVar);
                mia miaVar = new mia(piaVar, liaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(miaVar);
                arrayList.add(miaVar);
                mia miaVar2 = new mia(piaVar, liaVar, b2);
                arrayList2.add(miaVar2);
                arrayList.add(miaVar2);
            }
            if (piaVar.h.a.n() == 0) {
                arrayList2.add(new lia(piaVar, b2));
            }
            byte b4 = 2;
            if (piaVar.h.a.n() == 2) {
                arrayList2.add(new lia(piaVar, b4));
            }
            byte b5 = 3;
            if (piaVar.h.a.n() == 1 || piaVar.h.a.n() == 3) {
                arrayList2.add(new nia(piaVar, piaVar.h, false, false));
                arrayList2.add(new nia(piaVar, piaVar.h, true, false));
                arrayList2.add(new nia(piaVar, piaVar.h, false, true));
                arrayList2.add(new nia(piaVar, piaVar.h, true, true));
                arrayList2.add(new lia(piaVar, b5, objArr == true ? 1 : 0));
            }
            if (piaVar.h.a.n() == 3) {
                gia giaVar3 = piaVar.h;
                giaVar3.i = (giaVar3.d * 0.8f) + giaVar3.b;
                giaVar3.j = (giaVar3.e * 1.2f) + giaVar3.c + giaVar3.f;
                lia liaVar2 = new lia(piaVar, b);
                arrayList2.add(liaVar2);
                liaVar2.b = false;
                arrayList.add(liaVar2);
            }
            piaVar.l = new lia(piaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (piaVar.h.a.n() != 4) {
                piaVar.l.c = false;
            }
            lia liaVar3 = piaVar.l;
            liaVar3.b = false;
            arrayList.add(liaVar3);
            arrayList2.add(piaVar.l);
            yf9Var.getPainting().k(piaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = z00.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof s11) {
            pia piaVar = this.f;
            yf9 yf9Var = piaVar.a;
            gia giaVar = piaVar.h;
            if (giaVar == null || giaVar.f == yf9Var.getCurrentWeight()) {
                return;
            }
            piaVar.h.f = yf9Var.getCurrentWeight();
            yf9Var.getPainting().k(piaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof s11) {
            pia piaVar = this.f;
            if (piaVar.h != null) {
                piaVar.a.getPainting().k(piaVar.h);
            }
        }
    }

    public void setDelegate(xf9 xf9Var) {
        this.a = xf9Var;
    }

    public void setUndoStore(afc afcVar) {
        this.b = afcVar;
    }

    public void g(t11 t11Var) {
    }

    public void setQueue(vq3 vq3Var) {
    }
}
