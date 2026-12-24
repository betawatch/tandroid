// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vz5 implements Runnable {
    public final File a;
    public final byte b;
    public final uz5 c;
    public final /* synthetic */ wz5 d;

    /* JADX WARN: Multi-variable type inference failed */
    public vz5(wz5 wz5Var, int i, File file, uz5 uz5Var) {
        this.d = wz5Var;
        this.b = i;
        this.a = file;
        this.c = uz5Var;
    }

    public final void a() {
        this.d.s.b(new ef5(this, ok4.t(null, this.c.a), (byte) 21));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int min;
        Bitmap createScaledBitmap;
        File file = this.a;
        uz5 uz5Var = this.c;
        try {
            String str = "q_" + uz5Var.a.dc_id + "_" + uz5Var.a.id;
            File file2 = new File(ok4.B(4), str.concat(".jpg"));
            try {
                if (file2.exists() || !file.exists()) {
                    a();
                    return;
                }
                if (uz5Var.e) {
                    Point point = cn.q;
                    min = Math.max(point.x, point.y);
                } else {
                    Point point2 = cn.q;
                    min = Math.min(j38.J2, Math.min(point2.x, point2.y) / 4);
                }
                byte b = this.b;
                Bitmap bitmap = null;
                if (b == 0) {
                    float f = min;
                    bitmap = wz5.H(file.toString(), null, f, f, false);
                } else {
                    if (b == 2) {
                        bitmap = eqa.q(uz5Var.e ? 2 : 1, file.toString());
                    } else if (b == 3) {
                        String lowerCase = file.toString().toLowerCase();
                        if (lowerCase.endsWith("mp4")) {
                            bitmap = eqa.q(uz5Var.e ? 2 : 1, file.toString());
                        } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                            float f2 = min;
                            bitmap = wz5.H(lowerCase, null, f2, f2, false);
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
                bitmap.compress(Bitmap.CompressFormat.JPEG, uz5Var.e ? 83 : 60, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                cn.g3(new p75((Object) this, (Object) str, (Object) new ArrayList(uz5Var.c), (Object) new BitmapDrawable(bitmap), (Object) new ArrayList(uz5Var.d), (byte) 10));
            } catch (Throwable th) {
                th = th;
                tk4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            tk4.g(th, true);
            a();
        }
    }
}
