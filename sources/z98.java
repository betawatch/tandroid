// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z98 extends TextView {
    public final /* synthetic */ aa8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z98(aa8 aa8Var, Context context, int i) {
        super(context);
        this.a = aa8Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        aa8 aa8Var = this.a;
        if (aa8Var.e.getAdapter() instanceof c74) {
            ((c74) aa8Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        aa8 aa8Var = this.a;
        if (background != null) {
            j6c.F1(background, aa8Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(aa8Var.b(z ? 0.8f : 0.6f));
    }
}
