// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wn implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ wn(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                ((zn) this.b).invalidateSelf();
                break;
            case 1:
                ((pm0) this.b).invalidateSelf();
                break;
            case 2:
                ((ti2) this.b).invalidateSelf();
                break;
            case 3:
                ((yk2) this.b).invalidateSelf();
                break;
            case 4:
                break;
            case 5:
                ((v15) this.b).c.invalidate();
                break;
            case 6:
                ((x15) this.b).c.invalidate();
                break;
            case 7:
                em1 em1Var = ((yy8) this.b).g;
                if (em1Var != null) {
                    em1Var.invalidate();
                    break;
                }
                break;
            case 8:
                lb9 lb9Var = (lb9) this.b;
                View view = lb9Var.V;
                if (view != null) {
                    view.invalidate();
                    if (lb9Var.Q && view.getParent() != null && (view.getParent().getParent() instanceof View)) {
                        ((View) view.getParent().getParent()).invalidate();
                        break;
                    }
                }
                break;
            case 9:
                ((hm9) this.b).b.invalidate();
                break;
            case 10:
                ((v5a) this.b).b.run();
                break;
            case 11:
                ((r1b) this.b).h.invalidate();
                break;
            default:
                ((fac) this.b).invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        switch (this.a) {
            case 0:
                ((zn) this.b).scheduleSelf(runnable, j);
                break;
            case 1:
                ((pm0) this.b).scheduleSelf(runnable, j);
                break;
            case 2:
                ((ti2) this.b).scheduleSelf(runnable, j);
                break;
            case 3:
                ((yk2) this.b).scheduleSelf(runnable, j);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j);
                    break;
                }
                break;
            case 5:
                ((v15) this.b).c.invalidate();
                break;
            case 6:
                ((x15) this.b).c.invalidate();
                break;
            case 8:
                View view = ((lb9) this.b).V;
                if (view != null) {
                    view.scheduleDrawable(drawable, runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        switch (this.a) {
            case 0:
                ((zn) this.b).unscheduleSelf(runnable);
                break;
            case 1:
                ((pm0) this.b).unscheduleSelf(runnable);
                break;
            case 2:
                ((ti2) this.b).unscheduleSelf(runnable);
                break;
            case 3:
                ((yk2) this.b).unscheduleSelf(runnable);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
            case 5:
                ((v15) this.b).c.invalidate();
                break;
            case 6:
                ((x15) this.b).c.invalidate();
                break;
            case 8:
                View view = ((lb9) this.b).V;
                if (view != null) {
                    view.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
        }
    }

    private final void a(Drawable drawable) {
    }

    private final void g(Drawable drawable, Runnable runnable) {
    }

    private final void h(Drawable drawable, Runnable runnable) {
    }

    private final void i(Drawable drawable, Runnable runnable) {
    }

    private final void j(Drawable drawable, Runnable runnable) {
    }

    private final void k(Drawable drawable, Runnable runnable) {
    }

    private final void b(Drawable drawable, Runnable runnable, long j) {
    }

    private final void c(Drawable drawable, Runnable runnable, long j) {
    }

    private final void d(Drawable drawable, Runnable runnable, long j) {
    }

    private final void e(Drawable drawable, Runnable runnable, long j) {
    }

    private final void f(Drawable drawable, Runnable runnable, long j) {
    }
}
