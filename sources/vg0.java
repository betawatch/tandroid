// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg0 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vg0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // iic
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
                return ((sr5) obj).getCloseIntoObject();
            case 4:
                return Boolean.valueOf(((zv3) obj).x());
            case 5:
                return ((ProfileActivity) obj).getSimpleMenuOverlay();
            case 6:
                return ((ow9) obj).K;
            default:
                return ((q0b) obj).j();
        }
    }
}
