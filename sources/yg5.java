// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yg5 {
    public int A;
    public int B;
    public boolean C;
    public final hc2 a;
    public wg5 b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public final un j;
    public ge6 k;
    public final rsa l;
    public int m;
    public final a61 n;
    public xg5 o;
    public boolean p;
    public ore q;
    public ore r;
    public long s;
    public Bitmap w;
    public Paint x;
    public int y;
    public int z;
    public final ArrayList c = new ArrayList();
    private Path t = new Path();
    private Path u = new Path();
    public final RectF v = new RectF();

    public yg5(hc2 hc2Var) {
        this.a = hc2Var;
        this.l = rsa.e(hc2Var);
        this.j = new un(hc2Var, 0L, 350L, t43.h);
        this.n = new a61(hc2Var);
    }

    public final boolean a() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!((xg5) obj).f.U0) {
                return false;
            }
        }
        return true;
    }

    public final void b(Canvas canvas) {
        ArrayList arrayList;
        hc2 hc2Var;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        z77 z77Var;
        float f6;
        long[] jArr;
        waa waaVar;
        int max;
        Canvas canvas2 = canvas;
        if (this.b != null) {
            boolean z = this.i;
            un unVar = this.j;
            float e = unVar.e(z);
            float e2 = unVar.e(this.i);
            hc2 hc2Var2 = this.a;
            z77 messageObject = hc2Var2.getMessageObject();
            this.u.rewind();
            float f7 = Float.MAX_VALUE;
            float f8 = Float.MIN_VALUE;
            float f9 = Float.MIN_VALUE;
            int i = 0;
            float f10 = Float.MAX_VALUE;
            while (true) {
                arrayList = this.c;
                if (i >= arrayList.size()) {
                    break;
                }
                xg5 xg5Var = (xg5) arrayList.get(i);
                ImageReceiver imageReceiver = xg5Var.f;
                RadialProgress2 radialProgress2 = xg5Var.L;
                float f11 = this.d + xg5Var.a;
                int i2 = this.e;
                int i3 = xg5Var.b;
                float f12 = e;
                float f13 = e2;
                imageReceiver.g0(f11, i2 + i3, xg5Var.c - r11, xg5Var.d - i3);
                imageReceiver.g(canvas2);
                if (imageReceiver.l() != null) {
                    imageReceiver.l().getClass();
                    if (!xg5Var.H && xg5Var.P != (max = Math.max(0, xg5Var.O))) {
                        xg5Var.P = max;
                        xg5Var.Q = new ore(pm.h0(max, true, false), 12.0f, null);
                    }
                }
                if (f13 > 0.0f) {
                    float min = Math.min(this.d + xg5Var.a, f7);
                    float min2 = Math.min(this.e + xg5Var.b, f10);
                    f8 = Math.max(this.d + xg5Var.c, f8);
                    f9 = Math.max(this.e + xg5Var.d, f9);
                    RectF rectF2 = pm.P;
                    float f14 = xg5Var.a + this.d;
                    int i4 = this.e;
                    rectF2.set(f14, xg5Var.b + i4, r9 + xg5Var.c, i4 + xg5Var.d);
                    this.u.addRoundRect(rectF2, xg5Var.s, Path.Direction.CW);
                    f7 = min;
                    f10 = min2;
                }
                radialProgress2.f(ave.We, ave.Xe, ave.Ye, ave.Ze);
                RectF rectF3 = radialProgress2.a;
                float f15 = imageReceiver.O0;
                float f16 = imageReceiver.Q0 / 2.0f;
                float f17 = radialProgress2.x;
                float f18 = f7;
                float f19 = f10;
                float f20 = imageReceiver.P0;
                float f21 = imageReceiver.R0 / 2.0f;
                rectF3.set((f16 - f17) + f15, (f21 - f17) + f20, f16 + f17 + f15, f21 + f17 + f20);
                boolean B4 = messageObject.B4();
                int i5 = messageObject.K1;
                if (B4) {
                    hba B = hba.B(i5);
                    long[] t = sq5.z().t(xg5Var.K);
                    int j1 = messageObject.j1();
                    HashMap hashMap = B.a;
                    if (hashMap != null) {
                        Iterator it = hashMap.values().iterator();
                        waa waaVar2 = null;
                        while (true) {
                            if (!it.hasNext()) {
                                z77Var = messageObject;
                                jArr = t;
                                f6 = f8;
                                break;
                            }
                            ArrayList arrayList2 = (ArrayList) it.next();
                            if (arrayList2 != null) {
                                int size = arrayList2.size();
                                z77Var = messageObject;
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= size) {
                                        jArr = t;
                                        f6 = f8;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i6);
                                    int i7 = i6 + 1;
                                    waa waaVar3 = (waa) obj;
                                    jArr = t;
                                    ArrayList arrayList3 = waaVar3.z;
                                    if (arrayList3 != null) {
                                        int size2 = arrayList3.size();
                                        f6 = f8;
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 >= size2) {
                                                break;
                                            }
                                            Object obj2 = arrayList3.get(i8);
                                            i8++;
                                            int i9 = size2;
                                            fac facVar = (fac) obj2;
                                            if (facVar != null && facVar.id == j1) {
                                                waaVar2 = waaVar3;
                                                break;
                                            }
                                            size2 = i9;
                                        }
                                        if (waaVar2 != null) {
                                            break;
                                        }
                                        t = jArr;
                                        i6 = i7;
                                        f8 = f6;
                                    } else {
                                        t = jArr;
                                        i6 = i7;
                                    }
                                }
                                if (waaVar2 != null) {
                                    break;
                                }
                                t = jArr;
                                messageObject = z77Var;
                                f8 = f6;
                            }
                        }
                        waaVar = waaVar2;
                    } else {
                        z77Var = messageObject;
                        jArr = t;
                        f6 = f8;
                        waaVar = null;
                    }
                    if (waaVar != null && i >= 0 && i < waaVar.z.size()) {
                        j1 = ((fac) waaVar.z.get(i)).id;
                    }
                    boolean z2 = B.c.indexOfKey(j1) >= 0 || B.d.indexOfKey(j1) >= 0;
                    if (jArr == null && z2) {
                        radialProgress2.n(true, 1.0f);
                        xg5Var.b(xg5Var.y ? 6 : xg5Var.a());
                    }
                } else {
                    z77Var = messageObject;
                    f6 = f8;
                    if (le4.I(i5).V(xg5Var.x)) {
                        xg5Var.b(3);
                    } else {
                        xg5Var.b(xg5Var.a());
                    }
                }
                canvas2.saveLayerAlpha(rectF3, (int) ((1.0f - f13) * 255.0f), 31);
                radialProgress2.draw(canvas2);
                canvas2.restore();
                i++;
                f10 = f19;
                e2 = f13;
                e = f12;
                f7 = f18;
                messageObject = z77Var;
                f8 = f6;
            }
            float f22 = e;
            float f23 = e2;
            if (f23 > 0.0f) {
                canvas2.save();
                canvas2.clipPath(this.u);
                canvas2.translate(f7, f10);
                int i10 = (int) (f8 - f7);
                int i11 = (int) (f9 - f10);
                canvas2.saveLayerAlpha(0.0f, 0.0f, i10, i11, (int) (f23 * 255.0f), 31);
                this.l.c(canvas, hc2Var2, i10, i11, 1.0f, hc2Var2.Fd);
                canvas2 = canvas;
                hc2Var = hc2Var2;
                canvas2.restore();
                canvas2.restore();
                hc2Var.invalidate();
            } else {
                hc2Var = hc2Var2;
            }
            int i12 = 0;
            while (true) {
                int size3 = arrayList.size();
                rectF = this.v;
                if (i12 >= size3) {
                    break;
                }
                xg5 xg5Var2 = (xg5) arrayList.get(i12);
                if (xg5Var2.Q != null) {
                    float M = pm.M(11.4f) + xg5Var2.Q.c;
                    float M2 = pm.M(17.0f);
                    float M3 = pm.M(5.0f);
                    float f24 = this.d + xg5Var2.a + M3;
                    float f25 = this.e + xg5Var2.b + M3;
                    rectF.set(f24, f25, M + f24, f25 + M2);
                    if (this.r == null || rectF.right <= ((this.d + this.g) - (pm.M(11.32f) + this.r.c)) - M3 || rectF.top > this.e + M3) {
                        this.t.rewind();
                        float f26 = M2 / 2.0f;
                        this.t.addRoundRect(rectF, f26, f26, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.t);
                        f5 = f23;
                        d(canvas2, f5);
                        canvas2.drawColor(ave.q1(1.0f, TLObject.FLAG_30));
                        xg5Var2.Q.c(this.d + xg5Var2.a + M3 + pm.M(5.66f), f26 + this.e + xg5Var2.b + M3, 1.0f, -1, canvas2);
                        canvas2.restore();
                        i12++;
                        f23 = f5;
                    }
                }
                f5 = f23;
                i12++;
                f23 = f5;
            }
            if (this.q == null || f22 <= 0.0f) {
                f = 5.66f;
                f2 = 11.32f;
                f3 = 5.0f;
                f4 = f22;
            } else {
                float a = this.n.a(0.05f);
                float M4 = pm.M(28.0f) + this.q.c;
                float M5 = pm.M(32.0f);
                float f27 = this.d;
                float f28 = this.g;
                float x = vp1.x(f28, M4, 2.0f, f27);
                f = 5.66f;
                float f29 = this.e;
                f2 = 11.32f;
                float f30 = this.h;
                f3 = 5.0f;
                rectF.set(x, vp1.x(f30, M5, 2.0f, f29), of4.y(f28, M4, 2.0f, f27), of4.y(f30, M5, 2.0f, f29));
                this.t.rewind();
                float f31 = M5 / 2.0f;
                this.t.addRoundRect(rectF, f31, f31, Path.Direction.CW);
                canvas2.save();
                canvas2.scale(a, a, (this.g / 2.0f) + this.d, (this.h / 2.0f) + this.e);
                canvas2.save();
                canvas2.clipPath(this.t);
                f4 = f22;
                d(canvas2, f4);
                canvas2.drawColor(ave.q1(f4, 1342177280));
                this.q.c(pm.M(14.0f) + (((this.g / 2.0f) + this.d) - (M4 / 2.0f)), this.e + (this.h / 2.0f), f4, -1, canvas2);
                canvas2.restore();
                if (hc2Var.getDelegate() == null || !hc2Var.getDelegate().j1(hc2Var, 5)) {
                    ge6 ge6Var = this.k;
                    if (ge6Var != null && !ge6Var.d() && !this.k.c()) {
                        this.k.a();
                    }
                } else {
                    ge6 ge6Var2 = this.k;
                    if (ge6Var2 == null) {
                        ge6 ge6Var3 = new ge6();
                        this.k = ge6Var3;
                        ge6Var3.setCallback(hc2Var);
                        this.k.g(ave.q1(0.1f, -1), ave.q1(0.3f, -1), ave.q1(0.35f, -1), ave.q1(0.8f, -1));
                        ge6 ge6Var4 = this.k;
                        ge6Var4.D = true;
                        ge6Var4.x.setStrokeWidth(pm.O(1.25f));
                    } else if (ge6Var2.c() || this.k.d()) {
                        ge6 ge6Var5 = this.k;
                        ge6Var5.b = -1L;
                        ge6Var5.c = -1L;
                    }
                }
                ge6 ge6Var6 = this.k;
                if (ge6Var6 != null) {
                    ge6Var6.e(rectF);
                    this.k.j(f31);
                    this.k.setAlpha((int) (f4 * 255.0f));
                    this.k.draw(canvas2);
                }
                canvas2.restore();
            }
            if (this.r == null || f4 >= 1.0f || !a()) {
                return;
            }
            float timeAlpha = hc2Var.getTimeAlpha() * (1.0f - f4);
            float M6 = pm.M(f2) + this.r.c;
            float M7 = pm.M(17.0f);
            float M8 = pm.M(f3);
            float f32 = this.d + this.g;
            float f33 = this.e + M8;
            rectF.set((f32 - M6) - M8, f33, f32 - M8, f33 + M7);
            this.t.rewind();
            float f34 = M7 / 2.0f;
            this.t.addRoundRect(rectF, f34, f34, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(this.t);
            canvas2.drawColor(ave.q1(timeAlpha, TLObject.FLAG_30));
            this.r.c(pm.M(f) + (((this.d + this.g) - M6) - M8), f34 + this.e + M8, timeAlpha, -1, canvas2);
            canvas.restore();
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f) {
        canvas.save();
        this.t.rewind();
        this.t.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.t);
        canvas.drawColor(TLObject.FLAG_30);
        canvas.restore();
    }

    public final void d(Canvas canvas, float f) {
        ArrayList arrayList;
        if (this.b != null) {
            hc2 hc2Var = this.a;
            int j1 = hc2Var.getMessageObject() != null ? hc2Var.getMessageObject().j1() : 0;
            int i = this.g;
            int i2 = this.h;
            int max = (int) Math.max(1.0f, i > i2 ? 100.0f : (i / i2) * 100.0f);
            int i3 = this.h;
            int i4 = this.g;
            int max2 = (int) Math.max(1.0f, i3 <= i4 ? 100.0f * (i3 / i4) : 100.0f);
            int i5 = 0;
            int i6 = 0;
            while (true) {
                arrayList = this.c;
                if (i5 >= arrayList.size()) {
                    break;
                }
                xg5 xg5Var = (xg5) arrayList.get(i5);
                if (xg5Var.f.C() && xg5Var.f.m() != null) {
                    i6 |= 1 << i5;
                }
                i5++;
            }
            Bitmap bitmap = this.w;
            if (bitmap == null || this.z != j1 || this.y != i6 || this.A != max || this.B != max2) {
                this.y = i6;
                this.z = j1;
                this.A = max;
                this.B = max2;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.w = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(this.w);
                float f2 = max / this.g;
                canvas2.scale(f2, f2);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    xg5 xg5Var2 = (xg5) arrayList.get(i7);
                    xg5Var2.f.g0(xg5Var2.a, xg5Var2.b, xg5Var2.c - r4, xg5Var2.d - r7);
                    xg5Var2.f.g(canvas2);
                }
                Utilities.stackBlurBitmap(this.w, 12);
                if (this.x == null) {
                    this.x = new Paint(3);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.5f);
                    this.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
            }
            if (this.w != null) {
                canvas.save();
                canvas.translate(this.d, this.e);
                canvas.scale(this.g / this.w.getWidth(), this.g / this.w.getWidth());
                this.x.setAlpha((int) (f * 255.0f));
                canvas.drawBitmap(this.w, 0.0f, 0.0f, this.x);
                canvas.restore();
            }
        }
    }

    public final xg5 e(float f, float f2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((xg5) arrayList.get(i)).f.G(f, f2)) {
                return (xg5) arrayList.get(i);
            }
            i++;
        }
    }

    public final void f() {
        if (!this.C) {
            return;
        }
        this.C = false;
        rsa rsaVar = this.l;
        if (rsaVar != null) {
            rsaVar.a(this.a);
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                return;
            }
            xg5 xg5Var = (xg5) arrayList.get(i);
            if (xg5Var.R) {
                xg5Var.R = false;
                xg5Var.f.J();
            }
            i++;
        }
    }

    public final boolean g(MotionEvent motionEvent) {
        boolean z;
        xg5 xg5Var;
        hc2 hc2Var;
        boolean z2;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            xg5 e = e(x, y);
            this.o = e;
            if (e != null) {
                RadialProgress2 radialProgress2 = e.L;
                if (radialProgress2.i.q != 4 && radialProgress2.a.contains(x, y)) {
                    z2 = true;
                    this.p = z2;
                }
            }
            z2 = false;
            this.p = z2;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            xg5 e2 = e(x, y);
            if (e2 != null) {
                RadialProgress2 radialProgress22 = e2.L;
                if (radialProgress22.i.q != 4 && radialProgress22.a.contains(x, y)) {
                    z = true;
                    xg5Var = this.o;
                    if (xg5Var != null && xg5Var == e2) {
                        hc2Var = this.a;
                        if (hc2Var.getDelegate() != null && motionEvent.getAction() == 1) {
                            z77 messageObject = hc2Var.getMessageObject();
                            if (this.p || !z || e2.L.i.q != 3 || messageObject == null) {
                                ac2 delegate = hc2Var.getDelegate();
                                xg5 xg5Var2 = this.o;
                                ImageReceiver imageReceiver = xg5Var2.f;
                                gfc gfcVar = xg5Var2.J;
                                motionEvent.getX();
                                motionEvent.getY();
                                delegate.t(hc2Var, gfcVar);
                            } else if (messageObject.B4()) {
                                hba.B(messageObject.K1).f(messageObject);
                            }
                        }
                    }
                    this.p = false;
                    this.o = null;
                }
            }
            z = false;
            xg5Var = this.o;
            if (xg5Var != null) {
                hc2Var = this.a;
                if (hc2Var.getDelegate() != null) {
                    z77 messageObject2 = hc2Var.getMessageObject();
                    if (this.p) {
                    }
                    ac2 delegate2 = hc2Var.getDelegate();
                    xg5 xg5Var22 = this.o;
                    ImageReceiver imageReceiver2 = xg5Var22.f;
                    gfc gfcVar2 = xg5Var22.J;
                    motionEvent.getX();
                    motionEvent.getY();
                    delegate2.t(hc2Var, gfcVar2);
                }
            }
            this.p = false;
            this.o = null;
        }
        this.n.c(this.o != null);
        return this.o != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:374:0x0734, code lost:
    
        if (r14 > r3[2]) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x073e, code lost:
    
        if (r3[2] > r3[3]) goto L184;
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x074f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(z77 z77Var) {
        egc egcVar;
        int i;
        float[] fArr;
        float f;
        float f2;
        int i2;
        int i3;
        float f3;
        float f4;
        float f5;
        int i4;
        int i5;
        int i6;
        TLRPC.Document document;
        TLRPC.PhotoSize y;
        z77 z77Var2;
        ArrayList<gfc> arrayList;
        ArrayList arrayList2;
        r77 r77Var;
        yg5 yg5Var = this;
        fac facVar = z77Var.k;
        if (facVar != null) {
            mfc mfcVar = facVar.media;
            if (mfcVar instanceof egc) {
                egc egcVar2 = (egc) mfcVar;
                wg5 wg5Var = yg5Var.b;
                if (wg5Var == null) {
                    wg5Var = new wg5();
                    wg5Var.a = new ArrayList();
                    wg5Var.b = new ArrayList();
                    wg5Var.c = new HashMap();
                    wg5Var.h = (short) 800;
                    wg5Var.i = 814.0f;
                    yg5Var.b = wg5Var;
                }
                wg5Var.a.clear();
                yg5Var.b.a.addAll(egcVar2.extended_media);
                wg5 wg5Var2 = yg5Var.b;
                float f6 = wg5Var2.i;
                ArrayList arrayList3 = wg5Var2.b;
                arrayList3.clear();
                HashMap hashMap = wg5Var2.c;
                hashMap.clear();
                boolean z = false;
                wg5Var2.e = 0;
                ArrayList arrayList4 = wg5Var2.a;
                int size = arrayList4.size();
                if (size == 0) {
                    wg5Var2.d = 0;
                    wg5Var2.g = 0.0f;
                    wg5Var2.f = 0;
                    egcVar = egcVar2;
                    i = 10;
                } else {
                    wg5Var2.h = (short) 800;
                    StringBuilder sb = new StringBuilder();
                    int i7 = 0;
                    boolean z2 = false;
                    float f7 = 1.0f;
                    while (i7 < size) {
                        gfc gfcVar = (gfc) arrayList4.get(i7);
                        r77 r77Var2 = new r77();
                        r77Var2.h = i7 == size + (-1) ? true : z;
                        if (gfcVar instanceof ifc) {
                            ifc ifcVar = (ifc) gfcVar;
                            i5 = ifcVar.w;
                            i6 = ifcVar.h;
                            i4 = i7;
                        } else {
                            boolean z3 = z;
                            if (gfcVar instanceof hfc) {
                                mfc mfcVar2 = ((hfc) gfcVar).media;
                                if (mfcVar2 instanceof fgc) {
                                    TLRPC.Photo photo = ((fgc) mfcVar2).photo;
                                    if (photo == null) {
                                        i4 = i7;
                                        y = null;
                                        if (y != null) {
                                            int i8 = y.w;
                                            i6 = y.h;
                                            i5 = i8;
                                        }
                                    } else {
                                        i4 = i7;
                                        y = le4.y(photo.sizes, pm.b1(z3), z3, null, z3);
                                        if (y != null) {
                                        }
                                    }
                                } else {
                                    i4 = i7;
                                    if ((mfcVar2 instanceof rfc) && (document = ((rfc) mfcVar2).document) != null) {
                                        y = le4.y(document.thumbs, pm.b1(z3), z3, null, z3);
                                        if (y != null) {
                                        }
                                    }
                                    y = null;
                                    if (y != null) {
                                    }
                                }
                            } else {
                                i4 = i7;
                            }
                            i5 = 100;
                            i6 = 100;
                        }
                        if (i5 <= 0 || i6 <= 0) {
                            i5 = 50;
                            i6 = 50;
                        }
                        float f8 = i5 / i6;
                        r77Var2.g = f8;
                        if (f8 > 1.2f) {
                            sb.append("w");
                        } else if (f8 < 0.8f) {
                            sb.append("n");
                        } else {
                            sb.append("q");
                        }
                        float f9 = r77Var2.g;
                        f7 += f9;
                        if (f9 > 2.0f) {
                            z2 = true;
                        }
                        hashMap.put(gfcVar, r77Var2);
                        arrayList3.add(r77Var2);
                        i7 = i4 + 1;
                        z = false;
                    }
                    float f10 = 1.0f;
                    int M = pm.M(120.0f);
                    float M2 = pm.M(120.0f);
                    Point point = pm.q;
                    int min = (int) (M2 / (Math.min(point.x, point.y) / wg5Var2.h));
                    float M3 = pm.M(40.0f);
                    float min2 = Math.min(point.x, point.y);
                    float f11 = wg5Var2.h;
                    int i9 = (int) (M3 / (min2 / f11));
                    float f12 = f11 / f6;
                    float f13 = f7 / size;
                    float M4 = pm.M(100.0f) / f6;
                    if (size == 1) {
                        r77 r77Var3 = (r77) arrayList3.get(0);
                        float f14 = r77Var3.g;
                        short s = wg5Var2.h;
                        if (f14 >= 1.0f) {
                            f4 = s;
                            f5 = ((f4 / f14) / f4) * f6;
                        } else {
                            f4 = s * ((f14 * f6) / f6);
                            f5 = f6;
                        }
                        r77Var3.a(f5 / f6, 0, 0, 0, 0, (int) f4, 15);
                        egcVar = egcVar2;
                    } else {
                        if (z2) {
                            egcVar = egcVar2;
                        } else {
                            egcVar = egcVar2;
                            if (size == 2 || size == 3 || size == 4) {
                                if (size == 2) {
                                    r77 r77Var4 = (r77) arrayList3.get(0);
                                    r77 r77Var5 = (r77) arrayList3.get(1);
                                    String sb2 = sb.toString();
                                    if (sb2.equals("ww") && f13 > f12 * 1.4d) {
                                        float f15 = r77Var4.g;
                                        float f16 = r77Var5.g;
                                        if (f15 - f16 < 0.2d) {
                                            float f17 = wg5Var2.h;
                                            float round = Math.round(Math.min(f17 / f15, Math.min(f17 / f16, f6 / 2.0f))) / f6;
                                            r77Var4.a(round, 0, 0, 0, 0, wg5Var2.h, 7);
                                            r77Var5.a(round, 0, 0, 1, 1, wg5Var2.h, 11);
                                        }
                                    }
                                    if (sb2.equals("ww") || sb2.equals("qq")) {
                                        int i10 = wg5Var2.h / 2;
                                        float f18 = i10;
                                        float round2 = Math.round(Math.min(f18 / r77Var4.g, Math.min(f18 / r77Var5.g, f6))) / f6;
                                        r77Var4.a(round2, 0, 0, 0, 0, i10, 13);
                                        r77Var5.a(round2, 1, 1, 0, 0, i10, 14);
                                        wg5Var2.e = 1;
                                    } else {
                                        float f19 = wg5Var2.h;
                                        float f20 = r77Var4.g;
                                        int max = (int) Math.max(f19 * 0.4f, Math.round((f19 / f20) / ((1.0f / r77Var5.g) + (1.0f / f20))));
                                        int i11 = wg5Var2.h - max;
                                        if (i11 < min) {
                                            max -= min - i11;
                                        } else {
                                            min = i11;
                                        }
                                        float min3 = Math.min(f6, Math.round(Math.min(min / r77Var4.g, max / r77Var5.g))) / f6;
                                        r77Var4.a(min3, 0, 0, 0, 0, min, 13);
                                        r77Var5.a(min3, 1, 1, 0, 0, max, 14);
                                        wg5Var2.e = 1;
                                    }
                                } else if (size == 3) {
                                    r77 r77Var6 = (r77) arrayList3.get(0);
                                    r77 r77Var7 = (r77) arrayList3.get(1);
                                    r77 r77Var8 = (r77) arrayList3.get(2);
                                    if (sb.charAt(0) == 'n') {
                                        float f21 = r77Var7.g;
                                        float min4 = Math.min(f6 * 0.5f, Math.round((wg5Var2.h * f21) / (r77Var8.g + f21)));
                                        float f22 = f6 - min4;
                                        int max2 = (int) Math.max(min, Math.min(wg5Var2.h * 0.5f, Math.round(Math.min(r77Var8.g * min4, r77Var7.g * f22))));
                                        int round3 = Math.round(Math.min((r77Var6.g * f6) + i9, wg5Var2.h - max2));
                                        r77Var6.a(1.0f, 0, 0, 0, 1, round3, 13);
                                        float f23 = f22 / f6;
                                        r77Var7.a(f23, 1, 1, 0, 0, max2, 6);
                                        float f24 = min4 / f6;
                                        r77Var8.a(f24, 1, 1, 1, 1, max2, 10);
                                        short s2 = wg5Var2.h;
                                        r77Var8.i = s2;
                                        r77Var6.m = new float[]{f24, f23};
                                        r77Var7.i = s2 - round3;
                                        r77Var8.j = round3;
                                        wg5Var2.e = 1;
                                    } else {
                                        float round4 = Math.round(Math.min(wg5Var2.h / r77Var6.g, 0.66f * f6)) / f6;
                                        r77Var6.a(round4, 0, 1, 0, 0, wg5Var2.h, 7);
                                        int i12 = wg5Var2.h / 2;
                                        float f25 = i12;
                                        float min5 = Math.min(f6 - round4, Math.round(Math.min(f25 / r77Var7.g, f25 / r77Var8.g))) / f6;
                                        float f26 = min5 < M4 ? M4 : min5;
                                        r77Var7.a(f26, 0, 0, 1, 1, i12, 9);
                                        r77Var8.a(f26, 1, 1, 1, 1, i12, 10);
                                        wg5Var2.e = 1;
                                    }
                                } else {
                                    r77 r77Var9 = (r77) arrayList3.get(0);
                                    r77 r77Var10 = (r77) arrayList3.get(1);
                                    r77 r77Var11 = (r77) arrayList3.get(2);
                                    r77 r77Var12 = (r77) arrayList3.get(3);
                                    if (sb.charAt(0) == 'w') {
                                        float round5 = Math.round(Math.min(wg5Var2.h / r77Var9.g, f6 * 0.66f)) / f6;
                                        r77Var9.a(round5, 0, 2, 0, 0, wg5Var2.h, 7);
                                        float round6 = Math.round(wg5Var2.h / ((r77Var10.g + r77Var11.g) + r77Var12.g));
                                        float f27 = min;
                                        int max3 = (int) Math.max(f27, Math.min(wg5Var2.h * 0.4f, r77Var10.g * round6));
                                        int max4 = (int) Math.max(Math.max(f27, wg5Var2.h * 0.33f), r77Var12.g * round6);
                                        int i13 = (wg5Var2.h - max3) - max4;
                                        if (i13 < pm.M(58.0f)) {
                                            int M5 = pm.M(58.0f) - i13;
                                            i13 = pm.M(58.0f);
                                            int i14 = M5 / 2;
                                            max3 -= i14;
                                            max4 -= M5 - i14;
                                        }
                                        int i15 = max3;
                                        float min6 = Math.min(f6 - round5, round6) / f6;
                                        float f28 = min6 < M4 ? M4 : min6;
                                        r77Var10.a(f28, 0, 0, 1, 1, i15, 9);
                                        r77Var11.a(f28, 1, 1, 1, 1, i13, 8);
                                        r77Var12.a(f28, 2, 2, 1, 1, max4, 10);
                                        wg5Var2.e = 2;
                                    } else {
                                        int max5 = Math.max(min, Math.round(f6 / ((1.0f / r77Var12.g) + ((1.0f / r77Var11.g) + (1.0f / r77Var10.g)))));
                                        float f29 = M;
                                        float f30 = max5;
                                        float min7 = Math.min(0.33f, Math.max(f29, f30 / r77Var10.g) / f6);
                                        float min8 = Math.min(0.33f, Math.max(f29, f30 / r77Var11.g) / f6);
                                        float f31 = (1.0f - min7) - min8;
                                        int round7 = Math.round(Math.min((r77Var9.g * f6) + i9, wg5Var2.h - max5));
                                        r77Var9.a(min7 + min8 + f31, 0, 0, 0, 2, round7, 13);
                                        r77Var10.a(min7, 1, 1, 0, 0, max5, 6);
                                        r77Var11.a(min8, 1, 1, 1, 1, max5, 2);
                                        r77Var11.i = wg5Var2.h;
                                        r77Var12.a(f31, 1, 1, 2, 2, max5, 10);
                                        short s3 = wg5Var2.h;
                                        r77Var12.i = s3;
                                        r77Var10.i = s3 - round7;
                                        r77Var11.j = round7;
                                        r77Var12.j = round7;
                                        r77Var9.m = new float[]{min7, min8, f31};
                                        wg5Var2.e = 1;
                                    }
                                }
                            }
                        }
                        int size2 = arrayList3.size();
                        float[] fArr2 = new float[size2];
                        int i16 = 0;
                        while (i16 < size) {
                            if (f13 > 1.1f) {
                                f3 = f10;
                                fArr2[i16] = Math.max(f3, ((r77) arrayList3.get(i16)).g);
                            } else {
                                f3 = f10;
                                fArr2[i16] = Math.min(f3, ((r77) arrayList3.get(i16)).g);
                            }
                            fArr2[i16] = Math.max(0.66667f, Math.min(1.7f, fArr2[i16]));
                            i16++;
                            f10 = f3;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        for (int i17 = 1; i17 < size2; i17++) {
                            int i18 = size2 - i17;
                            if (i17 <= 3 && i18 <= 3) {
                                float a = wg5Var2.a(0, i17, fArr2);
                                float a2 = wg5Var2.a(i17, size2, fArr2);
                                vg5 vg5Var = new vg5();
                                vg5Var.a = new int[]{i17, i18};
                                vg5Var.b = new float[]{a, a2};
                                arrayList5.add(vg5Var);
                            }
                        }
                        int i19 = 1;
                        while (i19 < size2 - 1) {
                            int i20 = 1;
                            while (true) {
                                int i21 = size2 - i19;
                                if (i20 < i21) {
                                    int i22 = i21 - i20;
                                    if (i19 <= 3) {
                                        if (i20 <= (f13 < 0.85f ? 4 : 3) && i22 <= 3) {
                                            float a3 = wg5Var2.a(0, i19, fArr2);
                                            int i23 = i19 + i20;
                                            float a4 = wg5Var2.a(i19, i23, fArr2);
                                            float a5 = wg5Var2.a(i23, size2, fArr2);
                                            vg5 vg5Var2 = new vg5();
                                            vg5Var2.a = new int[]{i19, i20, i22};
                                            i3 = i19;
                                            vg5Var2.b = new float[]{a3, a4, a5};
                                            arrayList5.add(vg5Var2);
                                            i20++;
                                            i19 = i3;
                                        }
                                    }
                                    i3 = i19;
                                    i20++;
                                    i19 = i3;
                                }
                            }
                            i19++;
                        }
                        for (int i24 = 1; i24 < size2 - 2; i24++) {
                            int i25 = 1;
                            while (true) {
                                int i26 = size2 - i24;
                                if (i25 < i26) {
                                    int i27 = 1;
                                    while (true) {
                                        int i28 = i26 - i25;
                                        if (i27 < i28) {
                                            int i29 = i28 - i27;
                                            if (i24 > 3 || i25 > 3 || i27 > 3 || i29 > 3) {
                                                i2 = i26;
                                            } else {
                                                i2 = i26;
                                                float a6 = wg5Var2.a(0, i24, fArr2);
                                                int i30 = i24 + i25;
                                                float a7 = wg5Var2.a(i24, i30, fArr2);
                                                int i31 = i30 + i27;
                                                float a8 = wg5Var2.a(i30, i31, fArr2);
                                                float a9 = wg5Var2.a(i31, size2, fArr2);
                                                vg5 vg5Var3 = new vg5();
                                                vg5Var3.a = new int[]{i24, i25, i27, i29};
                                                vg5Var3.b = new float[]{a6, a7, a8, a9};
                                                arrayList5.add(vg5Var3);
                                            }
                                            i27++;
                                            i26 = i2;
                                        }
                                    }
                                    i25++;
                                }
                            }
                        }
                        float f32 = (wg5Var2.h / 3) << 2;
                        vg5 vg5Var4 = null;
                        float f33 = 0.0f;
                        int i32 = 0;
                        while (i32 < arrayList5.size()) {
                            vg5 vg5Var5 = (vg5) arrayList5.get(i32);
                            float f34 = Float.MAX_VALUE;
                            float f35 = f32;
                            int i33 = 0;
                            float f36 = 0.0f;
                            while (true) {
                                float[] fArr3 = vg5Var5.b;
                                fArr = fArr2;
                                if (i33 >= fArr3.length) {
                                    break;
                                }
                                float f37 = fArr3[i33];
                                f36 += f37;
                                if (f37 < f34) {
                                    f34 = f37;
                                }
                                i33++;
                                fArr2 = fArr;
                            }
                            float abs = Math.abs(f36 - f35);
                            int[] iArr = vg5Var5.a;
                            if (iArr.length > 1) {
                                int i34 = iArr[0];
                                int i35 = iArr[1];
                                if (i34 <= i35) {
                                    f = abs;
                                    if (iArr.length > 2) {
                                    }
                                    if (iArr.length > 3) {
                                    }
                                } else {
                                    f = abs;
                                }
                                f2 = f * 1.2f;
                                if (f34 < min) {
                                    f2 *= 1.5f;
                                }
                                if (vg5Var4 != null || f2 < f33) {
                                    f33 = f2;
                                    vg5Var4 = vg5Var5;
                                }
                                i32++;
                                f32 = f35;
                                fArr2 = fArr;
                            } else {
                                f = abs;
                            }
                            f2 = f;
                            if (f34 < min) {
                            }
                            if (vg5Var4 != null) {
                            }
                            f33 = f2;
                            vg5Var4 = vg5Var5;
                            i32++;
                            f32 = f35;
                            fArr2 = fArr;
                        }
                        float[] fArr4 = fArr2;
                        if (vg5Var4 == null) {
                            i = 10;
                            yg5Var = this;
                        } else {
                            int[] iArr2 = vg5Var4.a;
                            int i36 = 0;
                            int i37 = 0;
                            while (i36 < iArr2.length) {
                                int i38 = iArr2[i36];
                                float f38 = vg5Var4.b[i36];
                                int i39 = wg5Var2.h;
                                int i40 = i38 - 1;
                                wg5Var2.e = Math.max(wg5Var2.e, i40);
                                r77 r77Var13 = null;
                                int i41 = 0;
                                while (i41 < i38) {
                                    int i42 = (int) (fArr4[i37] * f38);
                                    i39 -= i42;
                                    r77 r77Var14 = (r77) arrayList3.get(i37);
                                    int i43 = i36 == 0 ? 4 : 0;
                                    vg5 vg5Var6 = vg5Var4;
                                    if (i36 == iArr2.length - 1) {
                                        i43 |= 8;
                                    }
                                    if (i41 == 0) {
                                        i43 |= 1;
                                    }
                                    if (i41 == i40) {
                                        i43 |= 2;
                                        r77Var13 = r77Var14;
                                    }
                                    int i44 = i41;
                                    r77Var14.a(Math.max(M4, f38 / f6), i44, i41, i36, i36, i42, i43);
                                    i37++;
                                    i41 = i44 + 1;
                                    vg5Var4 = vg5Var6;
                                }
                                r77Var13.e += i39;
                                r77Var13.i += i39;
                                i36++;
                                vg5Var4 = vg5Var4;
                            }
                        }
                    }
                    for (int i45 = 0; i45 < size; i45++) {
                        r77 r77Var15 = (r77) arrayList3.get(i45);
                        if (r77Var15.b == wg5Var2.e || (r77Var15.l & 2) != 0) {
                            r77Var15.i += ws7.d3;
                        }
                        if ((r77Var15.l & 1) != 0) {
                            r77Var15.k = true;
                        }
                        if (r77Var15.k) {
                            int i46 = r77Var15.i;
                            if (i46 != 1000) {
                                r77Var15.i = i46 + ws7.s1;
                            }
                            r77Var15.e += ws7.s1;
                        } else if ((r77Var15.l & 2) != 0) {
                            int i47 = r77Var15.i;
                            if (i47 != 1000) {
                                r77Var15.i = i47 - 108;
                            } else {
                                int i48 = r77Var15.j;
                                if (i48 != 0) {
                                    r77Var15.j = i48 + ws7.s1;
                                }
                            }
                        }
                    }
                    int i49 = 0;
                    while (i49 < size) {
                        r77 r77Var16 = (r77) arrayList3.get(i49);
                        if (r77Var16.a == 0) {
                            r77Var16.i += ws7.d3;
                        }
                        if ((r77Var16.l & 2) != 0) {
                            r77Var16.k = true;
                        }
                        wg5Var2.e = Math.max(wg5Var2.e, (int) r77Var16.b);
                        wg5Var2.f = Math.max(wg5Var2.f, (int) r77Var16.d);
                        byte b = r77Var16.c;
                        byte b2 = r77Var16.d;
                        byte b3 = r77Var16.a;
                        int i50 = (b2 - b) + 1;
                        float[] fArr5 = new float[i50];
                        Arrays.fill(fArr5, 0.0f);
                        int size3 = arrayList3.size();
                        int i51 = 0;
                        while (i51 < size3) {
                            r77 r77Var17 = (r77) arrayList3.get(i51);
                            if (r77Var17 != r77Var16 && r77Var17.b < b3) {
                                int min9 = Math.min((int) r77Var17.d, (int) b2) - b;
                                int max6 = Math.max(r77Var17.c - b, 0);
                                while (max6 <= min9) {
                                    fArr5[max6] = fArr5[max6] + r77Var17.e;
                                    max6++;
                                    i49 = i49;
                                }
                            }
                            i51++;
                            i49 = i49;
                        }
                        int i52 = i49;
                        float f39 = 0.0f;
                        for (int i53 = 0; i53 < i50; i53++) {
                            float f40 = fArr5[i53];
                            if (f39 < f40) {
                                f39 = f40;
                            }
                        }
                        r77Var16.o = f39;
                        i49 = i52 + 1;
                    }
                    for (int i54 = 0; i54 < size; i54++) {
                        r77 r77Var18 = (r77) arrayList3.get(i54);
                        byte b4 = r77Var18.c;
                        int i55 = wg5Var2.e + 1;
                        float[] fArr6 = new float[i55];
                        Arrays.fill(fArr6, 0.0f);
                        int size4 = arrayList3.size();
                        for (int i56 = 0; i56 < size4; i56++) {
                            r77 r77Var19 = (r77) arrayList3.get(i56);
                            if (r77Var19 != r77Var18 && r77Var19.d < b4) {
                                for (int i57 = r77Var19.a; i57 <= r77Var19.b; i57++) {
                                    fArr6[i57] = fArr6[i57] + r77Var19.f;
                                }
                            }
                        }
                        float f41 = 0.0f;
                        for (int i58 = 0; i58 < i55; i58++) {
                            float f42 = fArr6[i58];
                            if (f41 < f42) {
                                f41 = f42;
                            }
                        }
                        r77Var18.n = f41;
                    }
                    int[] iArr3 = new int[10];
                    Arrays.fill(iArr3, 0);
                    int size5 = arrayList3.size();
                    for (int i59 = 0; i59 < size5; i59++) {
                        r77 r77Var20 = (r77) arrayList3.get(i59);
                        int i60 = r77Var20.e;
                        for (int i61 = r77Var20.c; i61 <= r77Var20.d; i61++) {
                            iArr3[i61] = iArr3[i61] + i60;
                        }
                    }
                    int i62 = iArr3[0];
                    for (int i63 = 1; i63 < 10; i63++) {
                        int i64 = iArr3[i63];
                        if (i62 < i64) {
                            i62 = i64;
                        }
                    }
                    wg5Var2.d = i62;
                    float[] fArr7 = new float[10];
                    Arrays.fill(fArr7, 0.0f);
                    int size6 = arrayList3.size();
                    for (int i65 = 0; i65 < size6; i65++) {
                        r77 r77Var21 = (r77) arrayList3.get(i65);
                        float f43 = r77Var21.f;
                        for (int i66 = r77Var21.a; i66 <= r77Var21.b; i66++) {
                            fArr7[i66] = fArr7[i66] + f43;
                        }
                    }
                    float f44 = fArr7[0];
                    i = 10;
                    for (int i67 = 1; i67 < 10; i67++) {
                        float f45 = fArr7[i67];
                        if (f44 < f45) {
                            f44 = f45;
                        }
                    }
                    wg5Var2.g = f44;
                    yg5Var = this;
                }
                int i68 = yg5Var.m;
                hc2 hc2Var = yg5Var.a;
                if (i68 > 0) {
                    yg5Var.f = i68;
                    z77Var2 = z77Var;
                } else {
                    if (pm.S1()) {
                        yg5Var.f = pm.S0() - pm.M(122.0f);
                        z77Var2 = z77Var;
                    } else {
                        z77Var2 = z77Var;
                        yg5Var.f = Math.min(hc2Var.getParentWidth(), pm.q.y) - pm.M((hc2Var.R(z77Var2) ? i : 0) + 64);
                    }
                    boolean q3 = hc2Var.q3();
                    int i69 = yg5Var.f;
                    if (q3) {
                        yg5Var.f = i69 - pm.M(52.0f);
                    } else {
                        yg5Var.f = i69 - hc2Var.getCompactAvatarColumnWidth();
                    }
                }
                egc egcVar3 = egcVar;
                int i70 = 0;
                while (true) {
                    int size7 = egcVar3.extended_media.size();
                    arrayList = egcVar3.extended_media;
                    arrayList2 = yg5Var.c;
                    if (i70 >= size7) {
                        break;
                    }
                    gfc gfcVar2 = arrayList.get(i70);
                    xg5 xg5Var = i70 >= arrayList2.size() ? null : (xg5) arrayList2.get(i70);
                    if (xg5Var == null) {
                        wg5 wg5Var3 = yg5Var.b;
                        if (gfcVar2 == null) {
                            wg5Var3.getClass();
                            r77Var = null;
                        } else {
                            r77Var = (r77) wg5Var3.c.get(gfcVar2);
                        }
                        xg5 xg5Var2 = new xg5(hc2Var, z77Var2, gfcVar2, egcVar3.extended_media.size() != 1, (int) ((r77Var.e / 1000.0f) * yg5Var.f), (int) (r77Var.f * yg5Var.b.i));
                        String str = gfcVar2.attachPath;
                        if (str != null) {
                            xg5Var2.K = str;
                        } else if (egcVar3.extended_media.size() == 1) {
                            fac facVar2 = z77Var2.k;
                            xg5Var2.K = facVar2 != null ? facVar2.attachPath : null;
                        }
                        if (!TextUtils.isEmpty(xg5Var2.K)) {
                            ls3.q(hc2Var.g6).a(xg5Var2.K, z77Var2, xg5Var2);
                            if (z77Var2.B4()) {
                                xg5Var2.L.n(false, gfcVar2.uploadProgress);
                            }
                        }
                        if (hc2Var.R0 && !xg5Var2.R) {
                            xg5Var2.R = true;
                            xg5Var2.f.H();
                        }
                        arrayList2.add(xg5Var2);
                    } else {
                        xg5Var.c(gfcVar2, z77Var2);
                    }
                    i70++;
                }
                int size8 = arrayList.size();
                while (size8 < arrayList2.size()) {
                    xg5 xg5Var3 = size8 >= arrayList2.size() ? null : (xg5) arrayList2.get(size8);
                    if (xg5Var3 != null) {
                        if (xg5Var3.R) {
                            xg5Var3.R = false;
                            xg5Var3.f.J();
                        }
                        arrayList2.remove(size8);
                        size8--;
                    }
                    size8++;
                }
                i(z77Var);
                wg5 wg5Var4 = yg5Var.b;
                yg5Var.g = (int) ((wg5Var4.d / 1000.0f) * yg5Var.f);
                yg5Var.h = (int) (wg5Var4.g * wg5Var4.i);
                if (yg5Var.i) {
                    ore oreVar = new ore(n2b.j1(false, rf6.H(',', "UnlockPaidContent", (int) egcVar3.stars_amount), 0.7f, null), 14.0f, pm.o());
                    yg5Var.q = oreVar;
                    if (oreVar.c > yg5Var.g - pm.M(30.0f)) {
                        yg5Var.q = new ore(n2b.j1(false, rf6.H(',', "UnlockPaidContentShort", (int) egcVar3.stars_amount), 0.7f, null), 14.0f, pm.o());
                    }
                }
                if (yg5Var.r == null || yg5Var.s != egcVar3.stars_amount) {
                    long j = egcVar3.stars_amount;
                    yg5Var.s = j;
                    yg5Var.r = new ore(n2b.d1(rf6.H(',', "PaidMediaPrice", (int) j), 0.9f, null), 12.0f, pm.o());
                }
            }
        }
    }

    public final void i(z77 z77Var) {
        int compactAvatarColumnWidth;
        float f;
        egc egcVar;
        boolean z;
        boolean z2;
        int i;
        hc2 hc2Var = this.a;
        boolean z3 = false;
        boolean z4 = hc2Var.Gb > 0 || (hc2Var.z1 && !TextUtils.isEmpty(z77Var.z));
        boolean z5 = ((hc2Var.z1 || TextUtils.isEmpty(z77Var.z)) && hc2Var.R.p && !hc2Var.F7) ? false : true;
        int i2 = this.m;
        float f2 = 1000.0f;
        if (i2 > 0) {
            f = 1000.0f / this.b.d;
            this.f = i2;
        } else {
            if (pm.S1()) {
                this.f = pm.S0() - pm.M(122.0f);
            } else {
                this.f = Math.min(hc2Var.getParentWidth(), pm.q.y) - pm.M((hc2Var.R(z77Var) ? 10 : 0) + 64);
            }
            boolean q3 = hc2Var.q3();
            int i3 = this.f;
            if (q3) {
                compactAvatarColumnWidth = i3 - pm.M(52.0f);
                this.f = compactAvatarColumnWidth;
            } else {
                compactAvatarColumnWidth = i3 - hc2Var.getCompactAvatarColumnWidth();
                this.f = compactAvatarColumnWidth;
            }
            i2 = compactAvatarColumnWidth;
            f = 1.0f;
        }
        wg5 wg5Var = this.b;
        this.g = (int) ((wg5Var.d / 1000.0f) * f * i2);
        this.h = (int) (wg5Var.g * wg5Var.i);
        this.i = false;
        int M = pm.M(1.0f);
        int M2 = pm.M(4.0f);
        char c = 2;
        int M3 = pm.M(r11 - (oia.U0 > 2 ? 2 : 0));
        int min = Math.min(pm.M(3.0f), M3);
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            float f3 = f2;
            r77 r77Var = null;
            if (i4 >= arrayList.size()) {
                break;
            }
            xg5 xg5Var = (xg5) arrayList.get(i4);
            wg5 wg5Var2 = this.b;
            char c2 = c;
            gfc gfcVar = xg5Var.J;
            boolean z6 = z3;
            ImageReceiver imageReceiver = xg5Var.f;
            if (gfcVar == null) {
                wg5Var2.getClass();
            } else {
                r77Var = (r77) wg5Var2.c.get(gfcVar);
            }
            if (r77Var == null) {
                z = z4;
                z2 = z5;
                i = M;
            } else {
                float f4 = (r77Var.o / f3) * f;
                float f5 = this.f;
                int i5 = (int) (f4 * f5);
                z = z4;
                float f6 = r77Var.n;
                float f7 = this.b.i;
                int i6 = (int) (f6 * f7);
                int i7 = (int) ((r77Var.e / f3) * f * f5);
                int i8 = (int) (r77Var.f * f7);
                int i9 = i7;
                int i10 = r77Var.l;
                if ((i10 & 1) == 0) {
                    i5 += M;
                    i9 -= M;
                }
                if ((i10 & 4) == 0) {
                    i6 += M;
                    i8 -= M;
                }
                int i11 = i6;
                int i12 = i8;
                if ((i10 & 2) == 0) {
                    i9 -= M;
                }
                int i13 = i9;
                if ((i10 & 8) == 0) {
                    i12 -= M;
                }
                z2 = z5;
                int i14 = i12;
                xg5Var.a = i5;
                xg5Var.b = i11;
                i = M;
                xg5Var.c = i5 + i13;
                xg5Var.d = i11 + i14;
                imageReceiver.g0(i5, i11, i13, i14);
                int i15 = r77Var.l;
                int i16 = i15 & 4;
                int i17 = (i16 == 0 || (i15 & 1) == 0 || z) ? M2 : M3;
                int i18 = (i16 == 0 || (i15 & 2) == 0 || z) ? M2 : M3;
                int i19 = i15 & 8;
                int i20 = (i19 == 0 || (i15 & 1) == 0 || z2) ? M2 : M3;
                int i21 = (i19 == 0 || (i15 & 2) == 0 || z2) ? M2 : M3;
                if (!z2) {
                    if (z77Var.c4()) {
                        i21 = M2;
                    } else {
                        i20 = M2;
                    }
                }
                if (!z && hc2Var.H) {
                    if (z77Var.c4()) {
                        i18 = min;
                    } else {
                        i17 = min;
                    }
                }
                imageReceiver.p0(i17, i18, i21, i20);
                float[] fArr = xg5Var.s;
                float f8 = i17;
                fArr[1] = f8;
                fArr[z6 ? 1 : 0] = f8;
                float f9 = i18;
                fArr[3] = f9;
                fArr[c2] = f9;
                float f10 = i21;
                fArr[5] = f10;
                fArr[4] = f10;
                float f11 = i20;
                fArr[7] = f11;
                fArr[6] = f11;
                if (z77Var.B4()) {
                    xg5Var.b(3);
                }
                this.i = (this.i || xg5Var.h) ? true : z6 ? 1 : 0;
            }
            i4++;
            f2 = f3;
            c = c2;
            z3 = z6 ? 1 : 0;
            z4 = z;
            M = i;
            z5 = z2;
        }
        boolean z7 = z3;
        if (!this.i || (egcVar = (egc) z77Var.k.media) == null) {
            return;
        }
        ore oreVar = new ore(n2b.j1(z7, rf6.H(',', "UnlockPaidContent", (int) egcVar.stars_amount), 0.7f, null), 14.0f, pm.o());
        this.q = oreVar;
        if (oreVar.c > this.g - pm.M(30.0f)) {
            this.q = new ore(n2b.j1(false, rf6.H(',', "UnlockPaidContentShort", (int) egcVar.stars_amount), 0.7f, null), 14.0f, pm.o());
        }
    }
}
