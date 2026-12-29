// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc2 implements kn {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // kn
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pd2) obj).B2();
                break;
            case 1:
                Iterator it = ((dg5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                aba abaVar = (aba) obj;
                if (!gp5.b && abaVar.getParent() != null) {
                    ((View) abaVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
