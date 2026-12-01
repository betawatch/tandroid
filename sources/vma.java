// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vma implements k0a, rm6 {
    public final /* synthetic */ xma a;

    public /* synthetic */ vma(xma xmaVar) {
        this.a = xmaVar;
    }

    @Override // k0a
    public final boolean F1(int i) {
        return true;
    }

    @Override // k0a
    public final gl6 G0() {
        return null;
    }

    @Override // rm6
    public final boolean a(sm6 sm6Var, boolean z) {
        int intValue = ((Integer) sm6Var.getTag()).intValue();
        xma xmaVar = this.a;
        TLObject E = xmaVar.E(intValue);
        if (!(E instanceof TLRPC.ChannelParticipant)) {
            return false;
        }
        TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
        tL_chatChannelParticipant.channelParticipant = channelParticipant;
        tL_chatChannelParticipant.user_id = a87.B1(channelParticipant.peer);
        tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
        tL_chatChannelParticipant.date = channelParticipant.date;
        return xmaVar.s.G1.g(tL_chatChannelParticipant, true, !z, sm6Var);
    }

    @Override // k0a
    public final gl6 e1() {
        return null;
    }

    @Override // k0a
    public final void o(int i) {
        xma xmaVar = this.a;
        xmaVar.f();
        if (i != 1) {
            return;
        }
        int i2 = xmaVar.r - 1;
        xmaVar.r = i2;
        if (i2 != 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            eoa eoaVar = xmaVar.s;
            zma[] zmaVarArr = eoaVar.n0;
            if (i3 >= zmaVarArr.length) {
                return;
            }
            zma zmaVar = zmaVarArr[i3];
            if (zmaVar.F == 7) {
                if (xmaVar.h == 0) {
                    zmaVar.w.e(false, true);
                } else {
                    eoaVar.i(zmaVar.h, 0, null);
                }
            }
            i3++;
        }
    }

    @Override // k0a
    public final void a2(ArrayList arrayList) {
    }
}
