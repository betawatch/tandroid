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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class zr9 extends TextureView {
    public boolean H;
    public yr9 a;
    public lde b;
    public final ce8 c;
    public xr9 d;
    public final h26 e;
    public final tva f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public p31 y;

    public zr9(Context context, ce8 ce8Var, Bitmap bitmap, Bitmap bitmap2, po0 po0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = ce8Var;
        ce8Var.f = this;
        setSurfaceTextureListener(new vr9(this, po0Var));
        this.e = new h26(this);
        tr9 tr9Var = new tr9(this, (byte) 0);
        tva tvaVar = new tva();
        Paint paint = new Paint(1);
        tvaVar.c = paint;
        Paint paint2 = new Paint(1);
        tvaVar.d = paint2;
        Paint paint3 = new Paint(1);
        tvaVar.e = paint3;
        Paint paint4 = new Paint(1);
        tvaVar.f = paint4;
        Paint paint5 = new Paint(1);
        tvaVar.g = paint5;
        tvaVar.m = new ArrayList();
        tvaVar.n = new ArrayList();
        tvaVar.p = new float[2];
        tvaVar.a = this;
        tvaVar.b = tr9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(an.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(an.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(an.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{an.M(8.0f), an.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, TLObject.FLAG_30);
        this.f = tvaVar;
        ce8Var.a = new c89(this, (byte) 5);
    }

    public final void a() {
        tr9 tr9Var = new tr9(this, (byte) 2);
        h26 h26Var = this.e;
        h26Var.g = new rx8(h26Var.a.getPainting().g.a, 0.0d, 1.0d);
        h26Var.l = true;
        h26Var.a(new l31(), false, tr9Var);
    }

    public final void b() {
        zr9 zr9Var;
        tva tvaVar = this.f;
        if (tvaVar == null || (zr9Var = tvaVar.a) == null || zr9Var.getPainting() == null || tvaVar.h == null) {
            return;
        }
        ce8 painting = zr9Var.getPainting();
        painting.f.f(new zd8(painting, (byte) 0));
        tvaVar.m.clear();
        tvaVar.n.clear();
        tvaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof o31) {
            this.f.e();
        }
        xr9 xr9Var = this.d;
        if (xr9Var == null || !xr9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            xr9Var.postRunnable(new ob7(xr9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof o31) {
            tva tvaVar = this.f;
            Paint paint = tvaVar.c;
            ArrayList arrayList = tvaVar.m;
            zr9 zr9Var = tvaVar.a;
            if (zr9Var == null || zr9Var.getPainting() == null) {
                return;
            }
            v5b v5bVar = zr9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                sva svaVar = (sva) arrayList.get(i);
                if (svaVar.c && !svaVar.b) {
                    tvaVar.b(canvas, v5bVar, svaVar);
                }
            }
            kva kvaVar = tvaVar.h;
            if (kvaVar != null && kvaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (tvaVar.h.b / v5bVar.a) * canvas.getWidth(), (tvaVar.h.c / v5bVar.b) * canvas.getHeight());
            }
            kva kvaVar2 = tvaVar.h;
            if (kvaVar2 == null || kvaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (tvaVar.h.b / v5bVar.a), canvas.getHeight() * (tvaVar.h.c / v5bVar.b), canvas.getWidth() * (tvaVar.h.i / v5bVar.a), canvas.getHeight() * (tvaVar.h.j / v5bVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (tvaVar.h.d / v5bVar.a), canvas2.getHeight() * (tvaVar.h.e / v5bVar.b), canvas2.getWidth() * (tvaVar.h.i / v5bVar.a), canvas2.getHeight() * (tvaVar.h.j / v5bVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                sva svaVar2 = (sva) arrayList.get(i2);
                if (svaVar2.c && svaVar2.b) {
                    tvaVar.b(canvas2, v5bVar, svaVar2);
                }
            }
            kva kvaVar3 = tvaVar.h;
            if (kvaVar3 == null || kvaVar3.h == 0.0f) {
                return;
            }
            canvas2.restore();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x024e, code lost:
    
        if (((r7 - java.lang.Math.min(r0.d, r0.e)) - (r1.h.f / 2.0f)) >= an.M(30.0f)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0212, code lost:
    
        if (r5 < an.M(r34)) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:296:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v52 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(MotionEvent motionEvent) {
        xr9 xr9Var;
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
        if (motionEvent.getPointerCount() > 1 || (xr9Var = this.d) == null || !xr9Var.f || !xr9Var.h) {
            return;
        }
        sva svaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof o31) {
            tva tvaVar = this.f;
            getScaleX();
            ArrayList arrayList = tvaVar.n;
            ArrayList arrayList2 = tvaVar.m;
            tr9 tr9Var = tvaVar.b;
            float[] fArr = tvaVar.p;
            zr9 zr9Var = tvaVar.a;
            if (zr9Var == null || zr9Var.getPainting() == null || tvaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = zr9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            tvaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            tr9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        tvaVar.k = null;
                        return;
                    }
                    return;
                }
                sva svaVar2 = tvaVar.k;
                if (svaVar2 == null) {
                    pva pvaVar = tvaVar.l;
                    if (pvaVar != null) {
                        if (pvaVar.b) {
                            tvaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + tvaVar.i;
                        pva pvaVar2 = tvaVar.l;
                        float f7 = f6 - pvaVar2.d;
                        float f8 = (fArr[1] + tvaVar.j) - pvaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            sva svaVar3 = (sva) arrayList.get(i4);
                            svaVar3.b(svaVar3.d + f7, svaVar3.e + f8);
                        }
                    }
                } else {
                    if (svaVar2.b) {
                        tvaVar.d(false);
                    }
                    tvaVar.k.b(fArr[0] + tvaVar.i, fArr[1] + tvaVar.j);
                }
                zr9Var.getPainting().k(tvaVar.h);
                tr9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                sva svaVar4 = (sva) arrayList2.get(i5);
                if (svaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (svaVar4.b) {
                        tvaVar.c(f4, f5, false);
                    }
                    double a = w0h.a(svaVar4.d, svaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < an.M(40.0f) && (svaVar == null || a < d)) {
                        svaVar = svaVar4;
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
            tvaVar.c(f4, f5, false);
            if (svaVar == null) {
                kva kvaVar = tvaVar.h;
                if (kvaVar != null) {
                    if (kvaVar.a.n() == 0 || tvaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - tvaVar.h.c, 2.0d) + Math.pow(f - tvaVar.h.b, 2.0d));
                        kva kvaVar2 = tvaVar.h;
                    } else if (tvaVar.h.a.n() == i6 || tvaVar.h.a.n() == 3) {
                        kva kvaVar3 = tvaVar.h;
                        float f9 = kvaVar3.b;
                        float f10 = kvaVar3.d;
                        float f11 = kvaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = kvaVar3.c;
                        float f14 = kvaVar3.e;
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
                        if (tvaVar.h.a.n() == 3) {
                            kva kvaVar4 = tvaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, tva.a(f4, f5, kvaVar4.b, kvaVar4.c, kvaVar4.i, kvaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (tvaVar.h.a.n() == 4) {
                        v5b v5bVar = zr9Var.getPainting().g;
                        kva kvaVar5 = tvaVar.h;
                        float a2 = tva.a(f4, f5, kvaVar5.b, kvaVar5.c, kvaVar5.i, kvaVar5.j);
                        kva kvaVar6 = tvaVar.h;
                        if (Math.min(a2, tva.a(f4, f5, kvaVar6.d, kvaVar6.e, kvaVar6.i, kvaVar6.j)) - (tvaVar.h.f / 2.0f) < Math.min(v5bVar.a, v5bVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                tvaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            tvaVar.k = svaVar;
            if (svaVar != null) {
                if (svaVar.b) {
                    tvaVar.c(f, f2, false);
                }
                sva svaVar5 = tvaVar.k;
                tvaVar.i = svaVar5.d - fArr[0];
                tvaVar.j = svaVar5.e - fArr[1];
                return;
            }
            pva pvaVar3 = tvaVar.l;
            if (pvaVar3 != null) {
                if (pvaVar3.b) {
                    tvaVar.c(f, f2, false);
                }
                pva pvaVar4 = tvaVar.l;
                tvaVar.i = pvaVar4.d - fArr[0];
                tvaVar.j = pvaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final h26 h26Var = this.e;
        float scaleX = getScaleX();
        if (h26Var.x != null || h26Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = h26Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = h26Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        h26Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - h26Var.v;
        h26Var.w = x0h.a(h26Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (h26Var.a.getCurrentBrush() != null && (h26Var.a.getCurrentBrush() instanceof i31)) {
            h26Var.w = 1.0f - h26Var.w;
        }
        h26Var.v = System.currentTimeMillis();
        float f18 = h26Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, h26.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (h26Var.a.getCurrentBrush() != null) {
                    f18 = (an.V1(h26Var.a.getCurrentBrush().i(), 1.0f, x0h.a(h26Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = h26Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                rx8 rx8Var = new rx8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (h26Var.z) {
                            h26Var.z = false;
                            return;
                        }
                        h26Var.l = false;
                        h26Var.s.c();
                        an.r(h26Var.y);
                        ce8 painting = h26Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!h26Var.e) {
                                yr9 yr9Var = h26Var.a.a;
                                if (yr9Var == null || yr9Var.T()) {
                                    rx8Var.d = true;
                                    ai8 ai8Var = new ai8();
                                    Vector vector = new Vector();
                                    ai8Var.b = vector;
                                    vector.add(rx8Var);
                                    h26Var.b(ai8Var);
                                }
                                h26Var.n = 0;
                            } else if (h26Var.n > 0) {
                                h26Var.c(true, h26Var.a.getCurrentBrush().i());
                                if (h26Var.a.getCurrentBrush() instanceof i31) {
                                    final float f19 = h26Var.k;
                                    final rx8 rx8Var2 = h26Var.m[h26Var.n - 1];
                                    rx8 rx8Var3 = h26Var.h;
                                    double d9 = rx8Var3 == null ? d8 : rx8Var3.c;
                                    final float currentWeight = h26Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = h26Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    h26Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d26
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            h26 h26Var2 = h26.this;
                                            h26Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            rx8 rx8Var4 = rx8Var2;
                                            double d12 = rx8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = rx8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            h26Var2.b(new ai8(new rx8[]{new rx8(d16, d19, d20), new rx8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = rx8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            h26Var2.b(new ai8(new rx8[]{new rx8((d23 * d24) + d22, (d24 * d25) + d17, d20), new rx8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                oz0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    h26Var.r.addListener(new jo4((Object) h26Var, (byte) 14));
                                    h26Var.r.setDuration(240L);
                                    h26Var.r.setInterpolator(d93.h);
                                    h26Var.r.start();
                                }
                            }
                            h26Var.a.getPainting().c(null, h26Var.a.getCurrentColor(), true, new e26(h26Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new xd8(painting, b2));
                            painting.L.addListener(new be8(painting, b2));
                            painting.L.setInterpolator(d93.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            oz0.n.a();
                        }
                        h26Var.n = 0;
                        h26Var.o = 0;
                        h26Var.j = false;
                        h26Var.b = false;
                        h26Var.p = 0.0d;
                        h26Var.q = 0.0d;
                        yr9 yr9Var2 = h26Var.a.a;
                        if (yr9Var2 != null) {
                            yr9Var2.B0();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (h26Var.z) {
                                h26Var.z = false;
                                return;
                            }
                            h26Var.l = false;
                            h26Var.s.c();
                            ce8 painting2 = h26Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new yd8(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            an.r(h26Var.y);
                            ce8 painting3 = h26Var.a.getPainting();
                            painting3.f.f(new zd8(painting3, b));
                            h26Var.n = 0;
                            h26Var.o = 0;
                            h26Var.j = false;
                            h26Var.b = false;
                            h26Var.p = 0.0d;
                            h26Var.q = 0.0d;
                            p31 p31Var = h26Var.A;
                            if (p31Var != null) {
                                h26Var.a.g(p31Var);
                                h26Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (h26Var.z) {
                    if (!h26Var.b) {
                        h26Var.b = true;
                        h26Var.e = false;
                        h26Var.c = true;
                        h26Var.g = rx8Var;
                        h26Var.d = System.currentTimeMillis();
                        h26Var.m[0] = rx8Var;
                        h26Var.n = 1;
                        h26Var.o = 1;
                        h26Var.j = false;
                        h26Var.f = true;
                        h26Var.l = true;
                        an.i3(h26Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = rx8Var.a(h26Var.g);
                    if (a3 >= an.M(5.0f) / scaleX) {
                        if (h26Var.l && (a3 > an.M(6.0f) / scaleX || h26Var.n > 4)) {
                            h26Var.l = false;
                            an.r(h26Var.y);
                        }
                        if (!h26Var.e) {
                            yr9 yr9Var3 = h26Var.a.a;
                            if (yr9Var3 != null) {
                                yr9Var3.L0();
                            }
                            h26Var.e = true;
                            if (z && (h26Var.a.getCurrentBrush() instanceof n31)) {
                                h26Var.A = h26Var.a.getCurrentBrush();
                                h26Var.a.g((p31) xr1.n(1, p31.a));
                            }
                        }
                        h26Var.m[h26Var.n] = rx8Var;
                        if (h26Var.a.getPainting() == null || !h26Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - h26Var.d > 3000) {
                                h26Var.s.c();
                                ce8 painting4 = h26Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new yd8(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((h26Var.a.getCurrentBrush() instanceof n31) || (h26Var.a.getCurrentBrush() instanceof k31)) {
                                ova ovaVar = h26Var.s;
                                boolean z3 = a3 > ((float) an.M(6.0f)) / scaleX;
                                synchronized (ovaVar) {
                                    ovaVar.b.add(new mva(d6, d7));
                                    z2 = ovaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    kv3 kv3Var = ova.m;
                                    lva lvaVar = ovaVar.l;
                                    AtomicBoolean atomicBoolean = ovaVar.k;
                                    if (!ovaVar.j.get()) {
                                        if (atomicBoolean.get() && !ovaVar.d && z3) {
                                            kv3Var.cancelRunnable(lvaVar);
                                            kv3Var.postRunnable(lvaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            kv3Var.postRunnable(lvaVar, 150L);
                                            i = h26Var.n + r5;
                                            h26Var.n = i;
                                            h26Var.o += r5;
                                            if (i == 3) {
                                                rx8[] rx8VarArr = h26Var.m;
                                                rx8 rx8Var4 = rx8VarArr[2];
                                                double d11 = rx8Var4.b;
                                                rx8 rx8Var5 = rx8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - rx8Var5.b, rx8Var4.a - rx8Var5.a);
                                                if (h26Var.j) {
                                                    float a4 = x0h.a(a3 / (an.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = h26Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        h26Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), g19.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    h26Var.k = atan2;
                                                    h26Var.j = r5;
                                                }
                                                h26Var.c(false, h26Var.a.getCurrentBrush().i());
                                            }
                                            h26Var.g = rx8Var;
                                            if (a3 > an.M(8.0f) / scaleX) {
                                                h26Var.h = rx8Var;
                                            }
                                            h26Var.w = x0h.a((currentTimeMillis / 75.0f) + h26Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = h26Var.n + r5;
                        h26Var.n = i;
                        h26Var.o += r5;
                        if (i == 3) {
                        }
                        h26Var.g = rx8Var;
                        if (a3 > an.M(8.0f) / scaleX) {
                        }
                        h26Var.w = x0h.a((currentTimeMillis / 75.0f) + h26Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (h26Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = h26Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        rx8 rx8Var6 = new rx8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (h26Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        xr9 xr9Var = this.d;
        if (xr9Var == null) {
            return;
        }
        xr9Var.postRunnable(new wg9(this, runnable, (byte) 15));
    }

    public p31 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public ce8 getPainting() {
        return this.c;
    }

    public lde getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.H = true;
        if (this.d != null) {
            f(new tr9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        ce8 ce8Var = this.c;
        float width = ce8Var != null ? getWidth() / ce8Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        v5b v5bVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-v5bVar.a) / 2.0f, (-v5bVar.b) / 2.0f);
        if (this.y instanceof o31) {
            tva tvaVar = this.f;
            tvaVar.getClass();
            Matrix matrix2 = new Matrix();
            tvaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            h26 h26Var = this.e;
            h26Var.getClass();
            Matrix matrix3 = new Matrix();
            h26Var.t = matrix3;
            matrix.invert(matrix3);
        }
        xr9 xr9Var = this.d;
        ce8Var.y = lvg.c(lvg.b(xr9Var.n, xr9Var.r), lvg.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(p31 p31Var) {
        boolean z = this.y instanceof o31;
        tva tvaVar = this.f;
        if (z) {
            tvaVar.e();
        }
        this.y = p31Var;
        i();
        this.c.q(this.y);
        p31 p31Var2 = this.y;
        if (p31Var2 instanceof o31) {
            int n = ((o31) p31Var2).n();
            ArrayList arrayList = tvaVar.n;
            ArrayList arrayList2 = tvaVar.m;
            zr9 zr9Var = tvaVar.a;
            if (zr9Var == null || zr9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            tvaVar.h = new kva(o31.o(n));
            v5b v5bVar = zr9Var.getPainting().g;
            kva kvaVar = tvaVar.h;
            float f = v5bVar.a;
            kvaVar.b = f / 2.0f;
            float f2 = v5bVar.b;
            kvaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            kvaVar.e = min;
            kvaVar.d = min;
            tvaVar.h.f = zr9Var.getCurrentWeight();
            tvaVar.h.g = an.M(32.0f);
            tvaVar.h.l = rn8.e(mfe.w0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (tvaVar.h.a.n() == 4) {
                kva kvaVar2 = tvaVar.h;
                float f3 = v5bVar.a / 2.0f;
                kvaVar2.d = f3;
                kvaVar2.b = f3;
                kvaVar2.i = f3 + 1.0f;
                float f4 = v5bVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                kvaVar2.c = f6;
                float f7 = f4 / 2.0f;
                kvaVar2.j = f7;
                kvaVar2.e = f5 * 2.0f;
                kvaVar2.k = Math.abs(f6 - f7);
                pva pvaVar = new pva(tvaVar, b3);
                arrayList2.add(pvaVar);
                qva qvaVar = new qva(tvaVar, pvaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(qvaVar);
                arrayList.add(qvaVar);
                qva qvaVar2 = new qva(tvaVar, pvaVar, b2);
                arrayList2.add(qvaVar2);
                arrayList.add(qvaVar2);
            }
            if (tvaVar.h.a.n() == 0) {
                arrayList2.add(new pva(tvaVar, b2));
            }
            byte b4 = 2;
            if (tvaVar.h.a.n() == 2) {
                arrayList2.add(new pva(tvaVar, b4));
            }
            byte b5 = 3;
            if (tvaVar.h.a.n() == 1 || tvaVar.h.a.n() == 3) {
                arrayList2.add(new rva(tvaVar, tvaVar.h, false, false));
                arrayList2.add(new rva(tvaVar, tvaVar.h, true, false));
                arrayList2.add(new rva(tvaVar, tvaVar.h, false, true));
                arrayList2.add(new rva(tvaVar, tvaVar.h, true, true));
                arrayList2.add(new pva(tvaVar, b5, objArr == true ? 1 : 0));
            }
            if (tvaVar.h.a.n() == 3) {
                kva kvaVar3 = tvaVar.h;
                kvaVar3.i = (kvaVar3.d * 0.8f) + kvaVar3.b;
                kvaVar3.j = (kvaVar3.e * 1.2f) + kvaVar3.c + kvaVar3.f;
                pva pvaVar2 = new pva(tvaVar, b);
                arrayList2.add(pvaVar2);
                pvaVar2.b = false;
                arrayList.add(pvaVar2);
            }
            tvaVar.l = new pva(tvaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (tvaVar.h.a.n() != 4) {
                tvaVar.l.c = false;
            }
            pva pvaVar3 = tvaVar.l;
            pvaVar3.b = false;
            arrayList.add(pvaVar3);
            arrayList2.add(tvaVar.l);
            zr9Var.getPainting().k(tvaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = w50.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof o31) {
            tva tvaVar = this.f;
            zr9 zr9Var = tvaVar.a;
            kva kvaVar = tvaVar.h;
            if (kvaVar == null || kvaVar.f == zr9Var.getCurrentWeight()) {
                return;
            }
            tvaVar.h.f = zr9Var.getCurrentWeight();
            zr9Var.getPainting().k(tvaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof o31) {
            tva tvaVar = this.f;
            if (tvaVar.h != null) {
                tvaVar.a.getPainting().k(tvaVar.h);
            }
        }
    }

    public void setDelegate(yr9 yr9Var) {
        this.a = yr9Var;
    }

    public void setUndoStore(lde ldeVar) {
        this.b = ldeVar;
    }

    public void g(p31 p31Var) {
    }

    public void setQueue(kv3 kv3Var) {
    }
}
