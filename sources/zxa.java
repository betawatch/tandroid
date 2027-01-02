// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zxa {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public hm6 l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    /* JADX WARN: Multi-variable type inference failed */
    public zxa(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new yxa(this));
        }
        int M = pm.M(10.0f);
        Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
        this.d = createBitmap;
        Path path = new Path();
        float f = M >> 1;
        int i4 = (int) (0.85f * f);
        path.moveTo(0.0f, f);
        float f2 = i4;
        path.lineTo(f2, f2);
        path.lineTo(f, 0.0f);
        float f3 = M - i4;
        path.lineTo(f3, f2);
        float f4 = M;
        path.lineTo(f4, f);
        path.lineTo(f3, f3);
        path.lineTo(f, f4);
        path.lineTo(f2, f3);
        path.lineTo(0.0f, f);
        path.close();
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColor(eve.q1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT < 29) {
            this.l = null;
            this.m = null;
            return;
        }
        hm6 hm6Var = new hm6(i2, (byte) 3);
        this.l = hm6Var;
        float width = createBitmap.getWidth();
        float height = createBitmap.getHeight();
        for (int i5 = 0; i5 < hm6Var.b; i5++) {
            hm6.c(0.0f, 0.0f, width, height, i5, (float[]) hm6Var.d);
        }
        this.m = v4.b(createBitmap);
    }

    public final void a(Canvas canvas, int i) {
        b(canvas, i, 1.0f);
    }

    public final void b(Canvas canvas, int i, float f) {
        if (a3i.e(131072)) {
            int i2 = this.j;
            ArrayList arrayList = this.b;
            int min = Math.min(i2, arrayList.size());
            float f2 = 2.0f;
            if (this.l != null) {
                Bitmap bitmap = this.d;
                float width = bitmap.getWidth();
                float height = bitmap.getHeight();
                for (int i3 = 0; i3 < min; i3++) {
                    yxa yxaVar = (yxa) arrayList.get(i3);
                    float f3 = yxaVar.i * yxaVar.e * f;
                    float f4 = (width / 2.0f) * f3;
                    float f5 = (height / 2.0f) * f3;
                    hm6 hm6Var = this.l;
                    float f6 = yxaVar.a;
                    float f7 = yxaVar.b;
                    hm6.c(f6 - f4, f7 - f5, f4 + f6, f5 + f7, i3, (float[]) hm6Var.c);
                    this.l.F(i3, im2.p(i, (int) (Utilities.l(yxaVar.h * f) * 255.0f)));
                }
                v4.c(canvas, this.l, min, this.m);
            } else {
                if (this.e != i) {
                    this.e = i;
                    this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
                int i4 = 0;
                while (i4 < min) {
                    yxa yxaVar2 = (yxa) arrayList.get(i4);
                    float f8 = yxaVar2.h * f;
                    zxa zxaVar = yxaVar2.j;
                    Paint paint = zxaVar.f;
                    Rect rect = zxaVar.g;
                    Bitmap bitmap2 = zxaVar.d;
                    paint.setAlpha((int) (f8 * 255.0f));
                    float f9 = f2;
                    rect.set((int) op1.f((bitmap2.getWidth() / f2) * yxaVar2.i, yxaVar2.e, f8, yxaVar2.a), (int) op1.f((bitmap2.getHeight() / f2) * yxaVar2.i, yxaVar2.e, f8, yxaVar2.b), (int) b50.y((bitmap2.getWidth() / f2) * yxaVar2.i, yxaVar2.e, f8, yxaVar2.a), (int) b50.y((bitmap2.getHeight() / f9) * yxaVar2.i, yxaVar2.e, f8, yxaVar2.b));
                    canvas.drawBitmap(bitmap2, (Rect) null, rect, zxaVar.f);
                    i4++;
                    f2 = f9;
                }
            }
            this.k = false;
        }
    }

    public final void c(yxa yxaVar, long j, boolean z) {
        yxaVar.f = j;
        ocg ocgVar = Utilities.c;
        long Y1 = (long) (pm.Y1(ocgVar.nextFloat(), 500, 2500) * this.i);
        yxaVar.g = Y1;
        if (z) {
            yxaVar.f -= (long) (Utilities.l(ocgVar.nextFloat()) * Y1);
        }
        RectF rectF = this.c;
        yxaVar.a = pm.V1(rectF.left, rectF.right, ocgVar.nextFloat());
        yxaVar.b = pm.V1(rectF.top, rectF.bottom, ocgVar.nextFloat());
        if (this.a == 0) {
            yxaVar.c = pm.M(pm.V1(-7.0f, -18.0f, ocgVar.nextFloat()));
            yxaVar.d = pm.M(pm.V1(-2.0f, 2.0f, ocgVar.nextFloat()));
        } else {
            yxaVar.c = rectF.centerX() - yxaVar.a;
            yxaVar.d = rectF.centerY() - yxaVar.b;
            float M = pm.M(pm.V1(1.0f, 4.0f, ocgVar.nextFloat()));
            float f = yxaVar.c;
            float f2 = yxaVar.d;
            float sqrt = M / ((float) Math.sqrt((f2 * f2) + (f * f)));
            yxaVar.c *= sqrt;
            yxaVar.d *= sqrt;
        }
        yxaVar.i = pm.V1(0.4f, 1.0f, ocgVar.nextFloat());
        yxaVar.e = pm.V1(0.8f, 1.2f, ocgVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        if (a3i.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (Math.min(this.o - currentTimeMillis, 16L) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                yxa yxaVar = (yxa) arrayList.get(i);
                long j = yxaVar.g;
                float f = j <= 0 ? 2.0f : (currentTimeMillis - yxaVar.f) / j;
                if (f > 1.0f) {
                    c(yxaVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                yxaVar.a = (yxaVar.c * min) + yxaVar.a;
                yxaVar.b = (yxaVar.d * min) + yxaVar.b;
                float f2 = 4.0f * f;
                yxaVar.h = f2 - (f * f2);
                i++;
            }
            this.o = currentTimeMillis;
            long j2 = this.n;
            if (j2 == 0 || j2 - currentTimeMillis >= 66) {
                this.n = currentTimeMillis;
                return true;
            }
        }
        return false;
    }

    public final void e() {
        if (this.a != 2) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            yxa yxaVar = (yxa) arrayList.get(i);
            if (!this.c.contains((int) yxaVar.a, (int) yxaVar.b)) {
                c(yxaVar, currentTimeMillis, this.k);
            }
            i++;
        }
    }

    public final void f(int i, int i2, int i3, int i4) {
        this.c.set(i, i2, i3, i4);
        e();
    }

    public final void g(RectF rectF) {
        this.c.set(rectF);
        e();
    }
}
