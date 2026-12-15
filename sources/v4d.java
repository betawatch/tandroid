// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Random;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class v4d {
    public static final int[] f = {-16106272, -16754689, -14779393, -13326081, -10235137, -6559233};
    public final ArrayList a = new ArrayList();
    public final Random b = new Random();
    public final Paint c = new Paint(1);
    private final Path d;
    public long e;

    public v4d() {
        Path path = new Path();
        this.d = path;
        path.moveTo(0.0f, -1.0f);
        path.quadTo(0.12f, -0.12f, 1.0f, 0.0f);
        path.quadTo(0.12f, 0.12f, 0.0f, 1.0f);
        path.quadTo(-0.12f, 0.12f, -1.0f, 0.0f);
        path.quadTo(-0.12f, -0.12f, 0.0f, -1.0f);
        path.close();
    }

    public final u4d a(float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            this.e = SystemClock.uptimeMillis();
        }
        u4d u4dVar = new u4d();
        u4dVar.l = 1.0f;
        u4dVar.a = f2;
        u4dVar.b = f3;
        double d = f4;
        u4dVar.c = ((float) Math.cos(d)) * f5;
        u4dVar.d = ((float) Math.sin(d)) * f5;
        u4dVar.e = f6;
        u4dVar.f = f7;
        u4dVar.g = f8;
        u4dVar.k = f[this.b.nextInt(6)];
        u4dVar.h = e(0.0f, 90.0f);
        u4dVar.i = e(-180.0f, 180.0f);
        arrayList.add(u4dVar);
        return u4dVar;
    }

    public final void b(float f2, float f3) {
        float f4 = bm.p;
        for (int i = 0; i < 28; i++) {
            a(f2, f3, e(0.0f, 6.2831855f), e(60.0f, 300.0f) * f4, e(2.5f, 6.0f) * f4, e(0.5f, 0.9f), 3.0f);
        }
    }

    public final void c(Canvas canvas) {
        long uptimeMillis = SystemClock.uptimeMillis();
        float min = Math.min(0.033f, (uptimeMillis - this.e) / 1000.0f);
        this.e = uptimeMillis;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            u4d u4dVar = (u4d) arrayList.get(size);
            float f2 = u4dVar.j + min;
            u4dVar.j = f2;
            if (f2 >= 0.0f) {
                if (f2 >= u4dVar.f) {
                    arrayList.remove(size);
                } else {
                    float exp = (float) Math.exp((-u4dVar.g) * min);
                    float f3 = u4dVar.c * exp;
                    u4dVar.c = f3;
                    float f4 = u4dVar.d * exp;
                    u4dVar.d = f4;
                    u4dVar.a = (f3 * min) + u4dVar.a;
                    u4dVar.b = (f4 * min) + u4dVar.b;
                    u4dVar.h = (u4dVar.i * min) + u4dVar.h;
                    float f5 = u4dVar.j / u4dVar.f;
                    float g = zu2.g(f5, 0.35f, 0.65f, 1.0f, 0.0f);
                    float min2 = (1.0f - ((3.0f - (g * 2.0f)) * (g * g))) * Math.min(1.0f, 8.0f * f5) * u4dVar.l;
                    float z = j4c.z(f5, 0.5f, 1.0f, u4dVar.e);
                    int save = canvas.save();
                    canvas.translate(u4dVar.a, u4dVar.b);
                    canvas.rotate(u4dVar.h);
                    canvas.scale(z, z);
                    int i = u4dVar.k;
                    Paint paint = this.c;
                    paint.setColor(i);
                    paint.setAlpha(Math.round(20.4f * min2));
                    canvas.drawCircle(0.0f, 0.0f, 1.4f, paint);
                    paint.setAlpha(Math.round(min2 * 255.0f));
                    canvas.drawPath(this.d, paint);
                    canvas.restoreToCount(save);
                }
            }
        }
    }

    public final boolean d() {
        return !this.a.isEmpty();
    }

    public final float e(float f2, float f3) {
        return io4.z(f3, f2, this.b.nextFloat(), f2);
    }

    public final void f() {
        this.a.clear();
        float f2 = bm.p;
        for (int i = 0; i < 48; i++) {
            int i2 = -1;
            while (i2 <= 1) {
                v4d v4dVar = this;
                u4d a = v4dVar.a(0.0f, (this.e(-3.0f, 3.0f) * f2) + 0.0f, this.e(-0.6f, 0.6f) + (i2 < 0 ? 3.1415927f : 0.0f), this.e(150.0f, 310.0f) * f2, this.e(1.3f, 3.2f) * f2, this.e(0.65f, 1.05f), 1.8f);
                a.k = -6562049;
                a.l = v4dVar.e(0.3f, 1.0f);
                a.j = (-i) * 0.006f;
                i2 += 2;
                this = v4dVar;
            }
        }
    }

    public final void g(float f2, float f3) {
        float f4 = bm.p;
        a(f2, f3, e(0.0f, 6.2831855f), e(0.0f, 28.0f) * f4, e(1.5f, 3.5f) * f4, e(0.35f, 0.6f), 2.0f);
    }
}
