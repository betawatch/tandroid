// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ykb extends vkb {
    public final xkb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ zkb d;

    public ykb(zkb zkbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = zkbVar;
        this.b = tL_mediaAreaWeather;
        q5d q5dVar = new q5d();
        q5dVar.c = tL_mediaAreaWeather.emoji;
        q5dVar.d = (float) tL_mediaAreaWeather.temperature_c;
        xkb xkbVar = new xkb(this, a.b, am.p);
        this.a = xkbVar;
        xkbVar.setMaxWidth(am.q.x);
        xkbVar.setIsVideo(false);
        xkbVar.d(djc.t0, q5dVar.c);
        xkbVar.setText(q5dVar.a());
        xkbVar.e(3, tL_mediaAreaWeather.color);
        xkbVar.f();
    }

    @Override // vkb
    public final void a(Canvas canvas, float f) {
        zkb zkbVar = this.d;
        double d = zkbVar.b;
        double d2 = zkbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = zkbVar.c;
        double d4 = zkbVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        xkb xkbVar = this.a;
        float min = Math.min(f4 / ((xkbVar.getWidthInternal() - xkbVar.getPaddingLeft()) - xkbVar.getPaddingRight()), f5 / ((xkbVar.getHeightInternal() - xkbVar.getPaddingTop()) - xkbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - xkbVar.getPaddingLeft(), ((-r3) / 2.0f) - xkbVar.getPaddingTop());
        xkbVar.a(canvas);
        canvas.restore();
    }

    @Override // vkb
    public final void b(boolean z) {
        xkb xkbVar = this.a;
        if (!z) {
            xkbVar.L = false;
            xkbVar.r.K();
            xkbVar.s.K();
        } else {
            xkbVar.L = true;
            if (xkbVar.M) {
                xkbVar.s.I();
            } else {
                xkbVar.r.I();
            }
        }
    }

    @Override // vkb
    public final void c(View view) {
        this.c = view;
    }
}
