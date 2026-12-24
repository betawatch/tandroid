// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zia {
    public int a;
    public ArrayList b;
    public float c = 1.0f;
    public final OvershootInterpolator d = new OvershootInterpolator(3.0f);
    public final /* synthetic */ aja e;

    public zia(aja ajaVar) {
        this.e = ajaVar;
    }

    public final void a(Canvas canvas, Drawable drawable, hja hjaVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.e.n3.o1);
        } else if ((hjaVar.r || hjaVar.S) && hjaVar.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = hjaVar.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), hjaVar.f.w());
            hjaVar.f.setAlpha(f);
            hjaVar.f.g(canvas);
            canvas.restore();
        }
    }
}
