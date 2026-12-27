// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a7b b;

    public /* synthetic */ w6b(a7b a7bVar, byte b) {
        this.a = b;
        this.b = a7bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        za zaVar;
        kce kceVar;
        byte b = this.a;
        a7b a7bVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(a7bVar.f, DictationAsr.c0()) && a7bVar.getParentActivity() != null && a7bVar.a != null) {
                    a7bVar.n0(a7bVar.getParentActivity());
                    a7bVar.a.j3.O(true);
                    a7bVar.o0();
                    a7bVar.p0();
                    break;
                } else if (a7bVar.y != DictationAsr.s() && (zaVar = a7bVar.a) != null && (kceVar = zaVar.j3) != null) {
                    kceVar.O(true);
                    a7bVar.p0();
                    break;
                } else {
                    a7bVar.r0();
                    break;
                }
                break;
            case 1:
                a7bVar.showDialog(new w09((e) a7bVar, 8, true));
                break;
            default:
                a7bVar.r0();
                break;
        }
    }
}
