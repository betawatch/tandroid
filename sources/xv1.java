// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xv1 extends rp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ wv1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv1(wv1 wv1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = wv1Var;
                super("progress", (byte) 0);
                break;
            case 2:
                this.c = wv1Var;
                super("alpha", (byte) 0);
                break;
            default:
                this.c = wv1Var;
                break;
        }
    }

    @Override // rp
    public final void c(Object obj, float f) {
        byte b = this.b;
        wv1 wv1Var = this.c;
        switch (b) {
            case 0:
                ((dh7) obj).e = f;
                View view = wv1Var.c.U.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((dh7) obj).g = f;
                View view2 = wv1Var.c.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((dh7) obj).f = f;
                View view3 = wv1Var.c.U.fragmentView;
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
                return Float.valueOf(((dh7) obj).e);
            case 1:
                return Float.valueOf(((dh7) obj).g);
            default:
                return Float.valueOf(((dh7) obj).f);
        }
    }
}
