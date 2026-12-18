// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a7b b;

    public /* synthetic */ y6b(a7b a7bVar, byte b) {
        this.a = b;
        this.b = a7bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a7b a7bVar = this.b;
        switch (b) {
            case 0:
                if (a7bVar.j.isEmpty()) {
                    a7bVar.i = true;
                    a7b.n = null;
                    z6b z6bVar = a7bVar.f;
                    if (z6bVar != null) {
                        z6bVar.a = false;
                        a7bVar.f = null;
                    }
                    a7bVar.d.removeView(a7bVar.e);
                    if (a7bVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) a7bVar.d.getParent()).removeView(a7bVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = a7bVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
