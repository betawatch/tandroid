// default package

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7b b;

    public /* synthetic */ v7b(z7b z7bVar, byte b) {
        this.a = b;
        this.b = z7bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        za zaVar;
        wde wdeVar;
        byte b = this.a;
        z7b z7bVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(z7bVar.f, DictationAsr.c0()) && z7bVar.getParentActivity() != null && z7bVar.a != null) {
                    z7bVar.n0(z7bVar.getParentActivity());
                    z7bVar.a.j3.O(true);
                    z7bVar.o0();
                    z7bVar.p0();
                    break;
                } else if (z7bVar.y != DictationAsr.s() && (zaVar = z7bVar.a) != null && (wdeVar = zaVar.j3) != null) {
                    wdeVar.O(true);
                    z7bVar.p0();
                    break;
                } else {
                    z7bVar.r0();
                    break;
                }
                break;
            case 1:
                z7bVar.showDialog(new w19((e) z7bVar, 8, true));
                break;
            default:
                z7bVar.r0();
                break;
        }
    }
}
