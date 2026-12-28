// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xw extends View {
    public final /* synthetic */ yw a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xw(yw ywVar, Activity activity) {
        super(activity);
        this.a = ywVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float i;
        yw ywVar = this.a;
        if (ywVar.e == null) {
            return;
        }
        int b = ywVar.c.b();
        int M = nm.M(4.0f) + g59.x(6.0f, b - 1, nm.M(7.0f) * b);
        float f = ywVar.x + ywVar.w;
        if (M < getMeasuredWidth()) {
            i = (getMeasuredWidth() - M) / 2.0f;
        } else {
            float M2 = nm.M(4.0f);
            int M3 = nm.M(13.0f);
            i = M2 - (Utilities.i(f - (((getMeasuredWidth() - nm.M(8.0f)) / 2) / M3), Math.max(0, (b - (r10 << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i2 = 0; i2 < ywVar.e.items.size(); i2++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i2 - f));
            l.G1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(nm.M(4.0f) + i + (nm.M(13.0f) * i2), getMeasuredHeight() / 2.0f, (nm.M(1.0f) * max) + nm.M(2.0f), l.G1);
        }
        canvas.restore();
    }
}
