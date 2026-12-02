// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class wla extends uja {
    public final /* synthetic */ foa m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wla(foa foaVar, Context context) {
        super(context);
        this.m0 = foaVar;
    }

    @Override // uja
    public final boolean d(z77 z77Var) {
        long playlistTopicId;
        foa foaVar = this.m0;
        una[] unaVarArr = foaVar.w1;
        if (z77.Q4(z77Var.k) || z77Var.g4()) {
            boolean V = MediaController.z().V(z77Var);
            MediaController.z().u0(V ? unaVarArr[4].a : null, false);
            return V;
        }
        if (!z77Var.I3()) {
            return false;
        }
        MediaController z = MediaController.z();
        ArrayList arrayList = unaVarArr[4].a;
        long j = foaVar.f1;
        playlistTopicId = foaVar.getPlaylistTopicId();
        return z.q0(arrayList, z77Var, j, true, null, playlistTopicId);
    }
}
