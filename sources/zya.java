// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bza b;

    public /* synthetic */ zya(bza bzaVar, byte b) {
        this.a = b;
        this.b = bzaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bza bzaVar = this.b;
        switch (b) {
            case 0:
                if (bzaVar.j.isEmpty()) {
                    bzaVar.i = true;
                    bza.n = null;
                    aza azaVar = bzaVar.f;
                    if (azaVar != null) {
                        azaVar.a = false;
                        bzaVar.f = null;
                    }
                    bzaVar.d.removeView(bzaVar.e);
                    if (bzaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) bzaVar.d.getParent()).removeView(bzaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = bzaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
