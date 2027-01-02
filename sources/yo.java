// default package

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                ((in0) this.b).invalidateSelf();
                break;
            case 2:
                ((rg2) this.b).invalidateSelf();
                break;
            case 3:
                ((ui2) this.b).invalidateSelf();
                break;
            case 4:
                break;
            case 5:
                ((l05) this.b).c.invalidate();
                break;
            case 6:
                ((n05) this.b).c.invalidate();
                break;
            case 7:
                pl1 pl1Var = ((bu8) this.b).g;
                if (pl1Var != null) {
                    pl1Var.invalidate();
                    break;
                }
                break;
            case 8:
                y59 y59Var = (y59) this.b;
                View view = y59Var.V;
                if (view != null) {
                    view.invalidate();
                    if (y59Var.Q && view.getParent() != null && (view.getParent().getParent() instanceof View)) {
                        ((View) view.getParent().getParent()).invalidate();
                        break;
                    }
                }
                break;
            case 9:
                ((zf9) this.b).b.invalidate();
                break;
            case 10:
                ((ty9) this.b).b.run();
                break;
            case 11:
                ((qsa) this.b).h.invalidate();
                break;
            case 12:
                ((View) this.b).invalidate();
                break;
            default:
                ((k9f) this.b).invalidateSelf();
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
                ((in0) this.b).scheduleSelf(runnable, j);
                break;
            case 2:
                ((rg2) this.b).scheduleSelf(runnable, j);
                break;
            case 3:
                ((ui2) this.b).scheduleSelf(runnable, j);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j);
                    break;
                }
                break;
            case 5:
                ((l05) this.b).c.invalidate();
                break;
            case 6:
                ((n05) this.b).c.invalidate();
                break;
            case 8:
                View view = ((y59) this.b).V;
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
                ((in0) this.b).unscheduleSelf(runnable);
                break;
            case 2:
                ((rg2) this.b).unscheduleSelf(runnable);
                break;
            case 3:
                ((ui2) this.b).unscheduleSelf(runnable);
                break;
            case 4:
                Drawable.Callback callback = (Drawable.Callback) this.b;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
            case 5:
                ((l05) this.b).c.invalidate();
                break;
            case 6:
                ((n05) this.b).c.invalidate();
                break;
            case 8:
                View view = ((y59) this.b).V;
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
