// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yh4 extends pha {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ t99 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh4(zh4 zh4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = zh4Var;
    }

    @Override // pha
    public final boolean d(s67 s67Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        t99 t99Var = this.n0;
        switch (b) {
            case 0:
                fi4 fi4Var = ((zh4) t99Var).w;
                if (s67.Q4(s67Var.k) || s67Var.g4()) {
                    boolean V = MediaController.z().V(s67Var);
                    MediaController.z().u0(V ? fi4Var.f : null, false);
                    return V;
                }
                if (!s67Var.I3()) {
                    return false;
                }
                String str = fi4Var.R;
                long j = fi4Var.F;
                long j2 = fi4Var.I;
                mq6 mq6Var = new mq6(str, j, j2, j2, fi4Var.E);
                mq6Var.g = fi4Var.O;
                mq6Var.h = fi4Var.w;
                mq6Var.f = fi4Var.P;
                mq6Var.i = fi4Var.K;
                return MediaController.z().q0(fi4Var.f, s67Var, 0L, true, mq6Var, 0L);
            case 1:
                wka wkaVar = (wka) t99Var;
                if (s67.Q4(s67Var.k) || s67Var.g4()) {
                    boolean V2 = MediaController.z().V(s67Var);
                    MediaController.z().u0(V2 ? wkaVar.d : null, false);
                    if (s67Var.g4()) {
                        MediaController.z().m0(false);
                    }
                    return V2;
                }
                if (!s67Var.I3()) {
                    return false;
                }
                MediaController z = MediaController.z();
                ArrayList arrayList = wkaVar.d;
                zla zlaVar = wkaVar.w;
                long j3 = zlaVar.f1;
                playlistTopicId = zlaVar.getPlaylistTopicId();
                return z.q0(arrayList, s67Var, j3, true, null, playlistTopicId);
            default:
                mla mlaVar = (mla) t99Var;
                byte b2 = mlaVar.d;
                zla zlaVar2 = mlaVar.f;
                if (s67.Q4(s67Var.k) || s67Var.g4()) {
                    boolean V3 = MediaController.z().V(s67Var);
                    MediaController.z().u0(V3 ? zlaVar2.w1[b2].a : null, false);
                    return V3;
                }
                if (!s67Var.I3()) {
                    return false;
                }
                MediaController z2 = MediaController.z();
                ArrayList arrayList2 = zlaVar2.w1[b2].a;
                long j4 = zlaVar2.f1;
                playlistTopicId2 = zlaVar2.getPlaylistTopicId();
                return z2.q0(arrayList2, s67Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yh4(t99 t99Var, Context context, wqb wqbVar, byte b) {
        super(0, wqbVar, context);
        this.m0 = b;
        this.n0 = t99Var;
    }
}
