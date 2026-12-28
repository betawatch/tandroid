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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vj5 {
    public int A;
    public int B;
    public boolean C;
    public final od2 a;
    public tj5 b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public final sn j;
    public qh6 k;
    public final oxa l;
    public int m;
    public final l61 n;
    public uj5 o;
    public boolean p;
    public qfe q;
    public qfe r;
    public long s;
    public Bitmap w;
    public Paint x;
    public int y;
    public int z;
    public final ArrayList c = new ArrayList();
    private Path t = new Path();
    private Path u = new Path();
    public final RectF v = new RectF();

    public vj5(od2 od2Var) {
        this.a = od2Var;
        this.l = oxa.e(od2Var);
        this.j = new sn(od2Var, 0L, 350L, h63.h);
        this.n = new l61(od2Var);
    }

    public final boolean a() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!((uj5) obj).f.U0) {
                return false;
            }
        }
        return true;
    }

    public final void b(Canvas canvas) {
        ArrayList arrayList;
        od2 od2Var;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        xa7 xa7Var;
        float f6;
        long[] jArr;
        hfa hfaVar;
        int max;
        Canvas canvas2 = canvas;
        if (this.b != null) {
            boolean z = this.i;
            sn snVar = this.j;
            float e = snVar.e(z);
            float e2 = snVar.e(this.i);
            od2 od2Var2 = this.a;
            xa7 messageObject = od2Var2.getMessageObject();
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
                uj5 uj5Var = (uj5) arrayList.get(i);
                ImageReceiver imageReceiver = uj5Var.f;
                RadialProgress2 radialProgress2 = uj5Var.L;
                float f11 = this.d + uj5Var.a;
                int i2 = this.e;
                int i3 = uj5Var.b;
                float f12 = e;
                float f13 = e2;
                imageReceiver.g0(f11, i2 + i3, uj5Var.c - r11, uj5Var.d - i3);
                imageReceiver.g(canvas2);
                if (imageReceiver.l() != null) {
                    imageReceiver.l().getClass();
                    if (!uj5Var.H && uj5Var.P != (max = Math.max(0, uj5Var.O))) {
                        uj5Var.P = max;
                        uj5Var.Q = new qfe(nm.h0(max, true, false), 12.0f, null);
                    }
                }
                if (f13 > 0.0f) {
                    float min = Math.min(this.d + uj5Var.a, f7);
                    float min2 = Math.min(this.e + uj5Var.b, f10);
                    f8 = Math.max(this.d + uj5Var.c, f8);
                    f9 = Math.max(this.e + uj5Var.d, f9);
                    RectF rectF2 = nm.P;
                    float f14 = uj5Var.a + this.d;
                    int i4 = this.e;
                    rectF2.set(f14, uj5Var.b + i4, r9 + uj5Var.c, i4 + uj5Var.d);
                    this.u.addRoundRect(rectF2, uj5Var.s, Path.Direction.CW);
                    f7 = min;
                    f10 = min2;
                }
                radialProgress2.f(aje.We, aje.Xe, aje.Ye, aje.Ze);
                RectF rectF3 = radialProgress2.a;
                float f15 = imageReceiver.O0;
                float f16 = imageReceiver.Q0 / 2.0f;
                float f17 = radialProgress2.x;
                float f18 = f7;
                float f19 = f10;
                float f20 = imageReceiver.P0;
                float f21 = imageReceiver.R0 / 2.0f;
                rectF3.set((f16 - f17) + f15, (f21 - f17) + f20, f16 + f17 + f15, f21 + f17 + f20);
                boolean A4 = messageObject.A4();
                int i5 = messageObject.K1;
                if (A4) {
                    vfa B = vfa.B(i5);
                    long[] t = xt5.z().t(uj5Var.K);
                    int j1 = messageObject.j1();
                    HashMap hashMap = B.a;
                    if (hashMap != null) {
                        Iterator it = hashMap.values().iterator();
                        hfa hfaVar2 = null;
                        while (true) {
                            if (!it.hasNext()) {
                                xa7Var = messageObject;
                                jArr = t;
                                f6 = f8;
                                break;
                            }
                            ArrayList arrayList2 = (ArrayList) it.next();
                            if (arrayList2 != null) {
                                int size = arrayList2.size();
                                xa7Var = messageObject;
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= size) {
                                        jArr = t;
                                        f6 = f8;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i6);
                                    int i7 = i6 + 1;
                                    hfa hfaVar3 = (hfa) obj;
                                    jArr = t;
                                    ArrayList arrayList3 = hfaVar3.z;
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
                                            TLRPC.Message message = (TLRPC.Message) obj2;
                                            if (message != null && message.id == j1) {
                                                hfaVar2 = hfaVar3;
                                                break;
                                            }
                                            size2 = i9;
                                        }
                                        if (hfaVar2 != null) {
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
                                if (hfaVar2 != null) {
                                    break;
                                }
                                t = jArr;
                                messageObject = xa7Var;
                                f8 = f6;
                            }
                        }
                        hfaVar = hfaVar2;
                    } else {
                        xa7Var = messageObject;
                        jArr = t;
                        f6 = f8;
                        hfaVar = null;
                    }
                    if (hfaVar != null && i >= 0 && i < hfaVar.z.size()) {
                        j1 = ((TLRPC.Message) hfaVar.z.get(i)).id;
                    }
                    boolean z2 = B.c.indexOfKey(j1) >= 0 || B.d.indexOfKey(j1) >= 0;
                    if (jArr == null && z2) {
                        radialProgress2.n(true, 1.0f);
                        uj5Var.b(uj5Var.y ? 6 : uj5Var.a());
                    }
                } else {
                    xa7Var = messageObject;
                    f6 = f8;
                    if (og4.I(i5).V(uj5Var.x)) {
                        uj5Var.b(3);
                    } else {
                        uj5Var.b(uj5Var.a());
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
                messageObject = xa7Var;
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
                this.l.c(canvas, od2Var2, i10, i11, 1.0f, od2Var2.rd);
                canvas2 = canvas;
                od2Var = od2Var2;
                canvas2.restore();
                canvas2.restore();
                od2Var.invalidate();
            } else {
                od2Var = od2Var2;
            }
            int i12 = 0;
            while (true) {
                int size3 = arrayList.size();
                rectF = this.v;
                if (i12 >= size3) {
                    break;
                }
                uj5 uj5Var2 = (uj5) arrayList.get(i12);
                if (uj5Var2.Q != null) {
                    float M = nm.M(11.4f) + uj5Var2.Q.c;
                    float M2 = nm.M(17.0f);
                    float M3 = nm.M(5.0f);
                    float f24 = this.d + uj5Var2.a + M3;
                    float f25 = this.e + uj5Var2.b + M3;
                    rectF.set(f24, f25, M + f24, f25 + M2);
                    if (this.r == null || rectF.right <= ((this.d + this.g) - (nm.M(11.32f) + this.r.c)) - M3 || rectF.top > this.e + M3) {
                        this.t.rewind();
                        float f26 = M2 / 2.0f;
                        this.t.addRoundRect(rectF, f26, f26, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.t);
                        f5 = f23;
                        d(canvas2, f5);
                        canvas2.drawColor(aje.q1(1.0f, TLObject.FLAG_30));
                        uj5Var2.Q.c(this.d + uj5Var2.a + M3 + nm.M(5.66f), f26 + this.e + uj5Var2.b + M3, 1.0f, -1, canvas2);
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
                float M4 = nm.M(28.0f) + this.q.c;
                float M5 = nm.M(32.0f);
                float f27 = this.d;
                float f28 = this.g;
                float x = mq1.x(f28, M4, 2.0f, f27);
                f = 5.66f;
                float f29 = this.e;
                f2 = 11.32f;
                float f30 = this.h;
                f3 = 5.0f;
                rectF.set(x, mq1.x(f30, M5, 2.0f, f29), rh4.x(f28, M4, 2.0f, f27), rh4.x(f30, M5, 2.0f, f29));
                this.t.rewind();
                float f31 = M5 / 2.0f;
                this.t.addRoundRect(rectF, f31, f31, Path.Direction.CW);
                canvas2.save();
                canvas2.scale(a, a, (this.g / 2.0f) + this.d, (this.h / 2.0f) + this.e);
                canvas2.save();
                canvas2.clipPath(this.t);
                f4 = f22;
                d(canvas2, f4);
                canvas2.drawColor(aje.q1(f4, 1342177280));
                this.q.c(nm.M(14.0f) + (((this.g / 2.0f) + this.d) - (M4 / 2.0f)), this.e + (this.h / 2.0f), f4, -1, canvas2);
                canvas2.restore();
                if (od2Var.getDelegate() == null || !od2Var.getDelegate().p1(od2Var, 5)) {
                    qh6 qh6Var = this.k;
                    if (qh6Var != null && !qh6Var.d() && !this.k.c()) {
                        this.k.a();
                    }
                } else {
                    qh6 qh6Var2 = this.k;
                    if (qh6Var2 == null) {
                        qh6 qh6Var3 = new qh6();
                        this.k = qh6Var3;
                        qh6Var3.setCallback(od2Var);
                        this.k.h(aje.q1(0.1f, -1), aje.q1(0.3f, -1), aje.q1(0.35f, -1), aje.q1(0.8f, -1));
                        qh6 qh6Var4 = this.k;
                        qh6Var4.D = true;
                        qh6Var4.x.setStrokeWidth(nm.O(1.25f));
                    } else if (qh6Var2.c() || this.k.d()) {
                        qh6 qh6Var5 = this.k;
                        qh6Var5.b = -1L;
                        qh6Var5.c = -1L;
                    }
                }
                qh6 qh6Var6 = this.k;
                if (qh6Var6 != null) {
                    qh6Var6.f(rectF);
                    this.k.k(f31);
                    this.k.setAlpha((int) (f4 * 255.0f));
                    this.k.draw(canvas2);
                }
                canvas2.restore();
            }
            if (this.r == null || f4 >= 1.0f || !a()) {
                return;
            }
            float timeAlpha = od2Var.getTimeAlpha() * (1.0f - f4);
            float M6 = nm.M(f2) + this.r.c;
            float M7 = nm.M(17.0f);
            float M8 = nm.M(f3);
            float f32 = this.d + this.g;
            float f33 = this.e + M8;
            rectF.set((f32 - M6) - M8, f33, f32 - M8, f33 + M7);
            this.t.rewind();
            float f34 = M7 / 2.0f;
            this.t.addRoundRect(rectF, f34, f34, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(this.t);
            canvas2.drawColor(aje.q1(timeAlpha, TLObject.FLAG_30));
            this.r.c(nm.M(f) + (((this.d + this.g) - M6) - M8), f34 + this.e + M8, timeAlpha, -1, canvas2);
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
            od2 od2Var = this.a;
            int j1 = od2Var.getMessageObject() != null ? od2Var.getMessageObject().j1() : 0;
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
                uj5 uj5Var = (uj5) arrayList.get(i5);
                if (uj5Var.f.C() && uj5Var.f.m() != null) {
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
                    uj5 uj5Var2 = (uj5) arrayList.get(i7);
                    uj5Var2.f.g0(uj5Var2.a, uj5Var2.b, uj5Var2.c - r4, uj5Var2.d - r7);
                    uj5Var2.f.g(canvas2);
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

    public final uj5 e(float f, float f2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((uj5) arrayList.get(i)).f.G(f, f2)) {
                return (uj5) arrayList.get(i);
            }
            i++;
        }
    }

    public final void f() {
        if (!this.C) {
            return;
        }
        this.C = false;
        oxa oxaVar = this.l;
        if (oxaVar != null) {
            oxaVar.a(this.a);
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                return;
            }
            uj5 uj5Var = (uj5) arrayList.get(i);
            if (uj5Var.R) {
                uj5Var.R = false;
                uj5Var.f.J();
            }
            i++;
        }
    }

    public final boolean g(MotionEvent motionEvent) {
        boolean z;
        uj5 uj5Var;
        od2 od2Var;
        boolean z2;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            uj5 e = e(x, y);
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
            uj5 e2 = e(x, y);
            if (e2 != null) {
                RadialProgress2 radialProgress22 = e2.L;
                if (radialProgress22.i.q != 4 && radialProgress22.a.contains(x, y)) {
                    z = true;
                    uj5Var = this.o;
                    if (uj5Var != null && uj5Var == e2) {
                        od2Var = this.a;
                        if (od2Var.getDelegate() != null && motionEvent.getAction() == 1) {
                            xa7 messageObject = od2Var.getMessageObject();
                            if (this.p || !z || e2.L.i.q != 3 || messageObject == null) {
                                hd2 delegate = od2Var.getDelegate();
                                uj5 uj5Var2 = this.o;
                                ImageReceiver imageReceiver = uj5Var2.f;
                                efc efcVar = uj5Var2.J;
                                motionEvent.getX();
                                motionEvent.getY();
                                delegate.u(od2Var, efcVar);
                            } else if (messageObject.A4()) {
                                vfa.B(messageObject.K1).f(messageObject);
                            }
                        }
                    }
                    this.p = false;
                    this.o = null;
                }
            }
            z = false;
            uj5Var = this.o;
            if (uj5Var != null) {
                od2Var = this.a;
                if (od2Var.getDelegate() != null) {
                    xa7 messageObject2 = od2Var.getMessageObject();
                    if (this.p) {
                    }
                    hd2 delegate2 = od2Var.getDelegate();
                    uj5 uj5Var22 = this.o;
                    ImageReceiver imageReceiver2 = uj5Var22.f;
                    efc efcVar2 = uj5Var22.J;
                    motionEvent.getX();
                    motionEvent.getY();
                    delegate2.u(od2Var, efcVar2);
                }
            }
            this.p = false;
            this.o = null;
        }
        this.n.c(this.o != null);
        return this.o != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:376:0x0736, code lost:
    
        if (r14 > r3[2]) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0740, code lost:
    
        if (r3[2] > r3[3]) goto L186;
     */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0751  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(xa7 xa7Var) {
        TLRPC.Message message;
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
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
        xa7 xa7Var2;
        ArrayList<efc> arrayList;
        ArrayList arrayList2;
        oa7 oa7Var;
        vj5 vj5Var = this;
        if (xa7Var == null || (message = xa7Var.k) == null) {
            return;
        }
        TLRPC.MessageMedia messageMedia = message.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
            tj5 tj5Var = vj5Var.b;
            if (tj5Var == null) {
                tj5Var = new tj5();
                tj5Var.a = new ArrayList();
                tj5Var.b = new ArrayList();
                tj5Var.c = new HashMap();
                tj5Var.h = (short) 800;
                tj5Var.i = 814.0f;
                vj5Var.b = tj5Var;
            }
            tj5Var.a.clear();
            vj5Var.b.a.addAll(tL_messageMediaPaidMedia2.extended_media);
            tj5 tj5Var2 = vj5Var.b;
            float f6 = tj5Var2.i;
            ArrayList arrayList3 = tj5Var2.b;
            arrayList3.clear();
            HashMap hashMap = tj5Var2.c;
            hashMap.clear();
            boolean z = false;
            tj5Var2.e = 0;
            ArrayList arrayList4 = tj5Var2.a;
            int size = arrayList4.size();
            if (size == 0) {
                tj5Var2.d = 0;
                tj5Var2.g = 0.0f;
                tj5Var2.f = 0;
                tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                i = 10;
            } else {
                tj5Var2.h = (short) 800;
                StringBuilder sb = new StringBuilder();
                int i7 = 0;
                boolean z2 = false;
                float f7 = 1.0f;
                while (i7 < size) {
                    efc efcVar = (efc) arrayList4.get(i7);
                    oa7 oa7Var2 = new oa7();
                    oa7Var2.h = i7 == size + (-1) ? true : z;
                    if (efcVar instanceof gfc) {
                        gfc gfcVar = (gfc) efcVar;
                        i5 = gfcVar.w;
                        i6 = gfcVar.h;
                        i4 = i7;
                    } else {
                        boolean z3 = z;
                        if (efcVar instanceof ffc) {
                            TLRPC.MessageMedia messageMedia2 = ((ffc) efcVar).media;
                            if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                                TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) messageMedia2).photo;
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
                                    y = og4.y(photo.sizes, nm.b1(z3), z3, null, z3);
                                    if (y != null) {
                                    }
                                }
                            } else {
                                i4 = i7;
                                if ((messageMedia2 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) messageMedia2).document) != null) {
                                    y = og4.y(document.thumbs, nm.b1(z3), z3, null, z3);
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
                    oa7Var2.g = f8;
                    if (f8 > 1.2f) {
                        sb.append("w");
                    } else if (f8 < 0.8f) {
                        sb.append("n");
                    } else {
                        sb.append("q");
                    }
                    float f9 = oa7Var2.g;
                    f7 += f9;
                    if (f9 > 2.0f) {
                        z2 = true;
                    }
                    hashMap.put(efcVar, oa7Var2);
                    arrayList3.add(oa7Var2);
                    i7 = i4 + 1;
                    z = false;
                }
                float f10 = 1.0f;
                int M = nm.M(120.0f);
                float M2 = nm.M(120.0f);
                Point point = nm.q;
                int min = (int) (M2 / (Math.min(point.x, point.y) / tj5Var2.h));
                float M3 = nm.M(40.0f);
                float min2 = Math.min(point.x, point.y);
                float f11 = tj5Var2.h;
                int i9 = (int) (M3 / (min2 / f11));
                float f12 = f11 / f6;
                float f13 = f7 / size;
                float M4 = nm.M(100.0f) / f6;
                if (size == 1) {
                    oa7 oa7Var3 = (oa7) arrayList3.get(0);
                    float f14 = oa7Var3.g;
                    short s = tj5Var2.h;
                    if (f14 >= 1.0f) {
                        f4 = s;
                        f5 = ((f4 / f14) / f4) * f6;
                    } else {
                        f4 = s * ((f14 * f6) / f6);
                        f5 = f6;
                    }
                    oa7Var3.a(f5 / f6, 0, 0, 0, 0, (int) f4, 15);
                    tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                } else {
                    if (z2) {
                        tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                    } else {
                        tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                        if (size == 2 || size == 3 || size == 4) {
                            if (size == 2) {
                                oa7 oa7Var4 = (oa7) arrayList3.get(0);
                                oa7 oa7Var5 = (oa7) arrayList3.get(1);
                                String sb2 = sb.toString();
                                if (sb2.equals("ww") && f13 > f12 * 1.4d) {
                                    float f15 = oa7Var4.g;
                                    float f16 = oa7Var5.g;
                                    if (f15 - f16 < 0.2d) {
                                        float f17 = tj5Var2.h;
                                        float round = Math.round(Math.min(f17 / f15, Math.min(f17 / f16, f6 / 2.0f))) / f6;
                                        oa7Var4.a(round, 0, 0, 0, 0, tj5Var2.h, 7);
                                        oa7Var5.a(round, 0, 0, 1, 1, tj5Var2.h, 11);
                                    }
                                }
                                if (sb2.equals("ww") || sb2.equals("qq")) {
                                    int i10 = tj5Var2.h / 2;
                                    float f18 = i10;
                                    float round2 = Math.round(Math.min(f18 / oa7Var4.g, Math.min(f18 / oa7Var5.g, f6))) / f6;
                                    oa7Var4.a(round2, 0, 0, 0, 0, i10, 13);
                                    oa7Var5.a(round2, 1, 1, 0, 0, i10, 14);
                                    tj5Var2.e = 1;
                                } else {
                                    float f19 = tj5Var2.h;
                                    float f20 = oa7Var4.g;
                                    int max = (int) Math.max(f19 * 0.4f, Math.round((f19 / f20) / ((1.0f / oa7Var5.g) + (1.0f / f20))));
                                    int i11 = tj5Var2.h - max;
                                    if (i11 < min) {
                                        max -= min - i11;
                                    } else {
                                        min = i11;
                                    }
                                    float min3 = Math.min(f6, Math.round(Math.min(min / oa7Var4.g, max / oa7Var5.g))) / f6;
                                    oa7Var4.a(min3, 0, 0, 0, 0, min, 13);
                                    oa7Var5.a(min3, 1, 1, 0, 0, max, 14);
                                    tj5Var2.e = 1;
                                }
                            } else if (size == 3) {
                                oa7 oa7Var6 = (oa7) arrayList3.get(0);
                                oa7 oa7Var7 = (oa7) arrayList3.get(1);
                                oa7 oa7Var8 = (oa7) arrayList3.get(2);
                                if (sb.charAt(0) == 'n') {
                                    float f21 = oa7Var7.g;
                                    float min4 = Math.min(f6 * 0.5f, Math.round((tj5Var2.h * f21) / (oa7Var8.g + f21)));
                                    float f22 = f6 - min4;
                                    int max2 = (int) Math.max(min, Math.min(tj5Var2.h * 0.5f, Math.round(Math.min(oa7Var8.g * min4, oa7Var7.g * f22))));
                                    int round3 = Math.round(Math.min((oa7Var6.g * f6) + i9, tj5Var2.h - max2));
                                    oa7Var6.a(1.0f, 0, 0, 0, 1, round3, 13);
                                    float f23 = f22 / f6;
                                    oa7Var7.a(f23, 1, 1, 0, 0, max2, 6);
                                    float f24 = min4 / f6;
                                    oa7Var8.a(f24, 1, 1, 1, 1, max2, 10);
                                    short s2 = tj5Var2.h;
                                    oa7Var8.i = s2;
                                    oa7Var6.m = new float[]{f24, f23};
                                    oa7Var7.i = s2 - round3;
                                    oa7Var8.j = round3;
                                    tj5Var2.e = 1;
                                } else {
                                    float round4 = Math.round(Math.min(tj5Var2.h / oa7Var6.g, 0.66f * f6)) / f6;
                                    oa7Var6.a(round4, 0, 1, 0, 0, tj5Var2.h, 7);
                                    int i12 = tj5Var2.h / 2;
                                    float f25 = i12;
                                    float min5 = Math.min(f6 - round4, Math.round(Math.min(f25 / oa7Var7.g, f25 / oa7Var8.g))) / f6;
                                    float f26 = min5 < M4 ? M4 : min5;
                                    oa7Var7.a(f26, 0, 0, 1, 1, i12, 9);
                                    oa7Var8.a(f26, 1, 1, 1, 1, i12, 10);
                                    tj5Var2.e = 1;
                                }
                            } else {
                                oa7 oa7Var9 = (oa7) arrayList3.get(0);
                                oa7 oa7Var10 = (oa7) arrayList3.get(1);
                                oa7 oa7Var11 = (oa7) arrayList3.get(2);
                                oa7 oa7Var12 = (oa7) arrayList3.get(3);
                                if (sb.charAt(0) == 'w') {
                                    float round5 = Math.round(Math.min(tj5Var2.h / oa7Var9.g, f6 * 0.66f)) / f6;
                                    oa7Var9.a(round5, 0, 2, 0, 0, tj5Var2.h, 7);
                                    float round6 = Math.round(tj5Var2.h / ((oa7Var10.g + oa7Var11.g) + oa7Var12.g));
                                    float f27 = min;
                                    int max3 = (int) Math.max(f27, Math.min(tj5Var2.h * 0.4f, oa7Var10.g * round6));
                                    int max4 = (int) Math.max(Math.max(f27, tj5Var2.h * 0.33f), oa7Var12.g * round6);
                                    int i13 = (tj5Var2.h - max3) - max4;
                                    if (i13 < nm.M(58.0f)) {
                                        int M5 = nm.M(58.0f) - i13;
                                        i13 = nm.M(58.0f);
                                        int i14 = M5 / 2;
                                        max3 -= i14;
                                        max4 -= M5 - i14;
                                    }
                                    int i15 = max3;
                                    float min6 = Math.min(f6 - round5, round6) / f6;
                                    float f28 = min6 < M4 ? M4 : min6;
                                    oa7Var10.a(f28, 0, 0, 1, 1, i15, 9);
                                    oa7Var11.a(f28, 1, 1, 1, 1, i13, 8);
                                    oa7Var12.a(f28, 2, 2, 1, 1, max4, 10);
                                    tj5Var2.e = 2;
                                } else {
                                    int max5 = Math.max(min, Math.round(f6 / ((1.0f / oa7Var12.g) + ((1.0f / oa7Var11.g) + (1.0f / oa7Var10.g)))));
                                    float f29 = M;
                                    float f30 = max5;
                                    float min7 = Math.min(0.33f, Math.max(f29, f30 / oa7Var10.g) / f6);
                                    float min8 = Math.min(0.33f, Math.max(f29, f30 / oa7Var11.g) / f6);
                                    float f31 = (1.0f - min7) - min8;
                                    int round7 = Math.round(Math.min((oa7Var9.g * f6) + i9, tj5Var2.h - max5));
                                    oa7Var9.a(min7 + min8 + f31, 0, 0, 0, 2, round7, 13);
                                    oa7Var10.a(min7, 1, 1, 0, 0, max5, 6);
                                    oa7Var11.a(min8, 1, 1, 1, 1, max5, 2);
                                    oa7Var11.i = tj5Var2.h;
                                    oa7Var12.a(f31, 1, 1, 2, 2, max5, 10);
                                    short s3 = tj5Var2.h;
                                    oa7Var12.i = s3;
                                    oa7Var10.i = s3 - round7;
                                    oa7Var11.j = round7;
                                    oa7Var12.j = round7;
                                    oa7Var9.m = new float[]{min7, min8, f31};
                                    tj5Var2.e = 1;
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
                            fArr2[i16] = Math.max(f3, ((oa7) arrayList3.get(i16)).g);
                        } else {
                            f3 = f10;
                            fArr2[i16] = Math.min(f3, ((oa7) arrayList3.get(i16)).g);
                        }
                        fArr2[i16] = Math.max(0.66667f, Math.min(1.7f, fArr2[i16]));
                        i16++;
                        f10 = f3;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    for (int i17 = 1; i17 < size2; i17++) {
                        int i18 = size2 - i17;
                        if (i17 <= 3 && i18 <= 3) {
                            float a = tj5Var2.a(0, i17, fArr2);
                            float a2 = tj5Var2.a(i17, size2, fArr2);
                            sj5 sj5Var = new sj5();
                            sj5Var.a = new int[]{i17, i18};
                            sj5Var.b = new float[]{a, a2};
                            arrayList5.add(sj5Var);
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
                                        float a3 = tj5Var2.a(0, i19, fArr2);
                                        int i23 = i19 + i20;
                                        float a4 = tj5Var2.a(i19, i23, fArr2);
                                        float a5 = tj5Var2.a(i23, size2, fArr2);
                                        sj5 sj5Var2 = new sj5();
                                        sj5Var2.a = new int[]{i19, i20, i22};
                                        i3 = i19;
                                        sj5Var2.b = new float[]{a3, a4, a5};
                                        arrayList5.add(sj5Var2);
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
                                            float a6 = tj5Var2.a(0, i24, fArr2);
                                            int i30 = i24 + i25;
                                            float a7 = tj5Var2.a(i24, i30, fArr2);
                                            int i31 = i30 + i27;
                                            float a8 = tj5Var2.a(i30, i31, fArr2);
                                            float a9 = tj5Var2.a(i31, size2, fArr2);
                                            sj5 sj5Var3 = new sj5();
                                            sj5Var3.a = new int[]{i24, i25, i27, i29};
                                            sj5Var3.b = new float[]{a6, a7, a8, a9};
                                            arrayList5.add(sj5Var3);
                                        }
                                        i27++;
                                        i26 = i2;
                                    }
                                }
                                i25++;
                            }
                        }
                    }
                    float f32 = (tj5Var2.h / 3) << 2;
                    sj5 sj5Var4 = null;
                    float f33 = 0.0f;
                    int i32 = 0;
                    while (i32 < arrayList5.size()) {
                        sj5 sj5Var5 = (sj5) arrayList5.get(i32);
                        float f34 = Float.MAX_VALUE;
                        float f35 = f32;
                        int i33 = 0;
                        float f36 = 0.0f;
                        while (true) {
                            float[] fArr3 = sj5Var5.b;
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
                        int[] iArr = sj5Var5.a;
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
                            if (sj5Var4 != null || f2 < f33) {
                                f33 = f2;
                                sj5Var4 = sj5Var5;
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
                        if (sj5Var4 != null) {
                        }
                        f33 = f2;
                        sj5Var4 = sj5Var5;
                        i32++;
                        f32 = f35;
                        fArr2 = fArr;
                    }
                    float[] fArr4 = fArr2;
                    if (sj5Var4 == null) {
                        i = 10;
                        vj5Var = this;
                    } else {
                        int[] iArr2 = sj5Var4.a;
                        int i36 = 0;
                        int i37 = 0;
                        while (i36 < iArr2.length) {
                            int i38 = iArr2[i36];
                            float f38 = sj5Var4.b[i36];
                            int i39 = tj5Var2.h;
                            int i40 = i38 - 1;
                            tj5Var2.e = Math.max(tj5Var2.e, i40);
                            oa7 oa7Var13 = null;
                            int i41 = 0;
                            while (i41 < i38) {
                                int i42 = (int) (fArr4[i37] * f38);
                                i39 -= i42;
                                oa7 oa7Var14 = (oa7) arrayList3.get(i37);
                                int i43 = i36 == 0 ? 4 : 0;
                                sj5 sj5Var6 = sj5Var4;
                                if (i36 == iArr2.length - 1) {
                                    i43 |= 8;
                                }
                                if (i41 == 0) {
                                    i43 |= 1;
                                }
                                if (i41 == i40) {
                                    i43 |= 2;
                                    oa7Var13 = oa7Var14;
                                }
                                int i44 = i41;
                                oa7Var14.a(Math.max(M4, f38 / f6), i44, i41, i36, i36, i42, i43);
                                i37++;
                                i41 = i44 + 1;
                                sj5Var4 = sj5Var6;
                            }
                            oa7Var13.e += i39;
                            oa7Var13.i += i39;
                            i36++;
                            sj5Var4 = sj5Var4;
                        }
                    }
                }
                for (int i45 = 0; i45 < size; i45++) {
                    oa7 oa7Var15 = (oa7) arrayList3.get(i45);
                    if (oa7Var15.b == tj5Var2.e || (oa7Var15.l & 2) != 0) {
                        oa7Var15.i += yv7.d3;
                    }
                    if ((oa7Var15.l & 1) != 0) {
                        oa7Var15.k = true;
                    }
                    if (oa7Var15.k) {
                        int i46 = oa7Var15.i;
                        if (i46 != 1000) {
                            oa7Var15.i = i46 + yv7.s1;
                        }
                        oa7Var15.e += yv7.s1;
                    } else if ((oa7Var15.l & 2) != 0) {
                        int i47 = oa7Var15.i;
                        if (i47 != 1000) {
                            oa7Var15.i = i47 - 108;
                        } else {
                            int i48 = oa7Var15.j;
                            if (i48 != 0) {
                                oa7Var15.j = i48 + yv7.s1;
                            }
                        }
                    }
                }
                int i49 = 0;
                while (i49 < size) {
                    oa7 oa7Var16 = (oa7) arrayList3.get(i49);
                    if (oa7Var16.a == 0) {
                        oa7Var16.i += yv7.d3;
                    }
                    if ((oa7Var16.l & 2) != 0) {
                        oa7Var16.k = true;
                    }
                    tj5Var2.e = Math.max(tj5Var2.e, (int) oa7Var16.b);
                    tj5Var2.f = Math.max(tj5Var2.f, (int) oa7Var16.d);
                    byte b = oa7Var16.c;
                    byte b2 = oa7Var16.d;
                    byte b3 = oa7Var16.a;
                    int i50 = (b2 - b) + 1;
                    float[] fArr5 = new float[i50];
                    Arrays.fill(fArr5, 0.0f);
                    int size3 = arrayList3.size();
                    int i51 = 0;
                    while (i51 < size3) {
                        oa7 oa7Var17 = (oa7) arrayList3.get(i51);
                        if (oa7Var17 != oa7Var16 && oa7Var17.b < b3) {
                            int min9 = Math.min((int) oa7Var17.d, (int) b2) - b;
                            int max6 = Math.max(oa7Var17.c - b, 0);
                            while (max6 <= min9) {
                                fArr5[max6] = fArr5[max6] + oa7Var17.e;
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
                    oa7Var16.o = f39;
                    i49 = i52 + 1;
                }
                for (int i54 = 0; i54 < size; i54++) {
                    oa7 oa7Var18 = (oa7) arrayList3.get(i54);
                    byte b4 = oa7Var18.c;
                    int i55 = tj5Var2.e + 1;
                    float[] fArr6 = new float[i55];
                    Arrays.fill(fArr6, 0.0f);
                    int size4 = arrayList3.size();
                    for (int i56 = 0; i56 < size4; i56++) {
                        oa7 oa7Var19 = (oa7) arrayList3.get(i56);
                        if (oa7Var19 != oa7Var18 && oa7Var19.d < b4) {
                            for (int i57 = oa7Var19.a; i57 <= oa7Var19.b; i57++) {
                                fArr6[i57] = fArr6[i57] + oa7Var19.f;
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
                    oa7Var18.n = f41;
                }
                int[] iArr3 = new int[10];
                Arrays.fill(iArr3, 0);
                int size5 = arrayList3.size();
                for (int i59 = 0; i59 < size5; i59++) {
                    oa7 oa7Var20 = (oa7) arrayList3.get(i59);
                    int i60 = oa7Var20.e;
                    for (int i61 = oa7Var20.c; i61 <= oa7Var20.d; i61++) {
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
                tj5Var2.d = i62;
                float[] fArr7 = new float[10];
                Arrays.fill(fArr7, 0.0f);
                int size6 = arrayList3.size();
                for (int i65 = 0; i65 < size6; i65++) {
                    oa7 oa7Var21 = (oa7) arrayList3.get(i65);
                    float f43 = oa7Var21.f;
                    for (int i66 = oa7Var21.a; i66 <= oa7Var21.b; i66++) {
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
                tj5Var2.g = f44;
                vj5Var = this;
            }
            int i68 = vj5Var.m;
            od2 od2Var = vj5Var.a;
            if (i68 > 0) {
                vj5Var.f = i68;
                xa7Var2 = xa7Var;
            } else {
                if (nm.S1()) {
                    vj5Var.f = nm.S0() - nm.M(122.0f);
                    xa7Var2 = xa7Var;
                } else {
                    xa7Var2 = xa7Var;
                    vj5Var.f = Math.min(od2Var.getParentWidth(), nm.q.y) - nm.M((od2Var.U(xa7Var2) ? i : 0) + 64);
                }
                boolean o3 = od2Var.o3();
                int i69 = vj5Var.f;
                if (o3) {
                    vj5Var.f = i69 - nm.M(52.0f);
                } else {
                    vj5Var.f = i69 - od2Var.getCompactAvatarColumnWidth();
                }
            }
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia3 = tL_messageMediaPaidMedia;
            int i70 = 0;
            while (true) {
                int size7 = tL_messageMediaPaidMedia3.extended_media.size();
                arrayList = tL_messageMediaPaidMedia3.extended_media;
                arrayList2 = vj5Var.c;
                if (i70 >= size7) {
                    break;
                }
                efc efcVar2 = arrayList.get(i70);
                uj5 uj5Var = i70 >= arrayList2.size() ? null : (uj5) arrayList2.get(i70);
                if (uj5Var == null) {
                    tj5 tj5Var3 = vj5Var.b;
                    if (efcVar2 == null) {
                        tj5Var3.getClass();
                        oa7Var = null;
                    } else {
                        oa7Var = (oa7) tj5Var3.c.get(efcVar2);
                    }
                    uj5 uj5Var2 = new uj5(od2Var, xa7Var2, efcVar2, tL_messageMediaPaidMedia3.extended_media.size() != 1, (int) ((oa7Var.e / 1000.0f) * vj5Var.f), (int) (oa7Var.f * vj5Var.b.i));
                    String str = efcVar2.attachPath;
                    if (str != null) {
                        uj5Var2.K = str;
                    } else if (tL_messageMediaPaidMedia3.extended_media.size() == 1) {
                        TLRPC.Message message2 = xa7Var2.k;
                        uj5Var2.K = message2 != null ? message2.attachPath : null;
                    }
                    if (!TextUtils.isEmpty(uj5Var2.K)) {
                        au3.q(od2Var.g6).a(uj5Var2.K, xa7Var2, uj5Var2);
                        if (xa7Var2.A4()) {
                            uj5Var2.L.n(false, efcVar2.uploadProgress);
                        }
                    }
                    if (od2Var.R0 && !uj5Var2.R) {
                        uj5Var2.R = true;
                        uj5Var2.f.H();
                    }
                    arrayList2.add(uj5Var2);
                } else {
                    uj5Var.c(efcVar2, xa7Var2);
                }
                i70++;
            }
            int size8 = arrayList.size();
            while (size8 < arrayList2.size()) {
                uj5 uj5Var3 = size8 >= arrayList2.size() ? null : (uj5) arrayList2.get(size8);
                if (uj5Var3 != null) {
                    if (uj5Var3.R) {
                        uj5Var3.R = false;
                        uj5Var3.f.J();
                    }
                    arrayList2.remove(size8);
                    size8--;
                }
                size8++;
            }
            i(xa7Var);
            tj5 tj5Var4 = vj5Var.b;
            vj5Var.g = (int) ((tj5Var4.d / 1000.0f) * vj5Var.f);
            vj5Var.h = (int) (tj5Var4.g * tj5Var4.i);
            if (vj5Var.i) {
                qfe qfeVar = new qfe(s7b.j1(false, ki6.H(',', "UnlockPaidContent", (int) tL_messageMediaPaidMedia3.stars_amount), 0.7f, null), 14.0f, nm.o());
                vj5Var.q = qfeVar;
                if (qfeVar.c > vj5Var.g - nm.M(30.0f)) {
                    vj5Var.q = new qfe(s7b.j1(false, ki6.H(',', "UnlockPaidContentShort", (int) tL_messageMediaPaidMedia3.stars_amount), 0.7f, null), 14.0f, nm.o());
                }
            }
            if (vj5Var.r == null || vj5Var.s != tL_messageMediaPaidMedia3.stars_amount) {
                long j = tL_messageMediaPaidMedia3.stars_amount;
                vj5Var.s = j;
                vj5Var.r = new qfe(s7b.c1(ki6.H(',', "PaidMediaPrice", (int) j), 0.9f, null), 12.0f, nm.o());
            }
        }
    }

    public final void i(xa7 xa7Var) {
        int compactAvatarColumnWidth;
        float f;
        boolean z;
        boolean z2;
        int i;
        od2 od2Var = this.a;
        boolean z3 = false;
        boolean z4 = od2Var.tb > 0 || (od2Var.z1 && !TextUtils.isEmpty(xa7Var.z));
        boolean z5 = ((od2Var.z1 || TextUtils.isEmpty(xa7Var.z)) && od2Var.R.p && !od2Var.F7) ? false : true;
        int i2 = this.m;
        float f2 = 1000.0f;
        if (i2 > 0) {
            f = 1000.0f / this.b.d;
            this.f = i2;
        } else {
            if (nm.S1()) {
                this.f = nm.S0() - nm.M(122.0f);
            } else {
                this.f = Math.min(od2Var.getParentWidth(), nm.q.y) - nm.M((od2Var.U(xa7Var) ? 10 : 0) + 64);
            }
            boolean o3 = od2Var.o3();
            int i3 = this.f;
            if (o3) {
                compactAvatarColumnWidth = i3 - nm.M(52.0f);
                this.f = compactAvatarColumnWidth;
            } else {
                compactAvatarColumnWidth = i3 - od2Var.getCompactAvatarColumnWidth();
                this.f = compactAvatarColumnWidth;
            }
            i2 = compactAvatarColumnWidth;
            f = 1.0f;
        }
        tj5 tj5Var = this.b;
        this.g = (int) ((tj5Var.d / 1000.0f) * f * i2);
        this.h = (int) (tj5Var.g * tj5Var.i);
        this.i = false;
        int M = nm.M(1.0f);
        int M2 = nm.M(4.0f);
        char c = 2;
        int M3 = nm.M(r11 - (fna.U0 > 2 ? 2 : 0));
        int min = Math.min(nm.M(3.0f), M3);
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            float f3 = f2;
            oa7 oa7Var = null;
            if (i4 >= arrayList.size()) {
                break;
            }
            uj5 uj5Var = (uj5) arrayList.get(i4);
            tj5 tj5Var2 = this.b;
            char c2 = c;
            efc efcVar = uj5Var.J;
            boolean z6 = z3;
            ImageReceiver imageReceiver = uj5Var.f;
            if (efcVar == null) {
                tj5Var2.getClass();
            } else {
                oa7Var = (oa7) tj5Var2.c.get(efcVar);
            }
            if (oa7Var == null) {
                z = z4;
                z2 = z5;
                i = M;
            } else {
                float f4 = (oa7Var.o / f3) * f;
                float f5 = this.f;
                int i5 = (int) (f4 * f5);
                z = z4;
                float f6 = oa7Var.n;
                float f7 = this.b.i;
                int i6 = (int) (f6 * f7);
                int i7 = (int) ((oa7Var.e / f3) * f * f5);
                int i8 = (int) (oa7Var.f * f7);
                int i9 = i7;
                int i10 = oa7Var.l;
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
                uj5Var.a = i5;
                uj5Var.b = i11;
                i = M;
                uj5Var.c = i5 + i13;
                uj5Var.d = i11 + i14;
                imageReceiver.g0(i5, i11, i13, i14);
                int i15 = oa7Var.l;
                int i16 = i15 & 4;
                int i17 = (i16 == 0 || (i15 & 1) == 0 || z) ? M2 : M3;
                int i18 = (i16 == 0 || (i15 & 2) == 0 || z) ? M2 : M3;
                int i19 = i15 & 8;
                int i20 = (i19 == 0 || (i15 & 1) == 0 || z2) ? M2 : M3;
                int i21 = (i19 == 0 || (i15 & 2) == 0 || z2) ? M2 : M3;
                if (!z2) {
                    if (xa7Var.b4()) {
                        i21 = M2;
                    } else {
                        i20 = M2;
                    }
                }
                if (!z && od2Var.H) {
                    if (xa7Var.b4()) {
                        i18 = min;
                    } else {
                        i17 = min;
                    }
                }
                imageReceiver.p0(i17, i18, i21, i20);
                float[] fArr = uj5Var.s;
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
                if (xa7Var != null && xa7Var.A4()) {
                    uj5Var.b(3);
                }
                this.i = (this.i || uj5Var.h) ? true : z6 ? 1 : 0;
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
        if (this.i) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = xa7Var == null ? null : (TLRPC.TL_messageMediaPaidMedia) xa7Var.k.media;
            if (tL_messageMediaPaidMedia != null) {
                qfe qfeVar = new qfe(s7b.j1(z7, ki6.H(',', "UnlockPaidContent", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, nm.o());
                this.q = qfeVar;
                if (qfeVar.c > this.g - nm.M(30.0f)) {
                    this.q = new qfe(s7b.j1(false, ki6.H(',', "UnlockPaidContentShort", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, nm.o());
                }
            }
        }
    }
}
