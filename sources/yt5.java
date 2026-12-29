// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yt5 implements Runnable {
    public final File a;
    public final byte b;
    public final xt5 c;
    public final /* synthetic */ zt5 d;

    /* JADX WARN: Multi-variable type inference failed */
    public yt5(zt5 zt5Var, int i, File file, xt5 xt5Var) {
        this.d = zt5Var;
        this.b = i;
        this.a = file;
        this.c = xt5Var;
    }

    public final void a() {
        this.d.s.b(new va5(this, pg4.t(null, this.c.a), (byte) 21));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int min;
        Bitmap createScaledBitmap;
        File file = this.a;
        xt5 xt5Var = this.c;
        try {
            String str = "q_" + xt5Var.a.dc_id + "_" + xt5Var.a.id;
            File file2 = new File(pg4.B(4), str.concat(".jpg"));
            try {
                if (file2.exists() || !file.exists()) {
                    a();
                    return;
                }
                if (xt5Var.e) {
                    Point point = nm.q;
                    min = Math.max(point.x, point.y);
                } else {
                    Point point2 = nm.q;
                    min = Math.min(ex7.J2, Math.min(point2.x, point2.y) / 4);
                }
                byte b = this.b;
                Bitmap bitmap = null;
                if (b == 0) {
                    float f = min;
                    bitmap = zt5.H(file.toString(), null, f, f, false);
                } else {
                    if (b == 2) {
                        bitmap = oha.q(xt5Var.e ? 2 : 1, file.toString());
                    } else if (b == 3) {
                        String lowerCase = file.toString().toLowerCase();
                        if (lowerCase.endsWith("mp4")) {
                            bitmap = oha.q(xt5Var.e ? 2 : 1, file.toString());
                        } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                            float f2 = min;
                            bitmap = zt5.H(lowerCase, null, f2, f2, false);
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
                bitmap.compress(Bitmap.CompressFormat.JPEG, xt5Var.e ? 83 : 60, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                nm.h3(new j35((Object) this, (Object) str, (Object) new ArrayList(xt5Var.c), (Object) new BitmapDrawable(bitmap), (Object) new ArrayList(xt5Var.d), (byte) 10));
            } catch (Throwable th) {
                th = th;
                ug4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            ug4.g(th, true);
            a();
        }
    }
}
