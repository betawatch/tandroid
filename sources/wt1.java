// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wt1 extends qn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vt1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wt1(vt1 vt1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = vt1Var;
                super("progress", (byte) 0);
                break;
            case 2:
                this.c = vt1Var;
                super("alpha", (byte) 0);
                break;
            default:
                this.c = vt1Var;
                break;
        }
    }

    @Override // qn
    public final void c(Object obj, float f) {
        byte b = this.b;
        vt1 vt1Var = this.c;
        switch (b) {
            case 0:
                ((w77) obj).e = f;
                View view = vt1Var.c.R.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 1:
                ((w77) obj).g = f;
                View view2 = vt1Var.c.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                ((w77) obj).f = f;
                View view3 = vt1Var.c.R.fragmentView;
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
                return Float.valueOf(((w77) obj).e);
            case 1:
                return Float.valueOf(((w77) obj).g);
            default:
                return Float.valueOf(((w77) obj).f);
        }
    }
}
