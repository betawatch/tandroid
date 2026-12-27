// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yv1 extends rp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ xv1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv1(xv1 xv1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = xv1Var;
                super("progress", (byte) 0);
                break;
            case 2:
                this.c = xv1Var;
                super("alpha", (byte) 0);
                break;
            default:
                this.c = xv1Var;
                break;
        }
    }

    @Override // rp
    public final void c(Object obj, float f) {
        byte b = this.b;
        xv1 xv1Var = this.c;
        switch (b) {
            case 0:
                ((rh7) obj).e = f;
                View view = xv1Var.c.U.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((rh7) obj).g = f;
                View view2 = xv1Var.c.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((rh7) obj).f = f;
                View view3 = xv1Var.c.U.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((rh7) obj).e);
            case 1:
                return Float.valueOf(((rh7) obj).g);
            default:
                return Float.valueOf(((rh7) obj).f);
        }
    }
}
