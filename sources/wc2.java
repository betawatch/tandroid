// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc2 implements mm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mm
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ld2) obj).r2();
                break;
            case 1:
                Iterator it = ((cd5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                p7a p7aVar = (p7a) obj;
                if (!um5.b && p7aVar.getParent() != null) {
                    ((View) p7aVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
