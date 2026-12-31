// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wra implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ asa b;

    public /* synthetic */ wra(asa asaVar, byte b) {
        this.a = b;
        this.b = asaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        za zaVar;
        kgf kgfVar;
        byte b = this.a;
        asa asaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(asaVar.f, DictationAsr.c0()) && asaVar.getParentActivity() != null && asaVar.a != null) {
                    asaVar.m0(asaVar.getParentActivity());
                    asaVar.a.j3.O(true);
                    asaVar.n0();
                    asaVar.o0();
                    break;
                } else if (asaVar.y != DictationAsr.s() && (zaVar = asaVar.a) != null && (kgfVar = zaVar.j3) != null) {
                    kgfVar.O(true);
                    asaVar.o0();
                    break;
                } else {
                    asaVar.q0();
                    break;
                }
                break;
            case 1:
                asaVar.showDialog(new gq8((e) asaVar, 8, true));
                break;
            default:
                asaVar.q0();
                break;
        }
    }
}
