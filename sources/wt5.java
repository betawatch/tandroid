// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wt5 implements Runnable {
    public final File a;
    public final byte b;
    public final vt5 c;
    public final /* synthetic */ xt5 d;

    /* JADX WARN: Multi-variable type inference failed */
    public wt5(xt5 xt5Var, int i, File file, vt5 vt5Var) {
        this.d = xt5Var;
        this.b = i;
        this.a = file;
        this.c = vt5Var;
    }

    public final void a() {
        this.d.s.b(new va5(this, og4.t(null, this.c.a), (byte) 21));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int min;
        Bitmap createScaledBitmap;
        File file = this.a;
        vt5 vt5Var = this.c;
        try {
            String str = "q_" + vt5Var.a.dc_id + "_" + vt5Var.a.id;
            File file2 = new File(og4.B(4), str.concat(".jpg"));
            try {
                if (file2.exists() || !file.exists()) {
                    a();
                    return;
                }
                if (vt5Var.e) {
                    Point point = nm.q;
                    min = Math.max(point.x, point.y);
                } else {
                    Point point2 = nm.q;
                    min = Math.min(yv7.J2, Math.min(point2.x, point2.y) / 4);
                }
                byte b = this.b;
                Bitmap bitmap = null;
                if (b == 0) {
                    float f = min;
                    bitmap = xt5.H(file.toString(), null, f, f, false);
                } else {
                    if (b == 2) {
                        bitmap = vfa.q(vt5Var.e ? 2 : 1, file.toString());
                    } else if (b == 3) {
                        String lowerCase = file.toString().toLowerCase();
                        if (lowerCase.endsWith("mp4")) {
                            bitmap = vfa.q(vt5Var.e ? 2 : 1, file.toString());
                        } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                            float f2 = min;
                            bitmap = xt5.H(lowerCase, null, f2, f2, false);
                        }
                    }
                }
                if (bitmap == null) {
                    a();
                    return;
                }
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (width == 0 || height == 0) {
                    a();
                    return;
                }
                float f3 = width;
                float f4 = min;
                float f5 = height;
                float min2 = Math.min(f3 / f4, f5 / f4);
                if (min2 > 1.0f && (createScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (f3 / min2), (int) (f5 / min2), true)) != bitmap) {
                    bitmap.recycle();
                    bitmap = createScaledBitmap;
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                bitmap.compress(Bitmap.CompressFormat.JPEG, vt5Var.e ? 83 : 60, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                nm.h3(new i35((Object) this, (Object) str, (Object) new ArrayList(vt5Var.c), (Object) new BitmapDrawable(bitmap), (Object) new ArrayList(vt5Var.d), (byte) 10));
            } catch (Throwable th) {
                th = th;
                tg4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            tg4.g(th, true);
            a();
        }
    }
}
