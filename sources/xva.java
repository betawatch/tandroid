// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bwa b;

    public /* synthetic */ xva(bwa bwaVar, byte b) {
        this.a = b;
        this.b = bwaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wa waVar;
        ahc ahcVar;
        byte b = this.a;
        bwa bwaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(bwaVar.n, DictationAsr.P()) && bwaVar.getParentActivity() != null && bwaVar.a != null) {
                    bwaVar.e0(bwaVar.getParentActivity());
                    bwaVar.a.g3.O(true);
                    bwaVar.f0();
                    bwaVar.g0();
                    break;
                } else if (bwaVar.x != DictationAsr.m() && (waVar = bwaVar.a) != null && (ahcVar = waVar.g3) != null) {
                    ahcVar.O(true);
                    bwaVar.g0();
                    break;
                } else {
                    bwaVar.i0();
                    break;
                }
                break;
            case 1:
                bwaVar.showDialog(new mr8((e) bwaVar, 8, true));
                break;
            default:
                bwaVar.i0();
                break;
        }
    }
}
