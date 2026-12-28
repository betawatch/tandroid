// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import java.security.SecureRandom;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yva {
    public final gxe a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public int g;
    public final boolean h;
    public final short i;
    public Bitmap j;
    public long k;
    public int n;
    public final Paint e = new Paint();
    public final int f = aje.u8;
    public final ArrayList l = new ArrayList();
    public final ArrayList m = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public yva(int i) {
        this.h = i;
        short s = i == 0 ? (short) 100 : (short) 300;
        this.i = s;
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStrokeWidth(nm.M(1.5f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setStrokeWidth(nm.M(0.5f));
        paint2.setStrokeCap(cap);
        paint2.setStyle(style);
        if (Build.VERSION.SDK_INT >= 29) {
            this.a = new gxe(s, (byte) 2);
            this.b = t4.b(a(true));
        } else {
            this.a = null;
            this.b = null;
        }
        c();
        for (int i2 = 0; i2 < 20; i2++) {
            this.m.add(new xva(this));
        }
    }

    public static Bitmap a(boolean z) {
        Paint paint = new Paint(1);
        paint.setStrokeWidth(nm.M(0.5f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        Bitmap createBitmap = Bitmap.createBitmap(z ? nm.M(20.0f) : nm.M(10.0f), nm.M(10.0f), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float O = nm.O(2.0f) * 2.0f;
        float f = (-nm.O(0.57f)) * 2.0f;
        float O2 = nm.O(1.55f) * 2.0f;
        float f2 = 5.0f;
        float M = nm.M(5.0f);
        float M2 = nm.M(5.0f);
        float f3 = -1.5707964f;
        int i = 0;
        while (i < 6) {
            double d = f3;
            float f4 = f2;
            float f5 = f3;
            float cos = ((float) Math.cos(d)) * O;
            Bitmap bitmap = createBitmap;
            float sin = ((float) Math.sin(d)) * O;
            float f6 = cos * 0.66f;
            float f7 = 0.66f * sin;
            canvas.drawLine(M, M2, cos + M, sin + M2, paint);
            float f8 = M;
            float f9 = M2;
            double d2 = (float) (d - 1.5707963267948966d);
            double d3 = f;
            double d4 = O2;
            float f10 = f8 + f6;
            float f11 = f9 + f7;
            canvas.drawLine(f10, f11, f8 + ((float) ((Math.cos(d2) * d3) - (Math.sin(d2) * d4))), ((float) vs8.d(d2, d4, Math.sin(d2) * d3)) + f9, paint);
            canvas.drawLine(f10, f11, f8 + ((float) (((-Math.cos(d2)) * d3) - (Math.sin(d2) * d4))), ((float) vs8.d(d2, d4, (-Math.sin(d2)) * d3)) + f9, paint);
            f3 = f5 + 1.0471976f;
            i++;
            M2 = f9;
            f2 = f4;
            createBitmap = bitmap;
            M = f8;
        }
        Bitmap bitmap2 = createBitmap;
        float f12 = f2;
        if (z) {
            Paint paint2 = new Paint(1);
            paint2.setStrokeWidth(nm.M(1.5f));
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setColor(-1);
            canvas.drawPoint(nm.M(15.0f), nm.M(f12), paint2);
        }
        return bitmap2;
    }

    public final void b(Canvas canvas, View view) {
        short s;
        xva xvaVar;
        float f;
        float f2;
        if (view == null || canvas == null || !crh.e(32)) {
            return;
        }
        c();
        short s2 = this.i;
        gxe gxeVar = this.a;
        int i = 0;
        ArrayList arrayList = this.l;
        if (gxeVar != null) {
            int min = Math.min((int) s2, arrayList.size());
            int M = nm.M(10.0f);
            for (int i2 = 0; i2 < min; i2++) {
                xva xvaVar2 = (xva) arrayList.get(i2);
                float f3 = xvaVar2.a;
                float f4 = xvaVar2.b;
                if (xvaVar2.j == 0) {
                    f = M / 2.0f;
                    f2 = M;
                } else {
                    f = (M / 2.0f) * xvaVar2.i;
                    f2 = 0.0f;
                }
                gxeVar.u(i2, ro2.p(this.n, (int) (xvaVar2.f * 255.0f)));
                gxe.b(f3 - f, f4 - f, f3 + f, f + f4, i2, (float[]) gxeVar.c);
                float f5 = M;
                gxe.b(f2, 0.0f, f2 + f5, f5, i2, (float[]) gxeVar.d);
            }
            t4.c(canvas, gxeVar, min, this.b);
        } else {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                xva xvaVar3 = (xva) arrayList.get(i3);
                int i4 = xvaVar3.j;
                yva yvaVar = xvaVar3.k;
                if (i4 != 0) {
                    Bitmap bitmap = yvaVar.j;
                    Paint paint = yvaVar.e;
                    if (bitmap == null) {
                        yvaVar.j = a(false);
                    }
                    paint.setAlpha((int) (xvaVar3.f * 255.0f));
                    canvas.save();
                    float f6 = xvaVar3.i;
                    canvas.scale(f6, f6, xvaVar3.a, xvaVar3.b);
                    canvas.drawBitmap(yvaVar.j, xvaVar3.a, xvaVar3.b, paint);
                    canvas.restore();
                } else {
                    yvaVar.c.setAlpha((int) (xvaVar3.f * 255.0f));
                    canvas.drawPoint(xvaVar3.a, xvaVar3.b, yvaVar.c);
                }
            }
        }
        boolean z = this.h;
        int i5 = !z ? 1 : 10;
        int size2 = arrayList.size();
        int i6 = 40;
        ArrayList arrayList2 = this.m;
        if (size2 < s2) {
            int i7 = 0;
            while (i7 < i5) {
                if (arrayList.size() < s2) {
                    SecureRandom secureRandom = Utilities.b;
                    if (secureRandom.nextFloat() > 0.7f) {
                        int i8 = nm.m;
                        float nextFloat = secureRandom.nextFloat() * view.getMeasuredWidth();
                        float nextFloat2 = !z ? (secureRandom.nextFloat() * ss6.A(20.0f, view.getMeasuredHeight(), i8)) + i8 : secureRandom.nextFloat() * view.getMeasuredHeight();
                        double nextInt = (secureRandom.nextInt(40) + 70) * 0.017453292519943295d;
                        s = s2;
                        float cos = (float) Math.cos(nextInt);
                        float sin = (float) Math.sin(nextInt);
                        if (arrayList2.isEmpty()) {
                            xvaVar = new xva(this);
                        } else {
                            xvaVar = (xva) arrayList2.get(0);
                            arrayList2.remove(0);
                        }
                        xvaVar.a = nextFloat;
                        xvaVar.b = nextFloat2;
                        xvaVar.c = cos;
                        xvaVar.d = sin;
                        xvaVar.f = 0.0f;
                        xvaVar.h = 0.0f;
                        xvaVar.i = secureRandom.nextFloat() * 1.2f;
                        xvaVar.j = secureRandom.nextInt(2);
                        if (z) {
                            xvaVar.g = secureRandom.nextInt(2000) + 3000;
                        } else {
                            xvaVar.g = secureRandom.nextInt(100) + 2000;
                        }
                        xvaVar.e = (secureRandom.nextFloat() * 4.0f) + 20.0f;
                        arrayList.add(xvaVar);
                        i7++;
                        s2 = s;
                    }
                }
                s = s2;
                i7++;
                s2 = s;
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        long min2 = Math.min(17L, currentTimeMillis - this.k);
        int size3 = arrayList.size();
        while (i < size3) {
            xva xvaVar4 = (xva) arrayList.get(i);
            float f7 = xvaVar4.h;
            float f8 = xvaVar4.g;
            if (f7 >= f8) {
                if (arrayList2.size() < i6) {
                    arrayList2.add(xvaVar4);
                }
                arrayList.remove(i);
                i--;
                size3--;
            } else {
                if (z) {
                    if (f7 < 200.0f) {
                        xvaVar4.f = nm.G.getInterpolation(f7 / 200.0f);
                    } else {
                        float f9 = f8 - f7;
                        if (f9 < 2000.0f) {
                            xvaVar4.f = nm.F.getInterpolation(f9 / 2000.0f);
                        }
                    }
                } else if (f7 < 200.0f) {
                    xvaVar4.f = nm.G.getInterpolation(f7 / 200.0f);
                } else {
                    xvaVar4.f = 1.0f - nm.F.getInterpolation((f7 - 200.0f) / (f8 - 200.0f));
                }
                float f10 = xvaVar4.a;
                float f11 = xvaVar4.c;
                float f12 = xvaVar4.e;
                float f13 = min2;
                xvaVar4.a = ss6.d(f11 * f12, f13, 500.0f, f10);
                xvaVar4.b = (((xvaVar4.d * f12) * f13) / 500.0f) + xvaVar4.b;
                xvaVar4.h += f13;
            }
            i++;
            i6 = 40;
        }
        this.k = currentTimeMillis;
        view.invalidate();
    }

    public final void c() {
        int i = this.g;
        if (i == 0) {
            i = aje.v0(null, this.f, false) & (-1644826);
        }
        if (this.n != i) {
            this.n = i;
            this.c.setColor(i);
            this.d.setColor(i);
        }
    }
}
