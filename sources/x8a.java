// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class x8a {
    public int a;
    public ArrayList b;
    public float c = 1.0f;
    public final OvershootInterpolator d = new OvershootInterpolator(3.0f);
    public final /* synthetic */ y8a e;

    public x8a(y8a y8aVar) {
        this.e = y8aVar;
    }

    public final void a(Canvas canvas, Drawable drawable, f9a f9aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.e.n3.o1);
        } else if ((f9aVar.r || f9aVar.S) && f9aVar.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = f9aVar.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), f9aVar.f.w());
            f9aVar.f.setAlpha(f);
            f9aVar.f.g(canvas);
            canvas.restore();
        }
    }
}
