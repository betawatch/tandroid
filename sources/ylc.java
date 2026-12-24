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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ylc extends yuc {
    public final b73 q3;
    public final io r3;
    public Drawable s3;
    public int t3;
    public final Paint u3;

    public ylc(Activity activity, int i, vlc vlcVar, plc plcVar, plc plcVar2, h8c h8cVar) {
        super(activity, i, 0, false, vlcVar, plcVar, plcVar2, h8cVar);
        this.q3 = new b73((byte) 13);
        this.r3 = new io(320L, this, m93.h);
        this.u3 = new Paint(1);
    }

    @Override // yuc, uo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.r3.e(canScrollVertically(-1));
        if (e > 0.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), j38.d4, 31);
        } else {
            canvas2 = canvas;
        }
        float height = getHeight();
        float f = 0.0f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof hmc) {
                hmc hmcVar = (hmc) childAt;
                if (hmcVar.I) {
                    if (height > hmcVar.getY()) {
                        height = hmcVar.getY();
                        RecyclerView.U(hmcVar);
                    }
                    if (f < hmcVar.getY() + hmcVar.getHeight()) {
                        f = hmcVar.getY() + hmcVar.getHeight();
                        RecyclerView.U(hmcVar);
                    }
                }
            }
        }
        if (f > height) {
            int i2 = l8c.m9;
            h8c h8cVar = this.r2;
            int u0 = l8c.u0(i2, h8cVar);
            Paint paint = this.u3;
            paint.setColor(u0);
            RectF rectF = cn.P;
            rectF.set((getWidth() - cn.M(56.0f)) / 2.0f, height, (cn.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), paint);
            if (this.s3 == null) {
                this.s3 = getContext().getResources().getDrawable(R.drawable.msg_limit_pin).mutate();
            }
            int u02 = l8c.u0(l8c.V8, h8cVar);
            if (this.t3 != u02) {
                Drawable drawable = this.s3;
                this.t3 = u02;
                drawable.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
            }
            this.s3.setBounds((int) (rectF.left + cn.M(4.0f)), (int) (rectF.top + cn.M(2.66f)), (int) (rectF.left + cn.M(13.66f)), (int) (rectF.top + cn.M(12.32f)));
            this.s3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (e > 0.0f) {
            canvas2.save();
            RectF rectF2 = cn.P;
            rectF2.set(0.0f, 0.0f, getWidth(), cn.M(12.0f));
            this.q3.l(canvas2, rectF2, 1, e);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
