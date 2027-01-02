// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wfa extends z79 {
    public final Context c;
    public nlb d;
    public ArrayList e;
    public final /* synthetic */ yga f;

    public wfa(yga ygaVar, Context context) {
        this.f = ygaVar;
        this.c = context;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return true;
    }

    @Override // d89
    public final int b() {
        nlb nlbVar = this.d;
        if (nlbVar != null && nlbVar.participants.participants.isEmpty()) {
            return 1;
        }
        nlb nlbVar2 = this.d;
        if (nlbVar2 != null) {
            return nlbVar2.participants.participants.size();
        }
        return 0;
    }

    @Override // d89
    public final int d(int i) {
        nlb nlbVar = this.d;
        return (nlbVar == null || !nlbVar.participants.participants.isEmpty()) ? 21 : 20;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        yga ygaVar = this.f;
        e eVar = ygaVar.k1;
        View view = z89Var.a;
        if (view instanceof vhf) {
            vhf vhfVar = (vhf) view;
            boolean isEmpty = this.e.isEmpty();
            nlb nlbVar = this.d;
            qnb qnbVar = !isEmpty ? nlbVar.participants.participants.get(((Integer) this.e.get(i)).intValue()) : nlbVar.participants.participants.get(i);
            if (qnbVar != null) {
                if (qnbVar instanceof TLRPC.TL_chatChannelParticipant) {
                    TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) qnbVar).channelParticipant;
                    String str2 = channelParticipant.rank;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = md6.M0(2131752356, "ChannelCreator");
                        }
                        z5 = true;
                        z6 = true;
                        z4 = false;
                    } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = md6.M0(2131752457, "ChannelAdmin");
                        }
                        z4 = channelParticipant.promoted_by == eVar.getUserConfig().e();
                        z5 = true;
                        z6 = false;
                    } else {
                        z4 = false;
                        z5 = false;
                        z6 = false;
                    }
                    boolean z7 = z6;
                    z3 = z4;
                    z = z5;
                    z2 = z7;
                    str = str2;
                } else {
                    String str3 = qnbVar.rank;
                    if (qnbVar instanceof unb) {
                        if (TextUtils.isEmpty(str3)) {
                            str3 = md6.M0(2131752356, "ChannelCreator");
                        }
                        str = str3;
                        z = true;
                        z2 = true;
                        z3 = false;
                    } else if (qnbVar instanceof snb) {
                        if (TextUtils.isEmpty(str3)) {
                            str3 = md6.M0(2131752457, "ChannelAdmin");
                        }
                        z3 = qnbVar.inviter_id == eVar.getUserConfig().e();
                        str = str3;
                        z = true;
                        z2 = false;
                    } else {
                        str = str3;
                        z = false;
                        z2 = false;
                        z3 = false;
                    }
                }
                w8d b2 = eVar.getMessagesController().b2(Long.valueOf(qnbVar.user_id));
                vhfVar.a(str, z, z2, hif.D(b2) && lc2.h(eVar.getMessagesController().O0(Long.valueOf(-ygaVar.c1))), new gu5(this, b2, str, z, z2, z3, (byte) 2));
                vhfVar.e(b2, null, null, i != this.d.participants.participants.size() - 1);
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        yga ygaVar = this.f;
        if (i == 20) {
            pj G = yga.G(7, ygaVar.c1, ygaVar.u1, this.c);
            G.setLayoutParams(new l89(-1, -1));
            return new k79(G);
        }
        vhf vhfVar = new vhf(9, 0, ygaVar.u1, this.c, true, false);
        vhfVar.setLayoutParams(new l89(-1, -2));
        return new k79(vhfVar);
    }
}
