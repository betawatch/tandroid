// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yk1 {
    public boolean A;
    public float B;
    public VelocityTracker C;
    public final a4a D;
    public xk1 E;
    public hk1 F;
    public final yd2 a;
    public int b;
    public long c;
    public ab7 d;
    public long e;
    public StaticLayout g;
    public float h;
    public float i;
    public int j;
    public float n;
    public float o;
    public nh6 r;
    public final gn t;
    public tub u;
    public final e61 x;
    public boolean z;
    public final TextPaint f = new TextPaint(1);
    public final Paint k = new Paint(1);
    private final Path l = new Path();
    public int m = bm.M(66.0f);
    public final ArrayList p = new ArrayList();
    private final Path q = new Path();
    public final RectF v = new RectF();
    public final RectF w = new RectF();
    public final Paint y = new Paint(1);
    public boolean s = true;

    public yk1(yd2 yd2Var) {
        this.a = yd2Var;
        this.D = new a4a(yd2Var.getContext(), null);
        this.x = new e61(yd2Var);
        this.t = new gn(350L, yd2Var, f73.h);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(MotionEvent motionEvent) {
        ArrayList arrayList;
        xk1 xk1Var;
        VelocityTracker velocityTracker;
        boolean z;
        VelocityTracker velocityTracker2;
        hk1 hk1Var;
        if (this.d != null) {
            int action = motionEvent.getAction();
            RectF rectF = this.v;
            float M = (rectF.left + bm.M(7.0f)) - this.n;
            int i = 0;
            while (true) {
                arrayList = this.p;
                if (i >= arrayList.size()) {
                    xk1Var = null;
                    break;
                }
                xk1Var = (xk1) arrayList.get(i);
                if (motionEvent.getX() >= M && motionEvent.getX() <= this.m + M && motionEvent.getY() >= rectF.bottom - bm.M(99.0f) && motionEvent.getY() < rectF.bottom) {
                    break;
                }
                M += bm.M(9.0f) + this.m;
                i++;
            }
            boolean contains = this.w.contains(motionEvent.getX(), motionEvent.getY());
            a4a a4aVar = this.D;
            e61 e61Var = this.x;
            yd2 yd2Var = this.a;
            byte b = 1;
            if (action == 0) {
                a4aVar.a();
                if (!this.s) {
                    float x = motionEvent.getX();
                    this.B = x;
                    if (rectF.contains(x, motionEvent.getY())) {
                        z = true;
                        this.z = z;
                        if (z && yd2Var.getParent() != null) {
                            yd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        this.A = false;
                        velocityTracker2 = this.C;
                        if (velocityTracker2 != null) {
                            velocityTracker2.recycle();
                            this.C = null;
                        }
                        this.C = VelocityTracker.obtain();
                        if (xk1Var != null) {
                            xk1Var.n.c(true);
                        }
                        if (contains) {
                            e61Var.c(true);
                        }
                        hk1Var = this.F;
                        if (hk1Var != null) {
                            bm.r(hk1Var);
                            this.F = null;
                        }
                        this.E = xk1Var;
                        if (xk1Var != null) {
                            hk1 hk1Var2 = new hk1(this, xk1Var, b);
                            this.F = hk1Var2;
                            bm.g3(hk1Var2, ViewConfiguration.getLongPressTimeout());
                        }
                        return this.z;
                    }
                }
                z = false;
                this.z = z;
                if (z) {
                    yd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.A = false;
                velocityTracker2 = this.C;
                if (velocityTracker2 != null) {
                }
                this.C = VelocityTracker.obtain();
                if (xk1Var != null) {
                }
                if (contains) {
                }
                hk1Var = this.F;
                if (hk1Var != null) {
                }
                this.E = xk1Var;
                if (xk1Var != null) {
                }
                return this.z;
            }
            if (action == 2) {
                VelocityTracker velocityTracker3 = this.C;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
                if ((this.z && Math.abs(motionEvent.getX() - this.B) >= bm.e) || this.A) {
                    hk1 hk1Var3 = this.F;
                    if (hk1Var3 != null) {
                        bm.r(hk1Var3);
                        this.F = null;
                    }
                    this.A = true;
                    this.n = Utilities.i(this.n + (this.B - motionEvent.getX()), this.o - (rectF.width() - bm.M(14.0f)), 0.0f);
                    yd2Var.s2();
                    this.B = motionEvent.getX();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        ((xk1) arrayList.get(i2)).n.c(false);
                    }
                    return true;
                }
            } else if (action == 1 || action == 3) {
                hk1 hk1Var4 = this.F;
                if (hk1Var4 != null) {
                    bm.r(hk1Var4);
                    this.F = null;
                }
                VelocityTracker velocityTracker4 = this.C;
                if (velocityTracker4 != null) {
                    velocityTracker4.addMovement(motionEvent);
                }
                boolean z2 = this.A;
                this.A = false;
                if (action == 1) {
                    if (z2 || xk1Var == null || !xk1Var.n.i) {
                        if (z2 && (velocityTracker = this.C) != null) {
                            velocityTracker.computeCurrentVelocity(500);
                            a4aVar.c((int) this.n, 0, (int) (-this.C.getXVelocity()), 0, -2147483647, ConnectionsManager.DEFAULT_DATACENTER_ID, 0, 0);
                        } else if (e61Var.i && yd2Var.getDelegate() != null) {
                            yd2Var.getDelegate().d2(yd2Var);
                        }
                    } else if (!xk1Var.g) {
                        TLObject tLObject = xk1Var.o;
                        if (yd2Var.getDelegate() != null) {
                            yd2Var.getDelegate().V1(yd2Var, tLObject, false);
                        }
                    } else if (yd2Var.getDelegate() != null) {
                        yd2Var.getDelegate().z2();
                    }
                }
                e61Var.c(false);
                this.z = false;
                VelocityTracker velocityTracker5 = this.C;
                if (velocityTracker5 != null) {
                    velocityTracker5.recycle();
                    this.C = null;
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((xk1) arrayList.get(i3)).n.c(false);
                }
                return z2;
            }
        }
        return false;
    }

    public final void b() {
        a4a a4aVar = this.D;
        if (a4aVar.b()) {
            float f = a4aVar.j;
            this.n = f;
            this.n = Utilities.i(f, this.o - (this.v.width() - bm.M(14.0f)), 0.0f);
            this.a.s2();
        }
    }

    public final void c(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        Canvas canvas2;
        float f5;
        ArrayList arrayList;
        float f6;
        float f7;
        RectF rectF;
        float f8;
        int i2;
        int i3;
        float f9;
        int i4;
        int i5;
        boolean z;
        float f10;
        boolean z2;
        float[] fArr;
        float f11;
        yd2 yd2Var = this.a;
        fe2 fe2Var = yd2Var.Ab;
        if (this.d != null) {
            b();
            int i6 = 1;
            float f12 = 0.0f;
            if (this.g != null) {
                canvas.save();
                float width = (yd2Var.getWidth() - this.g.getWidth()) / 2.0f;
                RectF rectF2 = bm.P;
                rectF2.set((this.h + width) - bm.M(8.66f), bm.M(4.0f), this.i + width + bm.M(8.66f), bm.M(10.66f) + this.j);
                float M = bm.M(11.0f);
                yd2Var.E3();
                canvas.drawRoundRect(rectF2, M, M, yd2Var.Z1(1.0f, yd2Var.Z8 ? 2 : 1));
                canvas.translate(width, bm.M(7.33f));
                this.f.setColor(cyb.u0(cyb.Tc, yd2Var.ic));
                this.g.draw(canvas);
                canvas.restore();
                f = bm.M(10.66f) + this.j + 0.0f;
            } else {
                f = 0.0f;
            }
            float i7 = Utilities.i(((fe2Var.M2 ? d() ? fe2Var.L1 : 1.0f - fe2Var.L1 : d() ? 1.0f : 0.0f) - 0.3f) / 0.7f, 1.0f, 0.0f);
            if (i7 > 0.0f) {
                int width2 = yd2Var.getWidth() - bm.M(18.0f);
                this.m = (int) (width2 > bm.M(441.0f) ? bm.M(66.0f) : Math.max((width2 / 4.5f) - bm.M(9.0f), bm.M(66.0f)));
                ArrayList arrayList2 = this.p;
                this.o = ((arrayList2.size() - 1) * bm.M(9.0f)) + (arrayList2.size() * r4);
                int min = (int) Math.min(width2, this.m * 6.5f);
                RectF rectF3 = this.v;
                rectF3.set((yd2Var.getWidth() - min) / 2.0f, bm.M(10.0f) + f, (yd2Var.getWidth() + min) / 2.0f, f + bm.M(138.0f));
                this.n = Utilities.i(this.n, this.o - (rectF3.width() - bm.M(14.0f)), 0.0f);
                if (Math.abs(i7 - (-1.0f)) < 0.001f) {
                    f4 = 2.0f;
                    f2 = 6.0f;
                    f3 = 8.0f;
                    i = 2;
                } else {
                    float M2 = bm.M(16.66f) * 2.0f;
                    float f13 = rectF3.bottom;
                    f2 = 6.0f;
                    this.l.rewind();
                    RectF rectF4 = bm.P;
                    f3 = 8.0f;
                    float f14 = rectF3.left;
                    f4 = 2.0f;
                    float f15 = rectF3.top;
                    i = 2;
                    rectF4.set(f14, f15, f14 + M2, f15 + M2);
                    this.l.arcTo(rectF4, -90.0f, -90.0f);
                    float f16 = rectF3.left;
                    float f17 = f13 - M2;
                    rectF4.set(f16, f17, f16 + M2, f13);
                    this.l.arcTo(rectF4, -180.0f, -90.0f);
                    float f18 = rectF3.right;
                    rectF4.set(f18 - M2, f17, f18, f13);
                    this.l.arcTo(rectF4, -270.0f, -90.0f);
                    float f19 = rectF3.right;
                    float f20 = rectF3.top;
                    rectF4.set(f19 - M2, f20, f19, M2 + f20);
                    this.l.arcTo(rectF4, 0.0f, -90.0f);
                    this.l.lineTo(rectF3.centerX() + bm.M(8.0f), rectF3.top);
                    this.l.lineTo(rectF3.centerX(), rectF3.top - bm.M(6.0f));
                    this.l.lineTo(rectF3.centerX() - bm.M(8.0f), rectF3.top);
                    this.l.close();
                }
                canvas.save();
                float f21 = (i7 * 0.6f) + 0.4f;
                canvas.scale(f21, f21, rectF3.centerX(), rectF3.top - bm.M(f2));
                int u0 = cyb.u0(cyb.la, yd2Var.ic);
                Paint paint = this.k;
                paint.setColor(u0);
                paint.setAlpha((int) (i7 * 255.0f));
                paint.setShadowLayer(bm.O(1.0f), 0.0f, bm.O(0.33f), hp2.o(-16777216, (int) (27.0f * i7)));
                canvas.drawPath(this.l, paint);
                canvas.clipPath(this.l);
                tub tubVar = this.u;
                if (tubVar != null) {
                    f5 = 20.0f;
                    arrayList = arrayList2;
                    tubVar.c(rectF3.left + bm.M(17.0f), rectF3.top + bm.M(20.0f), i7, cyb.u0(cyb.A6, yd2Var.ic), canvas);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    f5 = 20.0f;
                    arrayList = arrayList2;
                }
                float d = this.t.d(this.s);
                float M3 = (rectF3.left + bm.M(7.0f)) - this.n;
                float M4 = bm.M(9.0f) + this.m;
                int floor = (int) Math.floor(((rectF3.left - min) - M3) / M4);
                int ceil = (int) Math.ceil((rectF3.right - M3) / M4);
                boolean z3 = false;
                if (d < 1.0f) {
                    int max = Math.max(0, floor);
                    float f22 = 0.1f;
                    while (max < Math.min(ceil + 1, arrayList.size())) {
                        xk1 xk1Var = (xk1) arrayList.get(max);
                        canvas2.save();
                        canvas2.translate((max * M4) + M3, rectF3.bottom - bm.M(99.0f));
                        int i8 = this.m;
                        float f23 = (1.0f - d) * i7;
                        ad0[] ad0VarArr = xk1Var.b;
                        float f24 = f12;
                        boolean z4 = xk1Var.g;
                        boolean z5 = z3;
                        Drawable drawable = xk1Var.h;
                        int i9 = i6;
                        ImageReceiver[] imageReceiverArr = xk1Var.c;
                        float f25 = M4;
                        yd2 yd2Var2 = xk1Var.a;
                        int i10 = floor;
                        e61 e61Var = xk1Var.n;
                        int i11 = ceil;
                        tub tubVar2 = xk1Var.k;
                        int i12 = max;
                        Paint paint2 = xk1Var.j;
                        canvas2.save();
                        ArrayList arrayList3 = arrayList;
                        float a = e61Var.a(0.075f);
                        float f26 = i8;
                        float f27 = f26 / f4;
                        canvas2.scale(a, a, f27, bm.M(99.0f) / f4);
                        Paint paint3 = xk1Var.i;
                        paint3.setStrokeWidth(bm.M(2.66f));
                        paint3.setColor(cyb.u0(cyb.la, yd2Var2.ic));
                        int length = imageReceiverArr.length - 1;
                        while (length >= 0) {
                            int i13 = length;
                            float length2 = (f27 - (((imageReceiverArr.length - 1) * bm.M(7.0f)) / f4)) + (bm.M(7.0f) * i13);
                            float M5 = (bm.M(54.0f) / f4) + bm.M(10.0f);
                            boolean z6 = z4;
                            RectF rectF5 = rectF3;
                            if (imageReceiverArr.length > i9) {
                                canvas2.drawCircle(length2, M5, bm.M(54.0f) / f4, paint3);
                            }
                            imageReceiverArr[i13].i0(length2 - (bm.M(54.0f) / f4), M5 - (bm.M(54.0f) / f4), bm.M(54.0f), bm.M(54.0f));
                            imageReceiverArr[i13].setAlpha(f23);
                            imageReceiverArr[i13].h(canvas2, null);
                            length = i13 - 1;
                            z4 = z6;
                            rectF3 = rectF5;
                            yd2Var = yd2Var;
                            i9 = 1;
                        }
                        yd2 yd2Var3 = yd2Var;
                        RectF rectF6 = rectF3;
                        boolean z7 = z4;
                        if (tubVar2 != null) {
                            tubVar2.p = i8 - bm.M(32.0f);
                            float j = tubVar2.j() + bm.M(drawable != null ? 17.0f : f3);
                            float M6 = bm.M(1.0f) + bm.M(54.0f) + bm.M(10.0f);
                            f8 = 32.0f;
                            bm.P.set((f26 - j) / f4, M6 - bm.M(14.33f), (f26 + j) / f4, M6);
                            if (!xk1Var.m) {
                                if (z7) {
                                    paint2.setColor(cyb.s(cyb.u0(cyb.la, yd2Var2.ic), cyb.p1(0.85f, cyb.u0(cyb.s6, yd2Var2.ic))));
                                    xk1Var.m = true;
                                } else {
                                    Drawable drawable2 = imageReceiverArr[z5 ? 1 : 0].n0;
                                    if (drawable2 instanceof BitmapDrawable) {
                                        Bitmap bitmap = ((BitmapDrawable) drawable2).getBitmap();
                                        try {
                                            int pixel = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() - 2);
                                            fArr = new float[3];
                                            hp2.c(Color.red(pixel), Color.green(pixel), Color.blue(pixel), fArr);
                                            f11 = fArr[1];
                                        } catch (Exception e) {
                                            z2 = true;
                                            bg4.g(e, true);
                                        }
                                        if (f11 > 0.05f && f11 < 0.95f) {
                                            float f28 = fArr[i];
                                            if (f28 > 0.02f && f28 < 0.98f) {
                                                fArr[1] = 0.25f;
                                                fArr[i] = cyb.I.o() ? 0.35f : 0.65f;
                                                paint2.setColor(hp2.a(fArr));
                                                z2 = true;
                                                xk1Var.m = z2;
                                            }
                                        }
                                        fArr[1] = f24;
                                        fArr[i] = cyb.I.o() ? 0.38f : 0.7f;
                                        paint2.setColor(hp2.a(fArr));
                                        z2 = true;
                                        xk1Var.m = z2;
                                    } else if (!xk1Var.l) {
                                        try {
                                            int b = ad0VarArr[z5 ? 1 : 0].b();
                                            ad0 ad0Var = ad0VarArr[z5 ? 1 : 0];
                                            boolean z8 = ad0Var.g;
                                            int i14 = ad0Var.e;
                                            if (z8) {
                                                f10 = 0.95f;
                                                ayb i15 = cyb.I.i(z5);
                                                i14 = cyb.y(cyb.I, i15 != null ? i15.c : 0, i14);
                                            } else {
                                                f10 = 0.95f;
                                            }
                                            int f29 = hp2.f(0.5f, b, i14);
                                            float[] fArr2 = new float[3];
                                            hp2.c(Color.red(f29), Color.green(f29), Color.blue(f29), fArr2);
                                            float f30 = fArr2[1];
                                            if (f30 <= 0.05f || f30 >= f10) {
                                                fArr2[i] = Utilities.i(fArr2[i] - f22, 0.6f, 0.3f);
                                            } else {
                                                fArr2[1] = Utilities.i(f30 - 0.06f, 0.4f, f24);
                                                fArr2[i] = Utilities.i(fArr2[i] - 0.08f, 0.5f, 0.2f);
                                            }
                                            paint2.setColor(hp2.a(fArr2));
                                            z = true;
                                        } catch (Exception e2) {
                                            z = true;
                                            bg4.g(e2, true);
                                        }
                                        xk1Var.l = z;
                                    }
                                }
                            }
                            RectF rectF7 = bm.P;
                            canvas2.drawRoundRect(rectF7, bm.M(f3), bm.M(f3), paint2);
                            rectF7.inset((-bm.M(1.0f)) / f4, (-bm.M(1.0f)) / f4);
                            paint3.setStrokeWidth(bm.M(1.0f));
                            canvas2.drawRoundRect(rectF7, bm.M(f3), bm.M(f3), paint3);
                        } else {
                            f8 = 32.0f;
                        }
                        canvas2.restore();
                        int i16 = this.m;
                        TextPaint textPaint = xk1Var.d;
                        canvas2.save();
                        float a2 = e61Var.a(0.075f);
                        float f31 = i16;
                        canvas2.scale(a2, a2, f31 / f4, bm.M(99.0f) / f4);
                        StaticLayout staticLayout = xk1Var.f;
                        if (staticLayout == null || staticLayout.getWidth() != i16) {
                            CharSequence charSequence = xk1Var.e;
                            i2 = i;
                            xk1Var.f = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i16).setMaxLines(i2).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(0).setAlignment(Layout.Alignment.ALIGN_CENTER).build();
                        } else {
                            i2 = i;
                        }
                        if (xk1Var.f != null) {
                            canvas2.save();
                            canvas2.translate((i16 - xk1Var.f.getWidth()) / f4, bm.M(66.33f));
                            i3 = 1;
                            if (imageReceiverArr.length <= 1) {
                                textPaint.setColor(cyb.u0(cyb.Pc, yd2Var2.ic));
                            } else {
                                textPaint.setColor(cyb.u0(cyb.s6, yd2Var2.ic));
                            }
                            textPaint.setAlpha((int) (textPaint.getAlpha() * f23));
                            xk1Var.f.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i3 = 1;
                        }
                        if (tubVar2 != null) {
                            tubVar2.p = i16 - bm.M(f8);
                            float j2 = (f31 - (tubVar2.j() + bm.M(drawable != null ? 17.0f : f3))) / f4;
                            float M7 = bm.M(54.0f) + bm.M(4.165f);
                            if (drawable != null) {
                                drawable.setBounds((int) ((z7 ? tubVar2.j() + bm.M(1.33f) : 0.0f) + j2 + bm.M(3.0f)), (int) ps9.w(drawable.getIntrinsicHeight(), f4, 0.625f, M7), (int) ((drawable.getIntrinsicWidth() * 0.625f) + (z7 ? tubVar2.j() + bm.M(1.33f) : 0.0f) + j2 + bm.M(3.0f)), (int) o40.B(drawable.getIntrinsicHeight(), 2.0f, 0.625f, M7));
                                drawable.draw(canvas2);
                            }
                            tub tubVar3 = xk1Var.k;
                            float M8 = bm.M(!z7 ? 12.66f : 4.0f) + j2;
                            Canvas canvas3 = canvas2;
                            f9 = f22;
                            i4 = i10;
                            i5 = i11;
                            tubVar3.c(M8, M7, f23, -1, canvas3);
                            canvas2 = canvas3;
                        } else {
                            f9 = f22;
                            i4 = i10;
                            i5 = i11;
                        }
                        canvas2.restore();
                        canvas2.restore();
                        max = i12 + 1;
                        floor = i4;
                        ceil = i5;
                        f22 = f9;
                        i = i2;
                        i6 = i3;
                        M4 = f25;
                        arrayList = arrayList3;
                        rectF3 = rectF6;
                        yd2Var = yd2Var3;
                        f12 = 0.0f;
                        z3 = false;
                        f4 = 2.0f;
                    }
                    f6 = f22;
                    f7 = 0.02f;
                } else {
                    f6 = 0.1f;
                    f7 = 0.02f;
                }
                float f32 = M4;
                int i17 = ceil;
                yd2 yd2Var4 = yd2Var;
                RectF rectF8 = rectF3;
                int i18 = floor;
                if (d > 0.0f) {
                    this.q.rewind();
                    for (int max2 = Math.max(0, i18); max2 < i17; max2++) {
                        Path path = this.q;
                        float f33 = (max2 * f32) + M3;
                        float f34 = this.m;
                        Path.Direction direction = Path.Direction.CW;
                        path.addCircle((f34 / 2.0f) + f33, (bm.M(54.0f) / 2.0f) + bm.M(10.0f), bm.M(54.0f) / 2.0f, direction);
                        float f35 = f34 * 0.4f;
                        RectF rectF9 = bm.P;
                        rectF9.set(ds1.y(f34, f35, 2.0f, f33), bm.M(69.0f), io4.f(f34, f35, 2.0f, f33), bm.M(79.0f));
                        path.addRoundRect(rectF9, bm.M(3.0f), bm.M(3.0f), direction);
                        float f36 = f34 * 0.35f;
                        rectF9.set(ds1.y(f34, f36, 2.0f, f33), bm.M(83.0f), io4.f(f34, f36, 2.0f, f33), bm.M(91.0f));
                        path.addRoundRect(rectF9, bm.M(2.5f), bm.M(2.5f), direction);
                    }
                    if (this.r == null) {
                        nh6 nh6Var = new nh6();
                        this.r = nh6Var;
                        nh6Var.m(this.q);
                        this.r.D = false;
                    }
                    int u02 = cyb.u0(cyb.A6, yd2Var4.ic);
                    this.r.h(cyb.p1(0.05f, u02), cyb.p1(0.15f, u02), cyb.p1(f6, u02), cyb.p1(0.3f, u02));
                    nh6 nh6Var2 = this.r;
                    nh6Var2.t = 1.5f;
                    nh6Var2.setAlpha((int) (d * 255.0f));
                    canvas2.save();
                    rectF = rectF8;
                    canvas2.translate(0.0f, rectF.bottom - bm.M(99.0f));
                    this.r.draw(canvas2);
                    canvas2.restore();
                } else {
                    rectF = rectF8;
                }
                float a3 = this.x.a(f7);
                float M9 = rectF.right - bm.M(f5);
                float M10 = rectF.top + bm.M(f5);
                canvas2.save();
                canvas2.scale(a3, a3, M9, M10);
                float M11 = bm.M(1.33f);
                Paint paint4 = this.y;
                paint4.setStrokeWidth(M11);
                canvas2.drawLine(M9 - bm.M(4.0f), M10 - bm.M(4.0f), M9 + bm.M(4.0f), M10 + bm.M(4.0f), paint4);
                canvas.drawLine(M9 - bm.M(4.0f), M10 + bm.M(4.0f), M9 + bm.M(4.0f), M10 - bm.M(4.0f), paint4);
                this.w.set(M9 - bm.M(12.0f), M10 - bm.M(12.0f), M9 + bm.M(12.0f), M10 + bm.M(12.0f));
                canvas.restore();
                canvas.restore();
            }
        }
    }

    public final boolean d() {
        return this.d.i1 && this.p.size() > 0;
    }

    public final void e(ab7 ab7Var) {
        ArrayList arrayList;
        int i;
        int i2;
        this.b = ab7Var.K1;
        this.d = ab7Var;
        this.c = ab7.B0(ab7Var.k);
        lj7.s1(this.b).M0(Long.valueOf(-this.c));
        this.e = -this.c;
        Typeface o = bm.o();
        TextPaint textPaint = this.f;
        textPaint.setTypeface(o);
        textPaint.setTextSize(bm.M(14.0f));
        int i3 = cyb.Tc;
        yd2 yd2Var = this.a;
        textPaint.setColor(cyb.u0(i3, yd2Var.ic));
        this.g = new StaticLayout(hi6.M0(2131752357, null), textPaint, this.d.m1(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.h = r0.getWidth();
        this.i = 0.0f;
        for (int i4 = 0; i4 < this.g.getLineCount(); i4++) {
            this.h = Math.min(this.h, this.g.getLineLeft(i4));
            this.i = Math.max(this.i, this.g.getLineRight(i4));
        }
        this.j = this.g.getHeight();
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.y;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(cyb.u0(cyb.Q5, yd2Var.ic));
        yd2Var.v0 = bm.M(14.66f) + this.j;
        int i5 = 0;
        while (true) {
            arrayList = this.p;
            if (i5 >= arrayList.size()) {
                break;
            }
            xk1 xk1Var = (xk1) arrayList.get(i5);
            int i6 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = xk1Var.c;
                if (i6 < imageReceiverArr.length) {
                    imageReceiverArr[i6].K();
                    i6++;
                }
            }
            i5++;
        }
        arrayList.clear();
        li7 L0 = lj7.s1(this.b).L0(this.c);
        ArrayList arrayList2 = L0 != null ? new ArrayList(L0.b) : new ArrayList();
        int i7 = 0;
        while (i7 < arrayList2.size()) {
            TLObject tLObject = (TLObject) arrayList2.get(i7);
            if ((tLObject instanceof TLRPC.Chat) && !bf2.r0((TLRPC.Chat) tLObject)) {
                arrayList2.remove(i7);
                i7--;
            }
            i7++;
        }
        boolean z = arrayList2.isEmpty() || (!dlc.h(this.b).p() && arrayList2.size() == 1);
        this.s = z;
        if (!z) {
            int size = arrayList2.size();
            if (!dlc.h(this.b).p() && L0.c > 0) {
                size = Math.min(size - 1, lj7.s1(this.b).n4.Z1.f());
            }
            int min = Math.min(size, 10);
            for (int i8 = 0; i8 < min; i8++) {
                arrayList.add(new xk1(yd2Var, (TLObject) arrayList2.get(i8)));
            }
            if (min < arrayList2.size()) {
                arrayList.add(new xk1(yd2Var, new TLObject[]{(min < 0 || min >= arrayList2.size()) ? null : (TLObject) arrayList2.get(min), (min < 0 || (i2 = min + 1) >= arrayList2.size()) ? null : (TLObject) arrayList2.get(i2), (min < 0 || (i = min + 2) >= arrayList2.size()) ? null : (TLObject) arrayList2.get(i)}, (arrayList2.size() + L0.c) - min));
            }
        }
        if (this.u == null) {
            tub tubVar = new tub(hi6.M0(this.c > 0 ? 2131744953 : 2131744951, null), 14.0f, bm.o());
            tubVar.o = true;
            this.u = tubVar;
        }
        if (d()) {
            yd2Var.v0 = bm.M(144.0f) + yd2Var.v0;
            this.k.setColor(cyb.u0(cyb.la, yd2Var.ic));
        }
        float size2 = ((arrayList.size() - 1) * bm.M(9.0f)) + (arrayList.size() * this.m);
        this.o = size2;
        this.n = Utilities.i(this.n, size2, 0.0f);
    }
}
