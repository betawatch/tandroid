// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class zw3 extends View {
    public final qfe a;
    public final Drawable b;
    public final ImageReceiver c;
    public final Rect d;
    public final RectF e;
    public in0 f;

    public zw3(Context context, String str) {
        super(context);
        this.d = new Rect();
        this.e = new RectF();
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.o0(nm.M(22.66f));
        this.a = new qfe(str, 14.0f, nm.o());
        Drawable e = h50.e(context, R.drawable.arrow_newchat);
        this.b = e;
        e.setColorFilter(new PorterDuffColorFilter(-1711276033, PorterDuff.Mode.SRC_IN));
    }

    public final void a(TLRPC.Photo photo, Object obj) {
        TLRPC.PhotoSize y = og4.y(photo.sizes, nm.M(48.0f), false, null, true);
        TLRPC.PhotoSize y2 = og4.y(photo.sizes, nm.M(24.0f), false, y, false);
        this.c.X(yt5.i(y, photo), "24_24", yt5.i(y2, photo), "24_24", null, 0L, null, obj, 0);
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.d.contains((int) motionEvent.getX(), (int) motionEvent.getY()) || motionEvent.getAction() != 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver = this.c;
        boolean A = imageReceiver.A();
        int M = nm.M(19.0f) + ((int) Math.ceil(this.a.c)) + nm.M(A ? 30.33f : 11.33f);
        int M2 = nm.M(24.0f);
        int width = (getWidth() - M) / 2;
        int height = getHeight() / 2;
        int i = height - (M2 / 2);
        int i2 = M + width;
        Rect rect = this.d;
        rect.set(width, i, i2, M2 + i);
        rect.inset(-nm.M(4.0f), -nm.M(4.0f));
        in0 in0Var = this.f;
        if (in0Var != null) {
            in0Var.setBounds(rect);
            this.f.draw(canvas);
        }
        if (A) {
            float M3 = nm.M(0.66f) + width;
            float f = height;
            float M4 = f - (nm.M(22.66f) / 2.0f);
            float M5 = nm.M(23.32f) + width;
            float M6 = (nm.M(22.66f) / 2.0f) + f;
            RectF rectF = this.e;
            rectF.set(M3, M4, M5, M6);
            imageReceiver.i0(rectF);
            imageReceiver.g(canvas);
        }
        this.a.c(width + r2, height, 1.0f, -1, canvas);
        int M7 = i2 - nm.M(17.0f);
        int M8 = height - nm.M(6.0f);
        int M9 = i2 - nm.M(5.0f);
        int M10 = nm.M(6.0f) + height;
        Drawable drawable = this.b;
        drawable.setBounds(M7, M8, M9, M10);
        drawable.draw(canvas);
    }

    public void setBlurredBackgroundDrawable(in0 in0Var) {
        in0Var.r(nm.M(4.0f));
        in0Var.s(nm.M(11.0f));
        this.f = in0Var;
    }

    public void setImage(String str) {
        if (str == null) {
            setImage((Bitmap) null);
        } else {
            Utilities.e.b(new zg3(this, str, (byte) 24));
        }
    }

    public void setImage(Bitmap bitmap) {
        this.c.d0(bitmap);
        invalidate();
    }
}
