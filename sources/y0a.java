// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y0a extends FrameLayout implements vsb {
    private final Path a;
    public ul0 b;

    public y0a(Activity activity) {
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
        this.a.addRoundRect(gl.M(9.0f), gl.M(9.0f), i - gl.M(9.0f), i2 - gl.M(9.0f), gl.M(16.0f), gl.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(ul0 ul0Var) {
        this.b = ul0Var;
        setBackground(ul0Var);
    }

    @Override // vsb
    public final void updateColors() {
        ul0 ul0Var = this.b;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
