// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class vz7 extends TextView {
    public final /* synthetic */ wz7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz7(wz7 wz7Var, Context context, int i) {
        super(context);
        this.a = wz7Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        wz7 wz7Var = this.a;
        if (wz7Var.e.getAdapter() instanceof l34) {
            ((l34) wz7Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        wz7 wz7Var = this.a;
        if (background != null) {
            xtb.F1(background, wz7Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(wz7Var.b(z ? 0.8f : 0.6f));
    }
}
