// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w83 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x83 b;

    public /* synthetic */ w83(x83 x83Var, byte b) {
        this.a = b;
        this.b = x83Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        x83 x83Var = this.b;
        switch (b) {
            case 0:
                if (x83Var.c < 1.0f) {
                    x83Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (x83Var.c > 0.0f) {
                    x83Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        x83 x83Var = this.b;
        switch (b) {
            case 0:
                if (x83Var.c < 1.0f) {
                    x83Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (x83Var.c > 0.0f) {
                    x83Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        x83 x83Var = this.b;
        switch (b) {
            case 0:
                if (x83Var.c < 1.0f) {
                    x83Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (x83Var.c > 0.0f) {
                    x83Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
