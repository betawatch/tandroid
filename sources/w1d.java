// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class w1d extends ip2 {
    public final /* synthetic */ y1d M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1d(y1d y1dVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.M = y1dVar;
    }

    @Override // ip2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        y1d y1dVar = this.M;
        FrameLayout.LayoutParams layoutParams = y1dVar.Q;
        if (y1dVar.j0) {
            return;
        }
        this.x = 1.0f;
        if (y1dVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, y1dVar.U));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * y1dVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = y1dVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((y1dVar.O.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                y1dVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (y1dVar.i0 == null) {
                    y1dVar.i0 = new h2d(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    y1dVar.m();
                }
                Drawable drawable = this.c;
                y1dVar.i0.setBounds(drawable.getBounds());
                h2d h2dVar = y1dVar.i0;
                h2dVar.i = y1dVar.g0.c;
                this.c = h2dVar;
                this.d = false;
                this.x = 1.0f - max;
                super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
                this.c = drawable;
                this.d = true;
            }
            this.x = max;
            if (max == 0.0f) {
                return;
            }
        }
        super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
    }
}
