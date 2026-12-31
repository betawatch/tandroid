// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wse extends FrameLayout {
    public final ImageView a;
    public final kpa b;
    public final wue c;
    public boolean d;

    public wse(Context context, wue wueVar) {
        super(context);
        this.c = wueVar;
        kpa kpaVar = new kpa(context);
        this.b = kpaVar;
        bwe.W(kpaVar, ave.d5, wueVar);
        kpaVar.setTextSize(16);
        kpaVar.setGravity(19);
        addView(kpaVar, g2i.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        bwe.s(imageView, ave.w6, wueVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, g2i.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = ave.b5;
        int i2 = sue.a;
        int v0 = ave.v0(null, i, false);
        setBackground(sue.d(v0, sue.b(v0), new float[0]));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            wue wueVar = this.c;
            Paint c = wueVar != null ? wueVar.c("paintDivider") : null;
            if (c == null) {
                c = ave.h0;
            }
            canvas.drawLine(pm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, c);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
