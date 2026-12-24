// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x8b b;

    public /* synthetic */ v8b(x8b x8bVar, byte b) {
        this.a = b;
        this.b = x8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x8b x8bVar = this.b;
        switch (b) {
            case 0:
                if (x8bVar.j.isEmpty()) {
                    x8bVar.i = true;
                    x8b.n = null;
                    w8b w8bVar = x8bVar.f;
                    if (w8bVar != null) {
                        w8bVar.a = false;
                        x8bVar.f = null;
                    }
                    x8bVar.d.removeView(x8bVar.e);
                    if (x8bVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) x8bVar.d.getParent()).removeView(x8bVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = x8bVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
