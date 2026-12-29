// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wo implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ wo(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                ((zo) this.b).invalidateSelf();
                break;
            case 1:
                ((rn0) this.b).invalidateSelf();
                break;
            case 2:
                ((zi2) this.b).invalidateSelf();
                break;
            case 3:
                ((dl2) this.b).invalidateSelf();
                break;
            case 4:
                break;
            case 5:
                ((b55) this.b).c.invalidate();
                break;
            case 6:
                ((d55) this.b).c.invalidate();
                break;
            case 7:
                pm1 pm1Var = ((k29) this.b).g;
                if (pm1Var != null) {
                    pm1Var.invalidate();
                    break;
                }
                break;
            case 8:
                ye9 ye9Var = (ye9) this.b;
                View view = ye9Var.V;
                if (view != null) {
                    view.invalidate();
                    if (ye9Var.Q && view.getParent() != null && (view.getParent().getParent() instanceof View)) {
                        ((View) view.getParent().getParent()).invalidate();
                        break;
                    }
                }
                break;
            case 9:
                ((kp9) this.b).b.invalidate();
                break;
            case 10:
                ((e9a) this.b).b.run();
                break;
            case 11:
                ((j4b) this.b).h.invalidate();
                break;
            case 12:
                ((View) this.b).invalidate();
                break;
            default:
                ((z0f) this.b).invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        switch (this.a) {
            case 0:
                ((zo) this.b).scheduleSelf(runnable, j);
                break;
            case 1:
                ((rn0) this.b).scheduleSelf(runnable, j);
                break;
            case 2:
                ((zi2) this.b).scheduleSelf(runnable, j);
                break;
            case 3:
                ((dl2) this.b).scheduleSelf(runnable, j);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j);
                    break;
                }
                break;
            case 5:
                ((b55) this.b).c.invalidate();
                break;
            case 6:
                ((d55) this.b).c.invalidate();
                break;
            case 8:
                View view = ((ye9) this.b).V;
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
                ((zo) this.b).unscheduleSelf(runnable);
                break;
            case 1:
                ((rn0) this.b).unscheduleSelf(runnable);
                break;
            case 2:
                ((zi2) this.b).unscheduleSelf(runnable);
                break;
            case 3:
                ((dl2) this.b).unscheduleSelf(runnable);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
            case 5:
                ((b55) this.b).c.invalidate();
                break;
            case 6:
                ((d55) this.b).c.invalidate();
                break;
            case 8:
                View view = ((ye9) this.b).V;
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
