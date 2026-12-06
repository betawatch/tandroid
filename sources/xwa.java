// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zwa b;

    public /* synthetic */ xwa(zwa zwaVar, byte b) {
        this.a = b;
        this.b = zwaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zwa zwaVar = this.b;
        switch (b) {
            case 0:
                if (zwaVar.j.isEmpty()) {
                    zwaVar.i = true;
                    zwa.n = null;
                    ywa ywaVar = zwaVar.f;
                    if (ywaVar != null) {
                        ywaVar.a = false;
                        zwaVar.f = null;
                    }
                    zwaVar.d.removeView(zwaVar.e);
                    if (zwaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) zwaVar.d.getParent()).removeView(zwaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = zwaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
