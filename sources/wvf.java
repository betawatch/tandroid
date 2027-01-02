// default package

import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wvf extends View {
    public fma a;
    public boolean b;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        fma fmaVar;
        if (this.b || (fmaVar = this.a) == null) {
            return;
        }
        fmaVar.b(canvas, this);
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
