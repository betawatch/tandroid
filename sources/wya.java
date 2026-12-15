// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yya b;

    public /* synthetic */ wya(yya yyaVar, byte b) {
        this.a = b;
        this.b = yyaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yya yyaVar = this.b;
        switch (b) {
            case 0:
                if (yyaVar.j.isEmpty()) {
                    yyaVar.i = true;
                    yya.n = null;
                    xya xyaVar = yyaVar.f;
                    if (xyaVar != null) {
                        xyaVar.a = false;
                        yyaVar.f = null;
                    }
                    yyaVar.d.removeView(yyaVar.e);
                    if (yyaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) yyaVar.d.getParent()).removeView(yyaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = yyaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
