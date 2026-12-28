// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yge extends FrameLayout {
    public final ImageView a;
    public final hua b;
    public final wie c;
    public boolean d;

    public yge(Context context, wie wieVar) {
        super(context);
        this.c = wieVar;
        hua huaVar = new hua(context);
        this.b = huaVar;
        cke.W(huaVar, aje.d5, wieVar);
        huaVar.setTextSize(16);
        huaVar.setGravity(19);
        addView(huaVar, nqh.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        cke.s(imageView, aje.w6, wieVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, nqh.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = aje.b5;
        int i2 = sie.a;
        int v0 = aje.v0(null, i, false);
        setBackground(sie.d(v0, sie.b(v0), new float[0]));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            wie wieVar = this.c;
            Paint c = wieVar != null ? wieVar.c("paintDivider") : null;
            if (c == null) {
                c = aje.h0;
            }
            canvas.drawLine(nm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, c);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
