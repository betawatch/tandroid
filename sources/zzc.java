// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class zzc extends wo2 {
    public final /* synthetic */ b0d M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzc(b0d b0dVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.M = b0dVar;
    }

    @Override // wo2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        b0d b0dVar = this.M;
        FrameLayout.LayoutParams layoutParams = b0dVar.Q;
        if (b0dVar.j0) {
            return;
        }
        this.x = 1.0f;
        if (b0dVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, b0dVar.U));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * b0dVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = b0dVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((b0dVar.O.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                b0dVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (b0dVar.i0 == null) {
                    b0dVar.i0 = new k0d(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    b0dVar.m();
                }
                Drawable drawable = this.c;
                b0dVar.i0.setBounds(drawable.getBounds());
                k0d k0dVar = b0dVar.i0;
                k0dVar.i = b0dVar.g0.c;
                this.c = k0dVar;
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
