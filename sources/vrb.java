// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vrb extends FrameLayout {
    public final ImageView a;
    public final ura b;
    public final stb c;
    public boolean d;

    public vrb(Context context, stb stbVar) {
        super(context);
        this.c = stbVar;
        ura uraVar = new ura(context);
        this.b = uraVar;
        uub.W(uraVar, wtb.j5, stbVar);
        uraVar.setTextSize(16);
        uraVar.setGravity(19);
        addView(uraVar, sye.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        uub.s(imageView, wtb.C6, stbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, sye.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = wtb.h5;
        int i2 = otb.a;
        int w0 = wtb.w0(null, i, false);
        setBackground(otb.d(w0, otb.b(w0), new float[0]));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            stb stbVar = this.c;
            Paint e = stbVar != null ? stbVar.e("paintDivider") : null;
            if (e == null) {
                e = wtb.j0;
            }
            canvas.drawLine(pl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, e);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
