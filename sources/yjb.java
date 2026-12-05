// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class yjb extends vjb {
    public final xjb a;
    public final TL_stories.TL_mediaAreaWeather b;
    public View c;
    public final /* synthetic */ zjb d;

    public yjb(zjb zjbVar, TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather) {
        this.d = zjbVar;
        this.b = tL_mediaAreaWeather;
        y4d y4dVar = new y4d();
        y4dVar.c = tL_mediaAreaWeather.emoji;
        y4dVar.d = (float) tL_mediaAreaWeather.temperature_c;
        xjb xjbVar = new xjb(this, a.b, pl.p);
        this.a = xjbVar;
        xjbVar.setMaxWidth(pl.q.x);
        xjbVar.setIsVideo(false);
        xjbVar.d(nic.t0, y4dVar.c);
        xjbVar.setText(y4dVar.a());
        xjbVar.e(3, tL_mediaAreaWeather.color);
        xjbVar.f();
    }

    @Override // vjb
    public final void a(Canvas canvas, float f) {
        zjb zjbVar = this.d;
        double d = zjbVar.b;
        double d2 = zjbVar.d;
        TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = this.b;
        TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaWeather.coordinates;
        float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
        double d3 = zjbVar.c;
        double d4 = zjbVar.e;
        float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
        float f4 = (float) ((d2 * mediaAreaCoordinates.w) / 100.0d);
        float f5 = (float) ((d4 * mediaAreaCoordinates.h) / 100.0d);
        canvas.save();
        canvas.translate(f2, f3);
        xjb xjbVar = this.a;
        float min = Math.min(f4 / ((xjbVar.getWidthInternal() - xjbVar.getPaddingLeft()) - xjbVar.getPaddingRight()), f5 / ((xjbVar.getHeightInternal() - xjbVar.getPaddingTop()) - xjbVar.getPaddingBottom()));
        canvas.scale(min, min);
        double d5 = tL_mediaAreaWeather.coordinates.rotation;
        if (d5 != 0.0d) {
            canvas.rotate((float) d5);
        }
        canvas.translate(((-r2) / 2.0f) - xjbVar.getPaddingLeft(), ((-r3) / 2.0f) - xjbVar.getPaddingTop());
        xjbVar.a(canvas);
        canvas.restore();
    }

    @Override // vjb
    public final void b(boolean z) {
        xjb xjbVar = this.a;
        if (!z) {
            xjbVar.L = false;
            xjbVar.r.K();
            xjbVar.s.K();
        } else {
            xjbVar.L = true;
            if (xjbVar.M) {
                xjbVar.s.I();
            } else {
                xjbVar.r.I();
            }
        }
    }

    @Override // vjb
    public final void c(View view) {
        this.c = view;
    }
}
