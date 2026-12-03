// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg0 implements hic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vg0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hic
    public final Object run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((e) obj).getSimpleMenuOverlay();
            case 1:
                return ((w22) obj).n0();
            case 2:
                return Boolean.valueOf(((EditTextBoldCursor) obj).x());
            case 3:
                return ((rr5) obj).getCloseIntoObject();
            case 4:
                return Boolean.valueOf(((zv3) obj).x());
            case 5:
                return ((ProfileActivity) obj).getSimpleMenuOverlay();
            case 6:
                return ((nw9) obj).K;
            default:
                return ((p0b) obj).j();
        }
    }
}
