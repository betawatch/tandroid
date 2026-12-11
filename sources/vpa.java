// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vpa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wpa b;
    public final /* synthetic */ String c;

    public /* synthetic */ vpa(wpa wpaVar, String str, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                wpa wpaVar = this.b;
                String str = this.c;
                wpaVar.getClass();
                am.f3(new vpa(wpaVar, str, b));
                break;
            default:
                wpa wpaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                wpaVar2.f = null;
                if (!ve2.T(wpaVar2.n) && wpaVar2.s.g1 != null) {
                    arrayList = new ArrayList(wpaVar2.s.g1.participants.participants);
                }
                wpaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new ep9((Object) wpaVar2, str2, (Object) arrayList, (byte) 24));
                } else {
                    wpaVar2.r = 1;
                }
                wpaVar2.e.g(str2, false, false, true, false, ve2.T(wpaVar2.n) ? wpaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}
