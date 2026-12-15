// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class y63 implements Drawable.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z63 b;

    public /* synthetic */ y63(z63 z63Var, byte b) {
        this.a = b;
        this.b = z63Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        z63 z63Var = this.b;
        switch (b) {
            case 0:
                if (z63Var.c < 1.0f) {
                    z63Var.invalidateSelf();
                    break;
                }
                break;
            default:
                if (z63Var.c > 0.0f) {
                    z63Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        z63 z63Var = this.b;
        switch (b) {
            case 0:
                if (z63Var.c < 1.0f) {
                    z63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
            default:
                if (z63Var.c > 0.0f) {
                    z63Var.scheduleSelf(runnable, j);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        z63 z63Var = this.b;
        switch (b) {
            case 0:
                if (z63Var.c < 1.0f) {
                    z63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
            default:
                if (z63Var.c > 0.0f) {
                    z63Var.unscheduleSelf(runnable);
                    break;
                }
                break;
        }
    }
}
