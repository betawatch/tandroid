// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc2 implements lm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lm
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ld2) obj).r2();
                break;
            case 1:
                Iterator it = ((sc5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                g6a g6aVar = (g6a) obj;
                if (!lm5.b && g6aVar.getParent() != null) {
                    ((View) g6aVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
