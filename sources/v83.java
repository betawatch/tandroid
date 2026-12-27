// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v83 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w83 b;

    public /* synthetic */ v83(w83 w83Var, byte b) {
        this.a = b;
        this.b = w83Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        w83 w83Var = this.b;
        switch (b) {
            case 0:
                if (w83Var.c < 1.0f) {
                    w83Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (w83Var.c > 0.0f) {
                    w83Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        w83 w83Var = this.b;
        switch (b) {
            case 0:
                if (w83Var.c < 1.0f) {
                    w83Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (w83Var.c > 0.0f) {
                    w83Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        w83 w83Var = this.b;
        switch (b) {
            case 0:
                if (w83Var.c < 1.0f) {
                    w83Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (w83Var.c > 0.0f) {
                    w83Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
