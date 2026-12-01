// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wla extends tja {
    public final /* synthetic */ eoa m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wla(eoa eoaVar, Context context) {
        super(context);
        this.m0 = eoaVar;
    }

    @Override // tja
    public final boolean d(a87 a87Var) {
        long playlistTopicId;
        eoa eoaVar = this.m0;
        tna[] tnaVarArr = eoaVar.w1;
        if (a87.Q4(a87Var.k) || a87Var.g4()) {
            boolean V = MediaController.z().V(a87Var);
            MediaController.z().u0(V ? tnaVarArr[4].a : null, false);
            return V;
        }
        if (!a87Var.I3()) {
            return false;
        }
        MediaController z = MediaController.z();
        ArrayList arrayList = tnaVarArr[4].a;
        long j = eoaVar.f1;
        playlistTopicId = eoaVar.getPlaylistTopicId();
        return z.q0(arrayList, a87Var, j, true, null, playlistTopicId);
    }
}
