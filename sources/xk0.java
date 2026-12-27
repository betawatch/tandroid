// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xk0 {
    public Object a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public xk0(Context context, vk0 vk0Var, m7b m7bVar) {
        this.a = context;
        this.c = vk0Var;
        this.d = m7bVar;
        this.e = new klh(this, true);
        this.f = new klh(this, false);
    }

    public final void a() {
        this.a = null;
        if (((tma) this.f) != null) {
            Utilities.e.a((tma) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(oz5 oz5Var) {
        if (oz5Var == null) {
            return null;
        }
        return c(oz5Var.c, oz5Var.a, oz5Var.e, 0, false);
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
            if (((tma) this.f) != null) {
                return null;
            }
        }
        if (((tma) this.f) != null) {
            Utilities.e.a((tma) this.f);
        }
        this.a = str;
        iv3 iv3Var = Utilities.e;
        tma tmaVar = new tma(this, bitmap, i, i2, str, z);
        this.f = tmaVar;
        iv3Var.b(tmaVar);
        return (Bitmap) this.c;
    }

    public final Bitmap d(ImageReceiver imageReceiver) {
        if (imageReceiver == null) {
            return null;
        }
        return c(imageReceiver.m(), imageReceiver.U, imageReceiver.Y, imageReceiver.Z, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xk0(int i, Runnable runnable) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.b = i;
        this.e = runnable;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
