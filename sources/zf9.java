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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class zf9 extends TextureView {
    public boolean E;
    public yf9 a;
    public bfc b;
    public final m28 c;
    public xf9 d;
    public final wt5 e;
    public final qia f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public u11 y;

    public zf9(Context context, m28 m28Var, Bitmap bitmap, Bitmap bitmap2, rm0 rm0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = m28Var;
        m28Var.f = this;
        setSurfaceTextureListener(new vf9(this, rm0Var));
        this.e = new wt5(this);
        tf9 tf9Var = new tf9(this, (byte) 0);
        qia qiaVar = new qia();
        Paint paint = new Paint(1);
        qiaVar.c = paint;
        Paint paint2 = new Paint(1);
        qiaVar.d = paint2;
        Paint paint3 = new Paint(1);
        qiaVar.e = paint3;
        Paint paint4 = new Paint(1);
        qiaVar.f = paint4;
        Paint paint5 = new Paint(1);
        qiaVar.g = paint5;
        qiaVar.m = new ArrayList();
        qiaVar.n = new ArrayList();
        qiaVar.p = new float[2];
        qiaVar.a = this;
        qiaVar.b = tf9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(pl.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(pl.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(pl.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{pl.M(8.0f), pl.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, TLObject.FLAG_30);
        this.f = qiaVar;
        m28Var.a = new yt8(this, (byte) 6);
    }

    public final void a() {
        tf9 tf9Var = new tf9(this, (byte) 2);
        wt5 wt5Var = this.e;
        wt5Var.g = new bm8(wt5Var.a.getPainting().g.a, 0.0d, 1.0d);
        wt5Var.l = true;
        wt5Var.a(new q11(), false, tf9Var);
    }

    public final void b() {
        zf9 zf9Var;
        qia qiaVar = this.f;
        if (qiaVar == null || (zf9Var = qiaVar.a) == null || zf9Var.getPainting() == null || qiaVar.h == null) {
            return;
        }
        m28 painting = zf9Var.getPainting();
        painting.f.f(new j28(painting, (byte) 0));
        qiaVar.m.clear();
        qiaVar.n.clear();
        qiaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof t11) {
            this.f.e();
        }
        xf9 xf9Var = this.d;
        if (xf9Var == null || !xf9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            xf9Var.postRunnable(new k27(xf9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof t11) {
            qia qiaVar = this.f;
            Paint paint = qiaVar.c;
            ArrayList arrayList = qiaVar.m;
            zf9 zf9Var = qiaVar.a;
            if (zf9Var == null || zf9Var.getPainting() == null) {
                return;
            }
            gsa gsaVar = zf9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                pia piaVar = (pia) arrayList.get(i);
                if (piaVar.c && !piaVar.b) {
                    qiaVar.b(canvas, gsaVar, piaVar);
                }
            }
            hia hiaVar = qiaVar.h;
            if (hiaVar != null && hiaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (qiaVar.h.b / gsaVar.a) * canvas.getWidth(), (qiaVar.h.c / gsaVar.b) * canvas.getHeight());
            }
            hia hiaVar2 = qiaVar.h;
            if (hiaVar2 == null || hiaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (qiaVar.h.b / gsaVar.a), canvas.getHeight() * (qiaVar.h.c / gsaVar.b), canvas.getWidth() * (qiaVar.h.i / gsaVar.a), canvas.getHeight() * (qiaVar.h.j / gsaVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (qiaVar.h.d / gsaVar.a), canvas2.getHeight() * (qiaVar.h.e / gsaVar.b), canvas2.getWidth() * (qiaVar.h.i / gsaVar.a), canvas2.getHeight() * (qiaVar.h.j / gsaVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                pia piaVar2 = (pia) arrayList.get(i2);
                if (piaVar2.c && piaVar2.b) {
                    qiaVar.b(canvas2, gsaVar, piaVar2);
                }
            }
            hia hiaVar3 = qiaVar.h;
            if (hiaVar3 == null || hiaVar3.h == 0.0f) {
                return;
            }
            canvas2.restore();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x024e, code lost:
    
        if (((r7 - java.lang.Math.min(r0.d, r0.e)) - (r1.h.f / 2.0f)) >= pl.M(30.0f)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0212, code lost:
    
        if (r5 < pl.M(r34)) goto L88;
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
        xf9 xf9Var;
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
        if (motionEvent.getPointerCount() > 1 || (xf9Var = this.d) == null || !xf9Var.f || !xf9Var.h) {
            return;
        }
        pia piaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof t11) {
            qia qiaVar = this.f;
            getScaleX();
            ArrayList arrayList = qiaVar.n;
            ArrayList arrayList2 = qiaVar.m;
            tf9 tf9Var = qiaVar.b;
            float[] fArr = qiaVar.p;
            zf9 zf9Var = qiaVar.a;
            if (zf9Var == null || zf9Var.getPainting() == null || qiaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = zf9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            qiaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            tf9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        qiaVar.k = null;
                        return;
                    }
                    return;
                }
                pia piaVar2 = qiaVar.k;
                if (piaVar2 == null) {
                    mia miaVar = qiaVar.l;
                    if (miaVar != null) {
                        if (miaVar.b) {
                            qiaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + qiaVar.i;
                        mia miaVar2 = qiaVar.l;
                        float f7 = f6 - miaVar2.d;
                        float f8 = (fArr[1] + qiaVar.j) - miaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            pia piaVar3 = (pia) arrayList.get(i4);
                            piaVar3.b(piaVar3.d + f7, piaVar3.e + f8);
                        }
                    }
                } else {
                    if (piaVar2.b) {
                        qiaVar.d(false);
                    }
                    qiaVar.k.b(fArr[0] + qiaVar.i, fArr[1] + qiaVar.j);
                }
                zf9Var.getPainting().k(qiaVar.h);
                tf9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                pia piaVar4 = (pia) arrayList2.get(i5);
                if (piaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (piaVar4.b) {
                        qiaVar.c(f4, f5, false);
                    }
                    double a = xze.a(piaVar4.d, piaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < pl.M(40.0f) && (piaVar == null || a < d)) {
                        piaVar = piaVar4;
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
            qiaVar.c(f4, f5, false);
            if (piaVar == null) {
                hia hiaVar = qiaVar.h;
                if (hiaVar != null) {
                    if (hiaVar.a.n() == 0 || qiaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - qiaVar.h.c, 2.0d) + Math.pow(f - qiaVar.h.b, 2.0d));
                        hia hiaVar2 = qiaVar.h;
                    } else if (qiaVar.h.a.n() == i6 || qiaVar.h.a.n() == 3) {
                        hia hiaVar3 = qiaVar.h;
                        float f9 = hiaVar3.b;
                        float f10 = hiaVar3.d;
                        float f11 = hiaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = hiaVar3.c;
                        float f14 = hiaVar3.e;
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
                        if (qiaVar.h.a.n() == 3) {
                            hia hiaVar4 = qiaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, qia.a(f4, f5, hiaVar4.b, hiaVar4.c, hiaVar4.i, hiaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (qiaVar.h.a.n() == 4) {
                        gsa gsaVar = zf9Var.getPainting().g;
                        hia hiaVar5 = qiaVar.h;
                        float a2 = qia.a(f4, f5, hiaVar5.b, hiaVar5.c, hiaVar5.i, hiaVar5.j);
                        hia hiaVar6 = qiaVar.h;
                        if (Math.min(a2, qia.a(f4, f5, hiaVar6.d, hiaVar6.e, hiaVar6.i, hiaVar6.j)) - (qiaVar.h.f / 2.0f) < Math.min(gsaVar.a, gsaVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                qiaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            qiaVar.k = piaVar;
            if (piaVar != null) {
                if (piaVar.b) {
                    qiaVar.c(f, f2, false);
                }
                pia piaVar5 = qiaVar.k;
                qiaVar.i = piaVar5.d - fArr[0];
                qiaVar.j = piaVar5.e - fArr[1];
                return;
            }
            mia miaVar3 = qiaVar.l;
            if (miaVar3 != null) {
                if (miaVar3.b) {
                    qiaVar.c(f, f2, false);
                }
                mia miaVar4 = qiaVar.l;
                qiaVar.i = miaVar4.d - fArr[0];
                qiaVar.j = miaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final wt5 wt5Var = this.e;
        float scaleX = getScaleX();
        if (wt5Var.x != null || wt5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = wt5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = wt5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        wt5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - wt5Var.v;
        wt5Var.w = yze.a(wt5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (wt5Var.a.getCurrentBrush() != null && (wt5Var.a.getCurrentBrush() instanceof n11)) {
            wt5Var.w = 1.0f - wt5Var.w;
        }
        wt5Var.v = System.currentTimeMillis();
        float f18 = wt5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, wt5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (wt5Var.a.getCurrentBrush() != null) {
                    f18 = (pl.T1(wt5Var.a.getCurrentBrush().i(), 1.0f, yze.a(wt5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = wt5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                bm8 bm8Var = new bm8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (wt5Var.z) {
                            wt5Var.z = false;
                            return;
                        }
                        wt5Var.l = false;
                        wt5Var.s.c();
                        pl.r(wt5Var.y);
                        m28 painting = wt5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!wt5Var.e) {
                                yf9 yf9Var = wt5Var.a.a;
                                if (yf9Var == null || yf9Var.x()) {
                                    bm8Var.d = true;
                                    j68 j68Var = new j68();
                                    Vector vector = new Vector();
                                    j68Var.b = vector;
                                    vector.add(bm8Var);
                                    wt5Var.b(j68Var);
                                }
                                wt5Var.n = 0;
                            } else if (wt5Var.n > 0) {
                                wt5Var.c(true, wt5Var.a.getCurrentBrush().i());
                                if (wt5Var.a.getCurrentBrush() instanceof n11) {
                                    final float f19 = wt5Var.k;
                                    final bm8 bm8Var2 = wt5Var.m[wt5Var.n - 1];
                                    bm8 bm8Var3 = wt5Var.h;
                                    double d9 = bm8Var3 == null ? d8 : bm8Var3.c;
                                    final float currentWeight = wt5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = wt5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    wt5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: st5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            wt5 wt5Var2 = wt5.this;
                                            wt5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            bm8 bm8Var4 = bm8Var2;
                                            double d12 = bm8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = bm8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            wt5Var2.b(new j68(new bm8[]{new bm8(d16, d19, d20), new bm8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = bm8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            wt5Var2.b(new j68(new bm8[]{new bm8((d23 * d24) + d22, (d24 * d25) + d17, d20), new bm8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                wx0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    wt5Var.r.addListener(new be5((Object) wt5Var, (byte) 4));
                                    wt5Var.r.setDuration(240L);
                                    wt5Var.r.setInterpolator(k63.h);
                                    wt5Var.r.start();
                                }
                            }
                            wt5Var.a.getPainting().c(null, wt5Var.a.getCurrentColor(), true, new tt5(wt5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new h28(painting, b2));
                            painting.L.addListener(new l28(painting, b2));
                            painting.L.setInterpolator(k63.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            wx0.n.a();
                        }
                        wt5Var.n = 0;
                        wt5Var.o = 0;
                        wt5Var.j = false;
                        wt5Var.b = false;
                        wt5Var.p = 0.0d;
                        wt5Var.q = 0.0d;
                        yf9 yf9Var2 = wt5Var.a.a;
                        if (yf9Var2 != null) {
                            yf9Var2.B();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (wt5Var.z) {
                                wt5Var.z = false;
                                return;
                            }
                            wt5Var.l = false;
                            wt5Var.s.c();
                            m28 painting2 = wt5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new i28(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            pl.r(wt5Var.y);
                            m28 painting3 = wt5Var.a.getPainting();
                            painting3.f.f(new j28(painting3, b));
                            wt5Var.n = 0;
                            wt5Var.o = 0;
                            wt5Var.j = false;
                            wt5Var.b = false;
                            wt5Var.p = 0.0d;
                            wt5Var.q = 0.0d;
                            u11 u11Var = wt5Var.A;
                            if (u11Var != null) {
                                wt5Var.a.g(u11Var);
                                wt5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (wt5Var.z) {
                    if (!wt5Var.b) {
                        wt5Var.b = true;
                        wt5Var.e = false;
                        wt5Var.c = true;
                        wt5Var.g = bm8Var;
                        wt5Var.d = System.currentTimeMillis();
                        wt5Var.m[0] = bm8Var;
                        wt5Var.n = 1;
                        wt5Var.o = 1;
                        wt5Var.j = false;
                        wt5Var.f = true;
                        wt5Var.l = true;
                        pl.f3(wt5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = bm8Var.a(wt5Var.g);
                    if (a3 >= pl.M(5.0f) / scaleX) {
                        if (wt5Var.l && (a3 > pl.M(6.0f) / scaleX || wt5Var.n > 4)) {
                            wt5Var.l = false;
                            pl.r(wt5Var.y);
                        }
                        if (!wt5Var.e) {
                            yf9 yf9Var3 = wt5Var.a.a;
                            if (yf9Var3 != null) {
                                yf9Var3.E();
                            }
                            wt5Var.e = true;
                            if (z && (wt5Var.a.getCurrentBrush() instanceof s11)) {
                                wt5Var.A = wt5Var.a.getCurrentBrush();
                                wt5Var.a.g((u11) dq1.n(1, u11.a));
                            }
                        }
                        wt5Var.m[wt5Var.n] = bm8Var;
                        if (wt5Var.a.getPainting() == null || !wt5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - wt5Var.d > 3000) {
                                wt5Var.s.c();
                                m28 painting4 = wt5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new i28(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((wt5Var.a.getCurrentBrush() instanceof s11) || (wt5Var.a.getCurrentBrush() instanceof p11)) {
                                lia liaVar = wt5Var.s;
                                boolean z3 = a3 > ((float) pl.M(6.0f)) / scaleX;
                                synchronized (liaVar) {
                                    liaVar.b.add(new jia(d6, d7));
                                    z2 = liaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    wq3 wq3Var = lia.m;
                                    iia iiaVar = liaVar.l;
                                    AtomicBoolean atomicBoolean = liaVar.k;
                                    if (!liaVar.j.get()) {
                                        if (atomicBoolean.get() && !liaVar.d && z3) {
                                            wq3Var.cancelRunnable(iiaVar);
                                            wq3Var.postRunnable(iiaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            wq3Var.postRunnable(iiaVar, 150L);
                                            i = wt5Var.n + r5;
                                            wt5Var.n = i;
                                            wt5Var.o += r5;
                                            if (i == 3) {
                                                bm8[] bm8VarArr = wt5Var.m;
                                                bm8 bm8Var4 = bm8VarArr[2];
                                                double d11 = bm8Var4.b;
                                                bm8 bm8Var5 = bm8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - bm8Var5.b, bm8Var4.a - bm8Var5.a);
                                                if (wt5Var.j) {
                                                    float a4 = yze.a(a3 / (pl.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = wt5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        wt5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), op8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    wt5Var.k = atan2;
                                                    wt5Var.j = r5;
                                                }
                                                wt5Var.c(false, wt5Var.a.getCurrentBrush().i());
                                            }
                                            wt5Var.g = bm8Var;
                                            if (a3 > pl.M(8.0f) / scaleX) {
                                                wt5Var.h = bm8Var;
                                            }
                                            wt5Var.w = yze.a((currentTimeMillis / 75.0f) + wt5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = wt5Var.n + r5;
                        wt5Var.n = i;
                        wt5Var.o += r5;
                        if (i == 3) {
                        }
                        wt5Var.g = bm8Var;
                        if (a3 > pl.M(8.0f) / scaleX) {
                        }
                        wt5Var.w = yze.a((currentTimeMillis / 75.0f) + wt5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (wt5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = wt5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        bm8 bm8Var6 = new bm8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (wt5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        xf9 xf9Var = this.d;
        if (xf9Var == null) {
            return;
        }
        xf9Var.postRunnable(new s49(this, runnable, (byte) 14));
    }

    public u11 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public m28 getPainting() {
        return this.c;
    }

    public bfc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new tf9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        m28 m28Var = this.c;
        float width = m28Var != null ? getWidth() / m28Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        gsa gsaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-gsaVar.a) / 2.0f, (-gsaVar.b) / 2.0f);
        if (this.y instanceof t11) {
            qia qiaVar = this.f;
            qiaVar.getClass();
            Matrix matrix2 = new Matrix();
            qiaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            wt5 wt5Var = this.e;
            wt5Var.getClass();
            Matrix matrix3 = new Matrix();
            wt5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        xf9 xf9Var = this.d;
        m28Var.y = eue.c(eue.b(xf9Var.n, xf9Var.r), eue.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(u11 u11Var) {
        boolean z = this.y instanceof t11;
        qia qiaVar = this.f;
        if (z) {
            qiaVar.e();
        }
        this.y = u11Var;
        i();
        this.c.q(this.y);
        u11 u11Var2 = this.y;
        if (u11Var2 instanceof t11) {
            int n = ((t11) u11Var2).n();
            ArrayList arrayList = qiaVar.n;
            ArrayList arrayList2 = qiaVar.m;
            zf9 zf9Var = qiaVar.a;
            if (zf9Var == null || zf9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            qiaVar.h = new hia(t11.o(n));
            gsa gsaVar = zf9Var.getPainting().g;
            hia hiaVar = qiaVar.h;
            float f = gsaVar.a;
            hiaVar.b = f / 2.0f;
            float f2 = gsaVar.b;
            hiaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            hiaVar.e = min;
            hiaVar.d = min;
            qiaVar.h.f = zf9Var.getCurrentWeight();
            qiaVar.h.g = pl.M(32.0f);
            qiaVar.h.l = ac8.e(ygc.t0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (qiaVar.h.a.n() == 4) {
                hia hiaVar2 = qiaVar.h;
                float f3 = gsaVar.a / 2.0f;
                hiaVar2.d = f3;
                hiaVar2.b = f3;
                hiaVar2.i = f3 + 1.0f;
                float f4 = gsaVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                hiaVar2.c = f6;
                float f7 = f4 / 2.0f;
                hiaVar2.j = f7;
                hiaVar2.e = f5 * 2.0f;
                hiaVar2.k = Math.abs(f6 - f7);
                mia miaVar = new mia(qiaVar, b3);
                arrayList2.add(miaVar);
                nia niaVar = new nia(qiaVar, miaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(niaVar);
                arrayList.add(niaVar);
                nia niaVar2 = new nia(qiaVar, miaVar, b2);
                arrayList2.add(niaVar2);
                arrayList.add(niaVar2);
            }
            if (qiaVar.h.a.n() == 0) {
                arrayList2.add(new mia(qiaVar, b2));
            }
            byte b4 = 2;
            if (qiaVar.h.a.n() == 2) {
                arrayList2.add(new mia(qiaVar, b4));
            }
            byte b5 = 3;
            if (qiaVar.h.a.n() == 1 || qiaVar.h.a.n() == 3) {
                arrayList2.add(new oia(qiaVar, qiaVar.h, false, false));
                arrayList2.add(new oia(qiaVar, qiaVar.h, true, false));
                arrayList2.add(new oia(qiaVar, qiaVar.h, false, true));
                arrayList2.add(new oia(qiaVar, qiaVar.h, true, true));
                arrayList2.add(new mia(qiaVar, b5, objArr == true ? 1 : 0));
            }
            if (qiaVar.h.a.n() == 3) {
                hia hiaVar3 = qiaVar.h;
                hiaVar3.i = (hiaVar3.d * 0.8f) + hiaVar3.b;
                hiaVar3.j = (hiaVar3.e * 1.2f) + hiaVar3.c + hiaVar3.f;
                mia miaVar2 = new mia(qiaVar, b);
                arrayList2.add(miaVar2);
                miaVar2.b = false;
                arrayList.add(miaVar2);
            }
            qiaVar.l = new mia(qiaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (qiaVar.h.a.n() != 4) {
                qiaVar.l.c = false;
            }
            mia miaVar3 = qiaVar.l;
            miaVar3.b = false;
            arrayList.add(miaVar3);
            arrayList2.add(qiaVar.l);
            zf9Var.getPainting().k(qiaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = a10.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof t11) {
            qia qiaVar = this.f;
            zf9 zf9Var = qiaVar.a;
            hia hiaVar = qiaVar.h;
            if (hiaVar == null || hiaVar.f == zf9Var.getCurrentWeight()) {
                return;
            }
            qiaVar.h.f = zf9Var.getCurrentWeight();
            zf9Var.getPainting().k(qiaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof t11) {
            qia qiaVar = this.f;
            if (qiaVar.h != null) {
                qiaVar.a.getPainting().k(qiaVar.h);
            }
        }
    }

    public void setDelegate(yf9 yf9Var) {
        this.a = yf9Var;
    }

    public void setUndoStore(bfc bfcVar) {
        this.b = bfcVar;
    }

    public void g(u11 u11Var) {
    }

    public void setQueue(wq3 wq3Var) {
    }
}
