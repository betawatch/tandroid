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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class xc9 extends TextureView {
    public boolean E;
    public wc9 a;
    public sbc b;
    public final kz7 c;
    public vc9 d;
    public final ar5 e;
    public final pfa f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public w01 y;

    public xc9(Context context, kz7 kz7Var, Bitmap bitmap, Bitmap bitmap2, tl0 tl0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = kz7Var;
        kz7Var.f = this;
        setSurfaceTextureListener(new tc9(this, tl0Var));
        this.e = new ar5(this);
        rc9 rc9Var = new rc9(this, (byte) 0);
        pfa pfaVar = new pfa();
        Paint paint = new Paint(1);
        pfaVar.c = paint;
        Paint paint2 = new Paint(1);
        pfaVar.d = paint2;
        Paint paint3 = new Paint(1);
        pfaVar.e = paint3;
        Paint paint4 = new Paint(1);
        pfaVar.f = paint4;
        Paint paint5 = new Paint(1);
        pfaVar.g = paint5;
        pfaVar.m = new ArrayList();
        pfaVar.n = new ArrayList();
        pfaVar.p = new float[2];
        pfaVar.a = this;
        pfaVar.b = rc9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(gl.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(gl.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(gl.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{gl.M(8.0f), gl.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, TLObject.FLAG_30);
        this.f = pfaVar;
        kz7Var.a = new ui4((Object) this, (byte) 29);
    }

    public final void a() {
        rc9 rc9Var = new rc9(this, (byte) 2);
        ar5 ar5Var = this.e;
        ar5Var.g = new xi8(ar5Var.a.getPainting().g.a, 0.0d, 1.0d);
        ar5Var.l = true;
        ar5Var.a(new s01(), false, rc9Var);
    }

    public final void b() {
        xc9 xc9Var;
        pfa pfaVar = this.f;
        if (pfaVar == null || (xc9Var = pfaVar.a) == null || xc9Var.getPainting() == null || pfaVar.h == null) {
            return;
        }
        kz7 painting = xc9Var.getPainting();
        painting.f.f(new hz7(painting, (byte) 0));
        pfaVar.m.clear();
        pfaVar.n.clear();
        pfaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof v01) {
            this.f.e();
        }
        vc9 vc9Var = this.d;
        if (vc9Var == null || !vc9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            vc9Var.postRunnable(new qz6(vc9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            yc4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof v01) {
            pfa pfaVar = this.f;
            Paint paint = pfaVar.c;
            ArrayList arrayList = pfaVar.m;
            xc9 xc9Var = pfaVar.a;
            if (xc9Var == null || xc9Var.getPainting() == null) {
                return;
            }
            cpa cpaVar = xc9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                ofa ofaVar = (ofa) arrayList.get(i);
                if (ofaVar.c && !ofaVar.b) {
                    pfaVar.b(canvas, cpaVar, ofaVar);
                }
            }
            gfa gfaVar = pfaVar.h;
            if (gfaVar != null && gfaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (pfaVar.h.b / cpaVar.a) * canvas.getWidth(), (pfaVar.h.c / cpaVar.b) * canvas.getHeight());
            }
            gfa gfaVar2 = pfaVar.h;
            if (gfaVar2 == null || gfaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (pfaVar.h.b / cpaVar.a), canvas.getHeight() * (pfaVar.h.c / cpaVar.b), canvas.getWidth() * (pfaVar.h.i / cpaVar.a), canvas.getHeight() * (pfaVar.h.j / cpaVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (pfaVar.h.d / cpaVar.a), canvas2.getHeight() * (pfaVar.h.e / cpaVar.b), canvas2.getWidth() * (pfaVar.h.i / cpaVar.a), canvas2.getHeight() * (pfaVar.h.j / cpaVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ofa ofaVar2 = (ofa) arrayList.get(i2);
                if (ofaVar2.c && ofaVar2.b) {
                    pfaVar.b(canvas2, cpaVar, ofaVar2);
                }
            }
            gfa gfaVar3 = pfaVar.h;
            if (gfaVar3 == null || gfaVar3.h == 0.0f) {
                return;
            }
            canvas2.restore();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x024e, code lost:
    
        if (((r7 - java.lang.Math.min(r0.d, r0.e)) - (r1.h.f / 2.0f)) >= gl.M(30.0f)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0212, code lost:
    
        if (r5 < gl.M(r34)) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:296:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v52 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(MotionEvent motionEvent) {
        vc9 vc9Var;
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
        if (motionEvent.getPointerCount() > 1 || (vc9Var = this.d) == null || !vc9Var.f || !vc9Var.h) {
            return;
        }
        ofa ofaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b2 = 2;
        Object[] objArr3 = 0;
        if (this.y instanceof v01) {
            pfa pfaVar = this.f;
            getScaleX();
            ArrayList arrayList = pfaVar.n;
            ArrayList arrayList2 = pfaVar.m;
            rc9 rc9Var = pfaVar.b;
            float[] fArr = pfaVar.p;
            xc9 xc9Var = pfaVar.a;
            if (xc9Var == null || xc9Var.getPainting() == null || pfaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = xc9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            pfaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            rc9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        pfaVar.k = null;
                        return;
                    }
                    return;
                }
                ofa ofaVar2 = pfaVar.k;
                if (ofaVar2 == null) {
                    lfa lfaVar = pfaVar.l;
                    if (lfaVar != null) {
                        if (lfaVar.b) {
                            pfaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + pfaVar.i;
                        lfa lfaVar2 = pfaVar.l;
                        float f7 = f6 - lfaVar2.d;
                        float f8 = (fArr[1] + pfaVar.j) - lfaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            ofa ofaVar3 = (ofa) arrayList.get(i4);
                            ofaVar3.b(ofaVar3.d + f7, ofaVar3.e + f8);
                        }
                    }
                } else {
                    if (ofaVar2.b) {
                        pfaVar.d(false);
                    }
                    pfaVar.k.b(fArr[0] + pfaVar.i, fArr[1] + pfaVar.j);
                }
                xc9Var.getPainting().k(pfaVar.h);
                rc9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                ofa ofaVar4 = (ofa) arrayList2.get(i5);
                if (ofaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (ofaVar4.b) {
                        pfaVar.c(f4, f5, false);
                    }
                    double a = awe.a(ofaVar4.d, ofaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < gl.M(40.0f) && (ofaVar == null || a < d)) {
                        ofaVar = ofaVar4;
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
            pfaVar.c(f4, f5, false);
            if (ofaVar == null) {
                gfa gfaVar = pfaVar.h;
                if (gfaVar != null) {
                    if (gfaVar.a.n() == 0 || pfaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - pfaVar.h.c, 2.0d) + Math.pow(f - pfaVar.h.b, 2.0d));
                        gfa gfaVar2 = pfaVar.h;
                    } else if (pfaVar.h.a.n() == i6 || pfaVar.h.a.n() == 3) {
                        gfa gfaVar3 = pfaVar.h;
                        float f9 = gfaVar3.b;
                        float f10 = gfaVar3.d;
                        float f11 = gfaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = gfaVar3.c;
                        float f14 = gfaVar3.e;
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
                        if (pfaVar.h.a.n() == 3) {
                            gfa gfaVar4 = pfaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, pfa.a(f4, f5, gfaVar4.b, gfaVar4.c, gfaVar4.i, gfaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (pfaVar.h.a.n() == 4) {
                        cpa cpaVar = xc9Var.getPainting().g;
                        gfa gfaVar5 = pfaVar.h;
                        float a2 = pfa.a(f4, f5, gfaVar5.b, gfaVar5.c, gfaVar5.i, gfaVar5.j);
                        gfa gfaVar6 = pfaVar.h;
                        if (Math.min(a2, pfa.a(f4, f5, gfaVar6.d, gfaVar6.e, gfaVar6.i, gfaVar6.j)) - (pfaVar.h.f / 2.0f) < Math.min(cpaVar.a, cpaVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                pfaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            pfaVar.k = ofaVar;
            if (ofaVar != null) {
                if (ofaVar.b) {
                    pfaVar.c(f, f2, false);
                }
                ofa ofaVar5 = pfaVar.k;
                pfaVar.i = ofaVar5.d - fArr[0];
                pfaVar.j = ofaVar5.e - fArr[1];
                return;
            }
            lfa lfaVar3 = pfaVar.l;
            if (lfaVar3 != null) {
                if (lfaVar3.b) {
                    pfaVar.c(f, f2, false);
                }
                lfa lfaVar4 = pfaVar.l;
                pfaVar.i = lfaVar4.d - fArr[0];
                pfaVar.j = lfaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final ar5 ar5Var = this.e;
        float scaleX = getScaleX();
        if (ar5Var.x != null || ar5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = ar5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = ar5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        ar5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - ar5Var.v;
        ar5Var.w = bwe.a(ar5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (ar5Var.a.getCurrentBrush() != null && (ar5Var.a.getCurrentBrush() instanceof p01)) {
            ar5Var.w = 1.0f - ar5Var.w;
        }
        ar5Var.v = System.currentTimeMillis();
        float f18 = ar5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, ar5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (ar5Var.a.getCurrentBrush() != null) {
                    f18 = (gl.S1(ar5Var.a.getCurrentBrush().i(), 1.0f, bwe.a(ar5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = ar5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                xi8 xi8Var = new xi8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (ar5Var.z) {
                            ar5Var.z = false;
                            return;
                        }
                        ar5Var.l = false;
                        ar5Var.s.c();
                        gl.r(ar5Var.y);
                        kz7 painting = ar5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!ar5Var.e) {
                                wc9 wc9Var = ar5Var.a.a;
                                if (wc9Var == null || wc9Var.E()) {
                                    xi8Var.d = true;
                                    h38 h38Var = new h38();
                                    Vector vector = new Vector();
                                    h38Var.b = vector;
                                    vector.add(xi8Var);
                                    ar5Var.b(h38Var);
                                }
                                ar5Var.n = 0;
                            } else if (ar5Var.n > 0) {
                                ar5Var.c(true, ar5Var.a.getCurrentBrush().i());
                                if (ar5Var.a.getCurrentBrush() instanceof p01) {
                                    final float f19 = ar5Var.k;
                                    final xi8 xi8Var2 = ar5Var.m[ar5Var.n - 1];
                                    xi8 xi8Var3 = ar5Var.h;
                                    double d9 = xi8Var3 == null ? d8 : xi8Var3.c;
                                    final float currentWeight = ar5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = ar5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ar5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: wq5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            ar5 ar5Var2 = ar5.this;
                                            ar5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            xi8 xi8Var4 = xi8Var2;
                                            double d12 = xi8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = xi8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            ar5Var2.b(new h38(new xi8[]{new xi8(d16, d19, d20), new xi8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = xi8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            ar5Var2.b(new h38(new xi8[]{new xi8((d23 * d24) + d22, (d24 * d25) + d17, d20), new xi8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                yw0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    ar5Var.r.addListener(new yd5(ar5Var, b2));
                                    ar5Var.r.setDuration(240L);
                                    ar5Var.r.setInterpolator(t43.h);
                                    ar5Var.r.start();
                                }
                            }
                            ar5Var.a.getPainting().c(null, ar5Var.a.getCurrentColor(), true, new xq5(ar5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b3 = 1;
                            ofFloat2.addUpdateListener(new fz7(painting, b3));
                            painting.L.addListener(new jz7(painting, b3));
                            painting.L.setInterpolator(t43.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            yw0.n.a();
                        }
                        ar5Var.n = 0;
                        ar5Var.o = 0;
                        ar5Var.j = false;
                        ar5Var.b = false;
                        ar5Var.p = 0.0d;
                        ar5Var.q = 0.0d;
                        wc9 wc9Var2 = ar5Var.a.a;
                        if (wc9Var2 != null) {
                            wc9Var2.O();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (ar5Var.z) {
                                ar5Var.z = false;
                                return;
                            }
                            ar5Var.l = false;
                            ar5Var.s.c();
                            kz7 painting2 = ar5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new gz7(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            gl.r(ar5Var.y);
                            kz7 painting3 = ar5Var.a.getPainting();
                            painting3.f.f(new hz7(painting3, b));
                            ar5Var.n = 0;
                            ar5Var.o = 0;
                            ar5Var.j = false;
                            ar5Var.b = false;
                            ar5Var.p = 0.0d;
                            ar5Var.q = 0.0d;
                            w01 w01Var = ar5Var.A;
                            if (w01Var != null) {
                                ar5Var.a.g(w01Var);
                                ar5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (ar5Var.z) {
                    if (!ar5Var.b) {
                        ar5Var.b = true;
                        ar5Var.e = false;
                        ar5Var.c = true;
                        ar5Var.g = xi8Var;
                        ar5Var.d = System.currentTimeMillis();
                        ar5Var.m[0] = xi8Var;
                        ar5Var.n = 1;
                        ar5Var.o = 1;
                        ar5Var.j = false;
                        ar5Var.f = true;
                        ar5Var.l = true;
                        gl.e3(ar5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = xi8Var.a(ar5Var.g);
                    if (a3 >= gl.M(5.0f) / scaleX) {
                        if (ar5Var.l && (a3 > gl.M(6.0f) / scaleX || ar5Var.n > 4)) {
                            ar5Var.l = false;
                            gl.r(ar5Var.y);
                        }
                        if (!ar5Var.e) {
                            wc9 wc9Var3 = ar5Var.a.a;
                            if (wc9Var3 != null) {
                                wc9Var3.R();
                            }
                            ar5Var.e = true;
                            if (z && (ar5Var.a.getCurrentBrush() instanceof u01)) {
                                ar5Var.A = ar5Var.a.getCurrentBrush();
                                ar5Var.a.g((w01) dp1.m(1, w01.a));
                            }
                        }
                        ar5Var.m[ar5Var.n] = xi8Var;
                        if (ar5Var.a.getPainting() == null || !ar5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - ar5Var.d > 3000) {
                                ar5Var.s.c();
                                kz7 painting4 = ar5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new gz7(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((ar5Var.a.getCurrentBrush() instanceof u01) || (ar5Var.a.getCurrentBrush() instanceof r01)) {
                                kfa kfaVar = ar5Var.s;
                                boolean z3 = a3 > ((float) gl.M(6.0f)) / scaleX;
                                synchronized (kfaVar) {
                                    kfaVar.b.add(new ifa(d6, d7));
                                    z2 = kfaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    ep3 ep3Var = kfa.m;
                                    hfa hfaVar = kfaVar.l;
                                    AtomicBoolean atomicBoolean = kfaVar.k;
                                    if (!kfaVar.j.get()) {
                                        if (atomicBoolean.get() && !kfaVar.d && z3) {
                                            ep3Var.cancelRunnable(hfaVar);
                                            ep3Var.postRunnable(hfaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            ep3Var.postRunnable(hfaVar, 150L);
                                            i = ar5Var.n + r5;
                                            ar5Var.n = i;
                                            ar5Var.o += r5;
                                            if (i == 3) {
                                                xi8[] xi8VarArr = ar5Var.m;
                                                xi8 xi8Var4 = xi8VarArr[2];
                                                double d11 = xi8Var4.b;
                                                xi8 xi8Var5 = xi8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - xi8Var5.b, xi8Var4.a - xi8Var5.a);
                                                if (ar5Var.j) {
                                                    float a4 = bwe.a(a3 / (gl.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = ar5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        ar5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), km8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    ar5Var.k = atan2;
                                                    ar5Var.j = r5;
                                                }
                                                ar5Var.c(false, ar5Var.a.getCurrentBrush().i());
                                            }
                                            ar5Var.g = xi8Var;
                                            if (a3 > gl.M(8.0f) / scaleX) {
                                                ar5Var.h = xi8Var;
                                            }
                                            ar5Var.w = bwe.a((currentTimeMillis / 75.0f) + ar5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = ar5Var.n + r5;
                        ar5Var.n = i;
                        ar5Var.o += r5;
                        if (i == 3) {
                        }
                        ar5Var.g = xi8Var;
                        if (a3 > gl.M(8.0f) / scaleX) {
                        }
                        ar5Var.w = bwe.a((currentTimeMillis / 75.0f) + ar5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (ar5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = ar5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        xi8 xi8Var6 = new xi8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (ar5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        vc9 vc9Var = this.d;
        if (vc9Var == null) {
            return;
        }
        vc9Var.postRunnable(new v19(this, runnable, (byte) 12));
    }

    public w01 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public kz7 getPainting() {
        return this.c;
    }

    public sbc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new rc9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        kz7 kz7Var = this.c;
        float width = kz7Var != null ? getWidth() / kz7Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        cpa cpaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-cpaVar.a) / 2.0f, (-cpaVar.b) / 2.0f);
        if (this.y instanceof v01) {
            pfa pfaVar = this.f;
            pfaVar.getClass();
            Matrix matrix2 = new Matrix();
            pfaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            ar5 ar5Var = this.e;
            ar5Var.getClass();
            Matrix matrix3 = new Matrix();
            ar5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        vc9 vc9Var = this.d;
        kz7Var.y = dqe.c(dqe.b(vc9Var.n, vc9Var.r), dqe.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(w01 w01Var) {
        boolean z = this.y instanceof v01;
        pfa pfaVar = this.f;
        if (z) {
            pfaVar.e();
        }
        this.y = w01Var;
        i();
        this.c.q(this.y);
        w01 w01Var2 = this.y;
        if (w01Var2 instanceof v01) {
            int n = ((v01) w01Var2).n();
            ArrayList arrayList = pfaVar.n;
            ArrayList arrayList2 = pfaVar.m;
            xc9 xc9Var = pfaVar.a;
            if (xc9Var == null || xc9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            pfaVar.h = new gfa(v01.o(n));
            cpa cpaVar = xc9Var.getPainting().g;
            gfa gfaVar = pfaVar.h;
            float f = cpaVar.a;
            gfaVar.b = f / 2.0f;
            float f2 = cpaVar.b;
            gfaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            gfaVar.e = min;
            gfaVar.d = min;
            pfaVar.h.f = xc9Var.getCurrentWeight();
            pfaVar.h.g = gl.M(32.0f);
            pfaVar.h.l = y88.e(pdc.t0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (pfaVar.h.a.n() == 4) {
                gfa gfaVar2 = pfaVar.h;
                float f3 = cpaVar.a / 2.0f;
                gfaVar2.d = f3;
                gfaVar2.b = f3;
                gfaVar2.i = f3 + 1.0f;
                float f4 = cpaVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                gfaVar2.c = f6;
                float f7 = f4 / 2.0f;
                gfaVar2.j = f7;
                gfaVar2.e = f5 * 2.0f;
                gfaVar2.k = Math.abs(f6 - f7);
                lfa lfaVar = new lfa(pfaVar, b3);
                arrayList2.add(lfaVar);
                mfa mfaVar = new mfa(pfaVar, lfaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(mfaVar);
                arrayList.add(mfaVar);
                mfa mfaVar2 = new mfa(pfaVar, lfaVar, b2);
                arrayList2.add(mfaVar2);
                arrayList.add(mfaVar2);
            }
            if (pfaVar.h.a.n() == 0) {
                arrayList2.add(new lfa(pfaVar, b2));
            }
            byte b4 = 2;
            if (pfaVar.h.a.n() == 2) {
                arrayList2.add(new lfa(pfaVar, b4));
            }
            byte b5 = 3;
            if (pfaVar.h.a.n() == 1 || pfaVar.h.a.n() == 3) {
                arrayList2.add(new nfa(pfaVar, pfaVar.h, false, false));
                arrayList2.add(new nfa(pfaVar, pfaVar.h, true, false));
                arrayList2.add(new nfa(pfaVar, pfaVar.h, false, true));
                arrayList2.add(new nfa(pfaVar, pfaVar.h, true, true));
                arrayList2.add(new lfa(pfaVar, b5, objArr == true ? 1 : 0));
            }
            if (pfaVar.h.a.n() == 3) {
                gfa gfaVar3 = pfaVar.h;
                gfaVar3.i = (gfaVar3.d * 0.8f) + gfaVar3.b;
                gfaVar3.j = (gfaVar3.e * 1.2f) + gfaVar3.c + gfaVar3.f;
                lfa lfaVar2 = new lfa(pfaVar, b);
                arrayList2.add(lfaVar2);
                lfaVar2.b = false;
                arrayList.add(lfaVar2);
            }
            pfaVar.l = new lfa(pfaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (pfaVar.h.a.n() != 4) {
                pfaVar.l.c = false;
            }
            lfa lfaVar3 = pfaVar.l;
            lfaVar3.b = false;
            arrayList.add(lfaVar3);
            arrayList2.add(pfaVar.l);
            xc9Var.getPainting().k(pfaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = b00.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof v01) {
            pfa pfaVar = this.f;
            xc9 xc9Var = pfaVar.a;
            gfa gfaVar = pfaVar.h;
            if (gfaVar == null || gfaVar.f == xc9Var.getCurrentWeight()) {
                return;
            }
            pfaVar.h.f = xc9Var.getCurrentWeight();
            xc9Var.getPainting().k(pfaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof v01) {
            pfa pfaVar = this.f;
            if (pfaVar.h != null) {
                pfaVar.a.getPainting().k(pfaVar.h);
            }
        }
    }

    public void setDelegate(wc9 wc9Var) {
        this.a = wc9Var;
    }

    public void setUndoStore(sbc sbcVar) {
        this.b = sbcVar;
    }

    public void g(w01 w01Var) {
    }

    public void setQueue(ep3 ep3Var) {
    }
}
