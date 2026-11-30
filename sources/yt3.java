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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class yt3 extends View {
    public final mob a;
    public final Drawable b;
    public final ImageReceiver c;
    public final Rect d;
    public final RectF e;
    public jl0 f;

    public yt3(Context context, String str) {
        super(context);
        this.d = new Rect();
        this.e = new RectF();
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.q0(hl.M(22.66f));
        this.a = new mob(str, 14.0f, hl.o());
        Drawable e = b00.e(context, R.drawable.arrow_newchat);
        this.b = e;
        e.setColorFilter(new PorterDuffColorFilter(-1711276033, PorterDuff.Mode.SRC_IN));
    }

    public final void a(TLRPC.Photo photo, Object obj) {
        TLRPC.PhotoSize x = zc4.x(photo.sizes, hl.M(48.0f), false, null, true);
        TLRPC.PhotoSize x2 = zc4.x(photo.sizes, hl.M(24.0f), false, x, false);
        this.c.Z(mp5.i(x, photo), "24_24", mp5.i(x2, photo), "24_24", null, 0L, null, obj, 0);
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
        this.c.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver = this.c;
        boolean B = imageReceiver.B();
        int M = hl.M(19.0f) + ((int) Math.ceil(this.a.c)) + hl.M(B ? 30.33f : 11.33f);
        int M2 = hl.M(24.0f);
        int width = (getWidth() - M) / 2;
        int height = getHeight() / 2;
        int i = height - (M2 / 2);
        int i2 = M + width;
        Rect rect = this.d;
        rect.set(width, i, i2, M2 + i);
        rect.inset(-hl.M(4.0f), -hl.M(4.0f));
        jl0 jl0Var = this.f;
        if (jl0Var != null) {
            jl0Var.setBounds(rect);
            this.f.draw(canvas);
        }
        if (B) {
            float M3 = hl.M(0.66f) + width;
            float f = height;
            float M4 = f - (hl.M(22.66f) / 2.0f);
            float M5 = hl.M(23.32f) + width;
            float M6 = (hl.M(22.66f) / 2.0f) + f;
            RectF rectF = this.e;
            rectF.set(M3, M4, M5, M6);
            imageReceiver.k0(rectF);
            imageReceiver.h(canvas, null);
        }
        this.a.c(width + r2, height, 1.0f, -1, canvas);
        int M7 = i2 - hl.M(17.0f);
        int M8 = height - hl.M(6.0f);
        int M9 = i2 - hl.M(5.0f);
        int M10 = hl.M(6.0f) + height;
        Drawable drawable = this.b;
        drawable.setBounds(M7, M8, M9, M10);
        drawable.draw(canvas);
    }

    public void setBlurredBackgroundDrawable(jl0 jl0Var) {
        jl0Var.r(hl.M(4.0f));
        jl0Var.s(hl.M(11.0f));
        this.f = jl0Var;
    }

    public void setImage(String str) {
        if (str == null) {
            setImage((Bitmap) null);
        } else {
            Utilities.e.c(new ie3(this, str, (byte) 23));
        }
    }

    public void setImage(Bitmap bitmap) {
        this.c.f0(bitmap);
        invalidate();
    }
}
