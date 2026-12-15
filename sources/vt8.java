// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vt8 {
    public static vt8 j;
    public final ut8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public tt8 f;
    public tt8 g;
    public final tt8 h;
    public int i;

    public vt8() {
        ut8 ut8Var = new ut8(cyb.uk, cyb.vk, cyb.wk, cyb.xk, null);
        this.a = ut8Var;
        ut8 ut8Var2 = new ut8(cyb.Ok, cyb.Pk, -1, -1, null);
        this.b = ut8Var.f;
        this.e = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.f = c(a.b.getDrawable(R.drawable.msg_settings_premium), ut8Var);
        this.h = c(a.b.getDrawable(R.drawable.msg_settings_premium), ut8Var2);
        this.g = c(a.b.getDrawable(R.drawable.msg_premium_normal), ut8Var);
        this.d = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        ut8Var.a();
        b();
    }

    public static tt8 c(Drawable drawable, ut8 ut8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        ut8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        ut8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, ut8Var.f);
        ut8Var.f.setXfermode(null);
        int[] iArr = ut8Var.l;
        tt8 tt8Var = new tt8(a.b.getResources(), createBitmap);
        tt8Var.b = drawable;
        int[] iArr2 = new int[iArr.length];
        tt8Var.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return tt8Var;
    }

    public static vt8 d() {
        vt8 vt8Var = j;
        if (vt8Var != null) {
            return vt8Var;
        }
        vt8 vt8Var2 = new vt8();
        j = vt8Var2;
        return vt8Var2;
    }

    public final tt8 a(tt8 tt8Var) {
        ut8 ut8Var = this.a;
        int[] iArr = ut8Var.l;
        int i = iArr[0];
        int[] iArr2 = tt8Var.a;
        return (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) ? tt8Var : c(tt8Var.b, ut8Var);
    }

    public final void b() {
        int i = cyb.t9;
        if (cyb.v0(null, i, false) != this.i) {
            this.i = cyb.v0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (!lj7.s1(dlc.t0).N3()) {
            return this.b;
        }
        Paint paint = this.c;
        if (paint == null) {
            paint = new Paint(1);
            this.c = paint;
        }
        paint.setColor(cyb.v0(null, cyb.xi, false));
        return this.c;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}
