// default package

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class x0f {
    public float f;
    public float g;
    public Bitmap h;
    public boolean i;
    public int j;
    public Bitmap k;
    public int l;
    public float m;
    public int a = q28.d4;
    public final RectF b = new RectF();
    public final Matrix c = new Matrix();
    public final Matrix d = new Matrix();
    public float e = 1.0f;
    public final f1f n = new f1f((byte) 1);
    public final g1f o = new g1f();
    public final f1f p = new f1f((byte) 0);
    public final y4b q = new y4b((byte) 8);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        f1f f1fVar = this.p;
        rge rgeVar = f1fVar.a;
        int round = Math.round(65535.0f * f);
        if (f1fVar.c == null || rgeVar.c(bitmap) || round != f1fVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = f1fVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || f1fVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                f1fVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, f1fVar.c, f);
            rgeVar.f(bitmap);
            f1fVar.b = round;
        }
        return f1fVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        y4b y4bVar = this.q;
        rge rgeVar = (rge) y4bVar.b;
        if (((Bitmap) y4bVar.c) == null || rgeVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) y4bVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) y4bVar.c).getHeight() != height) {
                y4bVar.c = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) y4bVar.c, q28.d4);
            rgeVar.f(bitmap);
        }
        return (Bitmap) y4bVar.c;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        f1f f1fVar = this.n;
        rge rgeVar = f1fVar.a;
        if (f1fVar.c == null || rgeVar.c(bitmap) || i != f1fVar.b) {
            Bitmap bitmap2 = f1fVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || f1fVar.c.getHeight() != bitmap.getHeight()) {
                f1fVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, f1fVar.c, i);
            rgeVar.f(bitmap);
            f1fVar.b = i;
        }
        return f1fVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        g1f g1fVar = this.o;
        if (!g1fVar.f || i != g1fVar.c || i2 != g1fVar.d) {
            if (g1fVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                g1fVar.a = Bitmap.createBitmap(1, 1, config);
                g1fVar.b = Bitmap.createBitmap(1, 1, config);
            }
            g1fVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(g1fVar.a, g1fVar.b, i2);
            g1fVar.e = g1fVar.b.getPixel(0, 0) | (-16777216);
            g1fVar.c = i;
            g1fVar.d = i2;
            g1fVar.f = true;
        }
        return g1fVar.e;
    }
}
