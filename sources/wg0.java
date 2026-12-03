// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg0 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wg0(Object obj, byte b) {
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
                return ((x22) obj).n0();
            case 2:
                return Boolean.valueOf(((EditTextBoldCursor) obj).x());
            case 3:
                return ((tr5) obj).getCloseIntoObject();
            case 4:
                return Boolean.valueOf(((aw3) obj).x());
            case 5:
                return ((ProfileActivity) obj).getSimpleMenuOverlay();
            case 6:
                return ((ow9) obj).K;
            default:
                return ((q0b) obj).j();
        }
    }
}
