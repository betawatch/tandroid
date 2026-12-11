// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class wkb extends vkb {
    public final hib a;
    public final TL_stories.TL_mediaAreaSuggestedReaction b;
    public final nb9 c;
    public final /* synthetic */ zkb d;

    public wkb(zkb zkbVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction) {
        this.d = zkbVar;
        hib hibVar = new hib(null);
        this.a = hibVar;
        nb9 nb9Var = new nb9(null);
        this.c = nb9Var;
        this.b = tL_mediaAreaSuggestedReaction;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            hibVar.b(true, false);
        }
        if (tL_mediaAreaSuggestedReaction.dark) {
            hibVar.a();
        }
        nb9Var.i = true;
        nb9Var.e(sc9.d(tL_mediaAreaSuggestedReaction.reaction));
    }

    @Override // vkb
    public final void a(Canvas canvas, float f) {
        nb9 nb9Var = this.c;
        pm pmVar = nb9Var.b;
        ImageReceiver imageReceiver = pmVar != null ? pmVar.k : nb9Var.a;
        if (imageReceiver != null && imageReceiver.D() && imageReceiver.C()) {
            z99 y = imageReceiver.y();
            if (y == null || !y.u()) {
                zkb zkbVar = this.d;
                double d = zkbVar.b;
                double d2 = zkbVar.d;
                TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction = this.b;
                TL_stories.MediaAreaCoordinates mediaAreaCoordinates = tL_mediaAreaSuggestedReaction.coordinates;
                float f2 = (float) (((mediaAreaCoordinates.x * d2) / 100.0d) + d);
                double d3 = zkbVar.c;
                double d4 = zkbVar.e;
                float f3 = (float) (((mediaAreaCoordinates.y * d4) / 100.0d) + d3);
                float f4 = ((float) ((d2 * mediaAreaCoordinates.w) / 100.0d)) / 2.0f;
                float f5 = ((float) ((d4 * mediaAreaCoordinates.h) / 100.0d)) / 2.0f;
                hib hibVar = this.a;
                hibVar.setBounds((int) (f2 - f4), (int) (f3 - f5), (int) (f4 + f2), (int) (f5 + f3));
                hibVar.e = (int) (255.0f * f);
                canvas.save();
                double d5 = tL_mediaAreaSuggestedReaction.coordinates.rotation;
                if (d5 != 0.0d) {
                    canvas.rotate((float) d5, f2, f3);
                }
                Rect rect = am.Q;
                float height = (hibVar.getBounds().height() * 0.61f) / 2.0f;
                rect.set((int) (hibVar.getBounds().centerX() - height), (int) (hibVar.getBounds().centerY() - height), (int) (hibVar.getBounds().centerX() + height), (int) (hibVar.getBounds().centerY() + height));
                hibVar.c(1.0f);
                hibVar.draw(canvas);
                nb9Var.c(rect);
                nb9Var.h = f;
                nb9Var.d(hibVar.a == 1 ? -1 : -16777216);
                nb9Var.a(canvas);
                canvas.restore();
            }
        }
    }

    @Override // vkb
    public final void b(boolean z) {
        this.c.b(z);
    }

    @Override // vkb
    public final void c(View view) {
        nb9 nb9Var = this.c;
        if (nb9Var.f == view) {
            return;
        }
        if (!nb9Var.g) {
            nb9Var.f = view;
            return;
        }
        nb9Var.b(false);
        nb9Var.f = view;
        nb9Var.b(true);
    }
}
