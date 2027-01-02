// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa2 implements mn {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wa2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mn
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((nb2) obj).B2();
                break;
            case 1:
                Iterator it = ((kb5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                n0a n0aVar = (n0a) obj;
                if (!ek5.b && n0aVar.getParent() != null) {
                    ((View) n0aVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
