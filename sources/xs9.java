// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Region;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xs9 {
    public float a;
    public boolean b;
    public float c;
    public float d;
    public float e;
    public ValueAnimator f;
    private final Path g = new Path();

    public final void a(Canvas canvas) {
        if (this.a > 0.0f) {
            this.g.rewind();
            this.g.addCircle(this.c, this.d, this.e * this.a, Path.Direction.CW);
            canvas.clipPath(this.g, Region.Op.DIFFERENCE);
        }
    }

    public final boolean b() {
        return this.b && this.a >= 1.0f;
    }

    public final void c(View view, float f, float f2, float f3, float f4) {
        if (this.b || this.f != null) {
            return;
        }
        this.c = f;
        this.d = f2;
        this.e = (float) Math.sqrt((f4 * f4) + (f3 * f3));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.setDuration((long) Utilities.i(this.e * 0.3f, 550.0f, 250.0f));
        this.f.setInterpolator(t63.j);
        this.f.addUpdateListener(new fl(this, view, (byte) 29));
        this.f.addListener(new qj8((Object) this, (Object) view, (byte) 11));
        this.f.start();
    }
}
