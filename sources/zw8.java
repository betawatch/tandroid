// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zw8 extends View {
    public final Drawable a;
    public final ep0 b;
    public final byte c;
    public ax8 d;

    /* JADX WARN: Multi-variable type inference failed */
    public zw8(Context context, int i) {
        super(context);
        this.b = new ep0(380L, this, k93.h);
        this.c = i;
        Drawable e = y50.e(context, R.drawable.outline_poll_attach_24);
        this.a = e;
        f8c.x(this, e, d7c.i7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(ax8 ax8Var, boolean z) {
        ax8 ax8Var2;
        ax8 ax8Var3;
        this.b.a(ax8Var != null, z);
        if (isAttachedToWindow() && (ax8Var3 = this.d) != null) {
            ax8Var3.b();
        }
        this.d = ax8Var;
        if (!isAttachedToWindow() || (ax8Var2 = this.d) == null) {
            return;
        }
        ax8Var2.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax8 ax8Var = this.d;
        if (ax8Var != null) {
            ax8Var.a(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax8 ax8Var = this.d;
        if (ax8Var != null) {
            ax8Var.b();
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
            int M = cn.M(f3);
            int width2 = (getWidth() - M) / 2;
            int height2 = (getHeight() - M) / 2;
            canvas.save();
            canvas.translate(width2, height2);
            canvas.scale(f, f, cn.M(f3) / 2.0f, cn.M(f3) / 2.0f);
            ax8 ax8Var = this.d;
            if (ax8Var != null) {
                ax8Var.c(canvas, cn.M(f3), cn.M(f3));
            }
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = cn.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
