// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zwa b;

    public /* synthetic */ vwa(zwa zwaVar, byte b) {
        this.a = b;
        this.b = zwaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ya yaVar;
        rhc rhcVar;
        byte b = this.a;
        zwa zwaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(zwaVar.n, DictationAsr.P()) && zwaVar.getParentActivity() != null && zwaVar.a != null) {
                    zwaVar.f0(zwaVar.getParentActivity());
                    zwaVar.a.h3.O(true);
                    zwaVar.g0();
                    zwaVar.h0();
                    break;
                } else if (zwaVar.x != DictationAsr.m() && (yaVar = zwaVar.a) != null && (rhcVar = yaVar.h3) != null) {
                    rhcVar.O(true);
                    zwaVar.h0();
                    break;
                } else {
                    zwaVar.j0();
                    break;
                }
                break;
            case 1:
                zwaVar.showDialog(new os8((e) zwaVar, 8, true));
                break;
            default:
                zwaVar.j0();
                break;
        }
    }
}
