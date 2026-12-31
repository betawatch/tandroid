// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yo implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ yo(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                ((bp) this.b).invalidateSelf();
                break;
            case 1:
                ((ln0) this.b).invalidateSelf();
                break;
            case 2:
                ((mh2) this.b).invalidateSelf();
                break;
            case 3:
                ((qj2) this.b).invalidateSelf();
                break;
            case 4:
                break;
            case 5:
                ((h25) this.b).c.invalidate();
                break;
            case 6:
                ((j25) this.b).c.invalidate();
                break;
            case 7:
                wl1 wl1Var = ((hx8) this.b).g;
                if (wl1Var != null) {
                    wl1Var.invalidate();
                    break;
                }
                break;
            case 8:
                n99 n99Var = (n99) this.b;
                View view = n99Var.V;
                if (view != null) {
                    view.invalidate();
                    if (n99Var.Q && view.getParent() != null && (view.getParent().getParent() instanceof View)) {
                        ((View) view.getParent().getParent()).invalidate();
                        break;
                    }
                }
                break;
            case 9:
                ((vj9) this.b).b.invalidate();
                break;
            case 10:
                ((d3a) this.b).b.run();
                break;
            case 11:
                ((nxa) this.b).h.invalidate();
                break;
            case 12:
                ((View) this.b).invalidate();
                break;
            default:
                ((j9f) this.b).invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        switch (this.a) {
            case 0:
                ((bp) this.b).scheduleSelf(runnable, j);
                break;
            case 1:
                ((ln0) this.b).scheduleSelf(runnable, j);
                break;
            case 2:
                ((mh2) this.b).scheduleSelf(runnable, j);
                break;
            case 3:
                ((qj2) this.b).scheduleSelf(runnable, j);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j);
                    break;
                }
                break;
            case 5:
                ((h25) this.b).c.invalidate();
                break;
            case 6:
                ((j25) this.b).c.invalidate();
                break;
            case 8:
                View view = ((n99) this.b).V;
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
                ((bp) this.b).unscheduleSelf(runnable);
                break;
            case 1:
                ((ln0) this.b).unscheduleSelf(runnable);
                break;
            case 2:
                ((mh2) this.b).unscheduleSelf(runnable);
                break;
            case 3:
                ((qj2) this.b).unscheduleSelf(runnable);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
            case 5:
                ((h25) this.b).c.invalidate();
                break;
            case 6:
                ((j25) this.b).c.invalidate();
                break;
            case 8:
                View view = ((n99) this.b).V;
                if (view != null) {
                    view.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
        }
    }

    private final void a(Drawable drawable) {
    }

    private final void h(Drawable drawable, Runnable runnable) {
    }

    private final void i(Drawable drawable, Runnable runnable) {
    }

    private final void j(Drawable drawable, Runnable runnable) {
    }

    private final void k(Drawable drawable, Runnable runnable) {
    }

    private final void l(Drawable drawable, Runnable runnable) {
    }

    private final void m(Drawable drawable, Runnable runnable) {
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

    private final void g(Drawable drawable, Runnable runnable, long j) {
    }
}
