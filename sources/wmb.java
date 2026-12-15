// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class wmb extends tmb {
    public final vmb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ xmb d;

    public wmb(xmb xmbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = xmbVar;
        this.b = tL_mediaAreaWeather;
        y7d y7dVar = new y7d();
        y7dVar.c = tL_mediaAreaWeather.emoji;
        y7dVar.d = (float) tL_mediaAreaWeather.temperature_c;
        vmb vmbVar = new vmb(this, a.b, bm.p);
        this.a = vmbVar;
        vmbVar.setMaxWidth(bm.q.x);
        vmbVar.setIsVideo(false);
        vmbVar.d(ilc.t0, y7dVar.c);
        vmbVar.setText(y7dVar.a());
        vmbVar.e(3, tL_mediaAreaWeather.color);
        vmbVar.f();
    }

    @Override // tmb
    public final void a(Canvas canvas, float f) {
        xmb xmbVar = this.d;
        double d = xmbVar.b;
        double d2 = xmbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = xmbVar.c;
        double d4 = xmbVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        vmb vmbVar = this.a;
        float min = Math.min(f4 / ((vmbVar.getWidthInternal() - vmbVar.getPaddingLeft()) - vmbVar.getPaddingRight()), f5 / ((vmbVar.getHeightInternal() - vmbVar.getPaddingTop()) - vmbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - vmbVar.getPaddingLeft(), ((-r3) / 2.0f) - vmbVar.getPaddingTop());
        vmbVar.a(canvas);
        canvas.restore();
    }

    @Override // tmb
    public final void b(boolean z) {
        vmb vmbVar = this.a;
        if (!z) {
            vmbVar.L = false;
            vmbVar.r.K();
            vmbVar.s.K();
        } else {
            vmbVar.L = true;
            if (vmbVar.M) {
                vmbVar.s.I();
            } else {
                vmbVar.r.I();
            }
        }
    }

    @Override // tmb
    public final void c(View view) {
        this.c = view;
    }
}
