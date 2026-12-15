// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vp8 extends View {
    public final Drawable a;
    public final on0 b;
    public final byte c;
    public wp8 d;

    /* JADX WARN: Multi-variable type inference failed */
    public vp8(Context context, int i) {
        super(context);
        this.b = new on0(380L, this, f73.h);
        this.c = i;
        Drawable e = o40.e(context, R.drawable.outline_poll_attach_24);
        this.a = e;
        izb.x(this, e, gyb.i7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(wp8 wp8Var, boolean z) {
        wp8 wp8Var2;
        wp8 wp8Var3;
        this.b.a(wp8Var != null, z);
        if (isAttachedToWindow() && (wp8Var3 = this.d) != null) {
            wp8Var3.b();
        }
        this.d = wp8Var;
        if (!isAttachedToWindow() || (wp8Var2 = this.d) == null) {
            return;
        }
        wp8Var2.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        wp8 wp8Var = this.d;
        if (wp8Var != null) {
            wp8Var.a(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        wp8 wp8Var = this.d;
        if (wp8Var != null) {
            wp8Var.b();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float f = this.b.e;
        if (f < 1.0f) {
            canvas.save();
            float f2 = 1.0f - f;
            canvas.scale(f2, f2, width, height);
            this.a.draw(canvas);
            canvas.restore();
        }
        if (f > 0.0f) {
            float f3 = this.c;
            int M = bm.M(f3);
            int width2 = (getWidth() - M) / 2;
            int height2 = (getHeight() - M) / 2;
            canvas.save();
            canvas.translate(width2, height2);
            canvas.scale(f, f, bm.M(f3) / 2.0f, bm.M(f3) / 2.0f);
            wp8 wp8Var = this.d;
            if (wp8Var != null) {
                wp8Var.c(canvas, bm.M(f3), bm.M(f3));
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = bm.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
