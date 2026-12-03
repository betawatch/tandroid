// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                ((m15) this.b).c.invalidate();
                break;
            case 6:
                ((o15) this.b).c.invalidate();
                break;
            case 7:
                em1 em1Var = ((qx8) this.b).g;
                if (em1Var != null) {
                    em1Var.invalidate();
                    break;
                }
                break;
            case 8:
                da9 da9Var = (da9) this.b;
                View view = da9Var.V;
                if (view != null) {
                    view.invalidate();
                    if (da9Var.Q && view.getParent() != null && (view.getParent().getParent() instanceof View)) {
                        ((View) view.getParent().getParent()).invalidate();
                        break;
                    }
                }
                break;
            case 9:
                ((bl9) this.b).b.invalidate();
                break;
            case 10:
                ((n4a) this.b).b.run();
                break;
            case 11:
                ((e0b) this.b).h.invalidate();
                break;
            default:
                ((r8c) this.b).invalidateSelf();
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
                ((m15) this.b).c.invalidate();
                break;
            case 6:
                ((o15) this.b).c.invalidate();
                break;
            case 8:
                View view = ((da9) this.b).V;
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
                ((m15) this.b).c.invalidate();
                break;
            case 6:
                ((o15) this.b).c.invalidate();
                break;
            case 8:
                View view = ((da9) this.b).V;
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
