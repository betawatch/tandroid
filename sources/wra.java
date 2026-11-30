// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wra implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yra b;

    public /* synthetic */ wra(yra yraVar, byte b) {
        this.a = b;
        this.b = yraVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yra yraVar = this.b;
        switch (b) {
            case 0:
                if (yraVar.j.isEmpty()) {
                    yraVar.i = true;
                    yra.n = null;
                    xra xraVar = yraVar.f;
                    if (xraVar != null) {
                        xraVar.a = false;
                        yraVar.f = null;
                    }
                    yraVar.d.removeView(yraVar.e);
                    if (yraVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) yraVar.d.getParent()).removeView(yraVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = yraVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
