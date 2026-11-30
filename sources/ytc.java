// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ytc extends fn2 {
    public final /* synthetic */ auc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ytc(auc aucVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.M = aucVar;
    }

    @Override // fn2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        auc aucVar = this.M;
        FrameLayout.LayoutParams layoutParams = aucVar.Q;
        if (aucVar.j0) {
            return;
        }
        this.x = 1.0f;
        if (aucVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, aucVar.U));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * aucVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = aucVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((aucVar.O.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                aucVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (aucVar.i0 == null) {
                    aucVar.i0 = new juc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    aucVar.m();
                }
                Drawable drawable = this.c;
                aucVar.i0.setBounds(drawable.getBounds());
                juc jucVar = aucVar.i0;
                jucVar.i = aucVar.g0.c;
                this.c = jucVar;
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
