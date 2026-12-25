// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xya extends vwa {
    public final /* synthetic */ a1b p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xya(a1b a1bVar, Context context, z6c z6cVar) {
        super(0, z6cVar, context);
        this.p0 = a1bVar;
    }

    @Override // vwa
    public final boolean d(qh7 qh7Var) {
        long playlistTopicId;
        a1b a1bVar = this.p0;
        p0b[] p0bVarArr = a1bVar.i1;
        if (qh7.d5(qh7Var.k) || qh7Var.s4()) {
            boolean Q = MediaController.x().Q(qh7Var);
            MediaController.x().q0(Q ? p0bVarArr[4].a : null, false);
            return Q;
        }
        if (!qh7Var.U3()) {
            return false;
        }
        MediaController x = MediaController.x();
        ArrayList arrayList = p0bVarArr[4].a;
        long j = a1bVar.V0;
        playlistTopicId = a1bVar.getPlaylistTopicId();
        return x.m0(arrayList, qh7Var, j, true, null, playlistTopicId);
    }
}
