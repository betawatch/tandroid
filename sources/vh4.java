// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vh4 extends oia {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ qa9 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh4(wh4 wh4Var, Context context) {
        super(1, null, context);
        this.m0 = (byte) 0;
        this.n0 = wh4Var;
    }

    @Override // oia
    public final boolean d(a77 a77Var) {
        long playlistTopicId;
        long playlistTopicId2;
        byte b = this.m0;
        qa9 qa9Var = this.n0;
        switch (b) {
            case 0:
                ci4 ci4Var = ((wh4) qa9Var).w;
                if (a77.Q4(a77Var.k) || a77Var.g4()) {
                    boolean V = MediaController.z().V(a77Var);
                    MediaController.z().u0(V ? ci4Var.f : null, false);
                    return V;
                }
                if (!a77Var.I3()) {
                    return false;
                }
                String str = ci4Var.R;
                long j = ci4Var.F;
                long j2 = ci4Var.I;
                vq6 vq6Var = new vq6(str, j, j2, j2, ci4Var.E);
                vq6Var.g = ci4Var.O;
                vq6Var.h = ci4Var.w;
                vq6Var.f = ci4Var.P;
                vq6Var.i = ci4Var.K;
                return MediaController.z().q0(ci4Var.f, a77Var, 0L, true, vq6Var, 0L);
            case 1:
                vla vlaVar = (vla) qa9Var;
                if (a77.Q4(a77Var.k) || a77Var.g4()) {
                    boolean V2 = MediaController.z().V(a77Var);
                    MediaController.z().u0(V2 ? vlaVar.d : null, false);
                    if (a77Var.g4()) {
                        MediaController.z().m0(false);
                    }
                    return V2;
                }
                if (!a77Var.I3()) {
                    return false;
                }
                MediaController z = MediaController.z();
                ArrayList arrayList = vlaVar.d;
                yma ymaVar = vlaVar.w;
                long j3 = ymaVar.f1;
                playlistTopicId = ymaVar.getPlaylistTopicId();
                return z.q0(arrayList, a77Var, j3, true, null, playlistTopicId);
            default:
                lma lmaVar = (lma) qa9Var;
                byte b2 = lmaVar.d;
                yma ymaVar2 = lmaVar.f;
                if (a77.Q4(a77Var.k) || a77Var.g4()) {
                    boolean V3 = MediaController.z().V(a77Var);
                    MediaController.z().u0(V3 ? ymaVar2.w1[b2].a : null, false);
                    return V3;
                }
                if (!a77Var.I3()) {
                    return false;
                }
                MediaController z2 = MediaController.z();
                ArrayList arrayList2 = ymaVar2.w1[b2].a;
                long j4 = ymaVar2.f1;
                playlistTopicId2 = ymaVar2.getPlaylistTopicId();
                return z2.q0(arrayList2, a77Var, j4, true, null, playlistTopicId2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vh4(qa9 qa9Var, Context context, trb trbVar, byte b) {
        super(0, trbVar, context);
        this.m0 = b;
        this.n0 = qa9Var;
    }
}
