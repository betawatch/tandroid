// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vn implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ vn(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                ((yn) this.b).invalidateSelf();
                break;
            case 1:
                ((om0) this.b).invalidateSelf();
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
                ((l15) this.b).c.invalidate();
                break;
            case 6:
                ((n15) this.b).c.invalidate();
                break;
            case 7:
                em1 em1Var = ((px8) this.b).g;
                if (em1Var != null) {
                    em1Var.invalidate();
                    break;
                }
                break;
            case 8:
                ca9 ca9Var = (ca9) this.b;
                View view = ca9Var.V;
                if (view != null) {
                    view.invalidate();
                    if (ca9Var.Q && view.getParent() != null && (view.getParent().getParent() instanceof View)) {
                        ((View) view.getParent().getParent()).invalidate();
                        break;
                    }
                }
                break;
            case 9:
                ((al9) this.b).b.invalidate();
                break;
            case 10:
                ((m4a) this.b).b.run();
                break;
            case 11:
                ((d0b) this.b).h.invalidate();
                break;
            default:
                ((q8c) this.b).invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        switch (this.a) {
            case 0:
                ((yn) this.b).scheduleSelf(runnable, j);
                break;
            case 1:
                ((om0) this.b).scheduleSelf(runnable, j);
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
                ((l15) this.b).c.invalidate();
                break;
            case 6:
                ((n15) this.b).c.invalidate();
                break;
            case 8:
                View view = ((ca9) this.b).V;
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
                ((yn) this.b).unscheduleSelf(runnable);
                break;
            case 1:
                ((om0) this.b).unscheduleSelf(runnable);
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
                ((l15) this.b).c.invalidate();
                break;
            case 6:
                ((n15) this.b).c.invalidate();
                break;
            case 8:
                View view = ((ca9) this.b).V;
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
