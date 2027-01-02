// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xj0 {
    public Object a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public xj0(Context context, vj0 vj0Var, ubg ubgVar) {
        this.a = context;
        this.c = vj0Var;
        this.d = ubgVar;
        this.e = new foi(this, true);
        this.f = new foi(this, false);
    }

    public final void a() {
        this.a = null;
        if (((t4a) this.f) != null) {
            Utilities.e.a((t4a) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(xo5 xo5Var) {
        if (xo5Var == null) {
            return null;
        }
        return c(xo5Var.c, xo5Var.a, xo5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        if (TextUtils.equals((String) this.a, str)) {
            Bitmap bitmap2 = (Bitmap) this.c;
            if (bitmap2 != null) {
                return bitmap2;
            }
            if (((t4a) this.f) != null) {
                return null;
            }
        }
        if (((t4a) this.f) != null) {
            Utilities.e.a((t4a) this.f);
        }
        this.a = str;
        kp3 kp3Var = Utilities.e;
        t4a t4aVar = new t4a(this, bitmap, i, i2, str, z);
        this.f = t4aVar;
        kp3Var.b(t4aVar);
        return (Bitmap) this.c;
    }

    public final Bitmap d(ImageReceiver imageReceiver) {
        if (imageReceiver == null) {
            return null;
        }
        return c(imageReceiver.m(), imageReceiver.U, imageReceiver.Y, imageReceiver.Z, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xj0(int i, Runnable runnable) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.b = i;
        this.e = runnable;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
