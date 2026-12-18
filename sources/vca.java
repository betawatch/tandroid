// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vca extends FrameLayout implements c6c {
    private final Path a;
    public hn0 b;

    public vca(Activity activity) {
        super(activity);
        this.a = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.rewind();
        this.a.addRoundRect(cm.M(9.0f), cm.M(9.0f), i - cm.M(9.0f), i2 - cm.M(9.0f), cm.M(16.0f), cm.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(hn0 hn0Var) {
        this.b = hn0Var;
        setBackground(hn0Var);
    }

    @Override // c6c
    public final void updateColors() {
        hn0 hn0Var = this.b;
        if (hn0Var != null) {
            hn0Var.updateColors();
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
