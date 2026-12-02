// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                Iterator it = ((tc5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                h6a h6aVar = (h6a) obj;
                if (!mm5.b && h6aVar.getParent() != null) {
                    ((View) h6aVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
