// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xc2 implements kn {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // kn
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((od2) obj).z2();
                break;
            case 1:
                Iterator it = ((bg5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                f9a f9aVar = (f9a) obj;
                if (!ep5.b && f9aVar.getParent() != null) {
                    ((View) f9aVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
