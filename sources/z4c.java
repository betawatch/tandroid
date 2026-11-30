// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z4c extends odc {
    public final cn3 n3;
    public final mm o3;
    public Drawable p3;
    public int q3;
    public final Paint r3;

    public z4c(Activity activity, int i, w4c w4cVar, r4c r4cVar, r4c r4cVar2, trb trbVar) {
        super(activity, i, 0, false, w4cVar, r4cVar, r4cVar2, trbVar);
        this.n3 = new cn3((byte) 8);
        this.o3 = new mm(320L, this, v43.h);
        this.r3 = new Paint(1);
    }

    @Override // odc, ra9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.o3.d(canScrollVertically(-1));
        if (d > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), lq7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        float height = getHeight();
        float f = 0.0f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof i5c) {
                i5c i5cVar = (i5c) childAt;
                if (i5cVar.F) {
                    if (height > i5cVar.getY()) {
                        height = i5cVar.getY();
                        RecyclerView.S(i5cVar);
                    }
                    if (f < i5cVar.getY() + i5cVar.getHeight()) {
                        f = i5cVar.getY() + i5cVar.getHeight();
                        RecyclerView.S(i5cVar);
                    }
                }
            }
        }
        if (f > height) {
            int i2 = xrb.s9;
            trb trbVar = this.o2;
            int v0 = xrb.v0(i2, trbVar);
            Paint paint = this.r3;
            paint.setColor(v0);
            RectF rectF = hl.P;
            rectF.set((getWidth() - hl.M(56.0f)) / 2.0f, height, (hl.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), paint);
            if (this.p3 == null) {
                this.p3 = getContext().getResources().getDrawable(R.drawable.msg_limit_pin).mutate();
            }
            int v02 = xrb.v0(xrb.b9, trbVar);
            if (this.q3 != v02) {
                Drawable drawable = this.p3;
                this.q3 = v02;
                drawable.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
            }
            this.p3.setBounds((int) (rectF.left + hl.M(4.0f)), (int) (rectF.top + hl.M(2.66f)), (int) (rectF.left + hl.M(13.66f)), (int) (rectF.top + hl.M(12.32f)));
            this.p3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (d > 0.0f) {
            canvas2.save();
            RectF rectF2 = hl.P;
            rectF2.set(0.0f, 0.0f, getWidth(), hl.M(12.0f));
            this.n3.r(canvas2, rectF2, 1, d);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
