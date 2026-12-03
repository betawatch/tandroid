// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xc2 implements mm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mm
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((md2) obj).r2();
                break;
            case 1:
                Iterator it = ((uc5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                h6a h6aVar = (h6a) obj;
                if (!nm5.b && h6aVar.getParent() != null) {
                    ((View) h6aVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
