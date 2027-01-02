// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vv9 extends FrameLayout implements xue {
    private final Path a;
    public zm0 b;

    public vv9(Activity activity) {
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
        this.a.addRoundRect(pm.M(9.0f), pm.M(9.0f), i - pm.M(9.0f), i2 - pm.M(9.0f), pm.M(16.0f), pm.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(zm0 zm0Var) {
        this.b = zm0Var;
        setBackground(zm0Var);
    }

    @Override // xue
    public final void updateColors() {
        zm0 zm0Var = this.b;
        if (zm0Var != null) {
            zm0Var.updateColors();
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
