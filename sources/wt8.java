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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wt8 {
    public static wt8 j;
    public final vt8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public ut8 f;
    public ut8 g;
    public final ut8 h;
    public int i;

    public wt8() {
        vt8 vt8Var = new vt8(eyb.uk, eyb.vk, eyb.wk, eyb.xk, null);
        this.a = vt8Var;
        vt8 vt8Var2 = new vt8(eyb.Ok, eyb.Pk, -1, -1, null);
        this.b = vt8Var.f;
        this.e = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.f = c(a.b.getDrawable(R.drawable.msg_settings_premium), vt8Var);
        this.h = c(a.b.getDrawable(R.drawable.msg_settings_premium), vt8Var2);
        this.g = c(a.b.getDrawable(R.drawable.msg_premium_normal), vt8Var);
        this.d = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        vt8Var.a();
        b();
    }

    public static ut8 c(Drawable drawable, vt8 vt8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        vt8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        vt8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, vt8Var.f);
        vt8Var.f.setXfermode(null);
        int[] iArr = vt8Var.l;
        ut8 ut8Var = new ut8(a.b.getResources(), createBitmap);
        ut8Var.b = drawable;
        int[] iArr2 = new int[iArr.length];
        ut8Var.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return ut8Var;
    }

    public static wt8 d() {
        wt8 wt8Var = j;
        if (wt8Var != null) {
            return wt8Var;
        }
        wt8 wt8Var2 = new wt8();
        j = wt8Var2;
        return wt8Var2;
    }

    public final ut8 a(ut8 ut8Var) {
        vt8 vt8Var = this.a;
        int[] iArr = vt8Var.l;
        int i = iArr[0];
        int[] iArr2 = ut8Var.a;
        return (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) ? ut8Var : c(ut8Var.b, vt8Var);
    }

    public final void b() {
        int i = eyb.t9;
        if (eyb.v0(null, i, false) != this.i) {
            this.i = eyb.v0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (!mj7.s1(glc.t0).N3()) {
            return this.b;
        }
        Paint paint = this.c;
        if (paint == null) {
            paint = new Paint(1);
            this.c = paint;
        }
        paint.setColor(eyb.v0(null, eyb.xi, false));
        return this.c;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}
