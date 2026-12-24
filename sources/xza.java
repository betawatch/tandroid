// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xza extends wxa {
    public final /* synthetic */ a2b p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xza(a2b a2bVar, Context context, h8c h8cVar) {
        super(0, h8cVar, context);
        this.p0 = a2bVar;
    }

    @Override // wxa
    public final boolean d(fi7 fi7Var) {
        long playlistTopicId;
        a2b a2bVar = this.p0;
        p1b[] p1bVarArr = a2bVar.i1;
        if (fi7.d5(fi7Var.k) || fi7Var.s4()) {
            boolean Q = MediaController.x().Q(fi7Var);
            MediaController.x().q0(Q ? p1bVarArr[4].a : null, false);
            return Q;
        }
        if (!fi7Var.U3()) {
            return false;
        }
        MediaController x = MediaController.x();
        ArrayList arrayList = p1bVarArr[4].a;
        long j = a2bVar.V0;
        playlistTopicId = a2bVar.getPlaylistTopicId();
        return x.m0(arrayList, fi7Var, j, true, null, playlistTopicId);
    }
}
