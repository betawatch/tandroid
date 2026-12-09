// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zo8 extends View {
    public final Drawable a;
    public final nn0 b;
    public final byte c;
    public ap8 d;

    /* JADX WARN: Multi-variable type inference failed */
    public zo8(Context context, int i) {
        super(context);
        this.b = new nn0(380L, this, t63.h);
        this.c = i;
        Drawable e = k10.e(context, R.drawable.outline_poll_attach_24);
        this.a = e;
        lxb.x(this, e, nwb.o7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(ap8 ap8Var, boolean z) {
        ap8 ap8Var2;
        ap8 ap8Var3;
        this.b.a(ap8Var != null, z);
        if (isAttachedToWindow() && (ap8Var3 = this.d) != null) {
            ap8Var3.b();
        }
        this.d = ap8Var;
        if (!isAttachedToWindow() || (ap8Var2 = this.d) == null) {
            return;
        }
        ap8Var2.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ap8 ap8Var = this.d;
        if (ap8Var != null) {
            ap8Var.a(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ap8 ap8Var = this.d;
        if (ap8Var != null) {
            ap8Var.b();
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
            ap8 ap8Var = this.d;
            if (ap8Var != null) {
                ap8Var.c(canvas, bm.M(f3), bm.M(f3));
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
