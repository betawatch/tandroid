// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa5 implements te, lx5 {
    public final /* synthetic */ wq1 a;

    public /* synthetic */ wa5(wq1 wq1Var) {
        this.a = wq1Var;
    }

    @Override // lx5
    public final void a(r2c r2cVar, boolean z, boolean z2, boolean z3) {
        vb5 vb5Var = (vb5) this.a.c;
        jc2 jc2Var = vb5Var.S2;
        l5 l5Var = vb5Var.m1;
        if (jc2Var != null) {
            boolean z4 = r2cVar instanceof b3c;
            TLObject b2 = z4 ? rd7.w1(l5Var.a).b2(Long.valueOf(r2cVar.user_id)) : r2cVar instanceof x2c ? rd7.w1(l5Var.a).O0(Long.valueOf(r2cVar.chat_id)) : rd7.w1(l5Var.a).O0(Long.valueOf(r2cVar.channel_id));
            if (!vb5Var.S2.k()) {
                if (VoIPService.getSharedInstance() == null || !z) {
                    return;
                }
                VoIPService.getSharedInstance().setGroupCallPeer(r2cVar);
                vb5Var.u2 = b2;
                return;
            }
            vb5Var.Y0().k(0L, 37, b2, vb5Var.R2, null, null);
            if (r2cVar instanceof t2c) {
                qmc qmcVar = new qmc();
                vb5Var.t2 = qmcVar;
                qmcVar.channel_id = r2cVar.channel_id;
            } else if (z4) {
                umc umcVar = new umc();
                vb5Var.t2 = umcVar;
                umcVar.user_id = r2cVar.user_id;
            } else if (r2cVar instanceof x2c) {
                smc smcVar = new smc();
                vb5Var.t2 = smcVar;
                smcVar.chat_id = r2cVar.chat_id;
            }
            vb5Var.Q2 = r2cVar;
            nlb P0 = rd7.w1(l5Var.a).P0(vb5Var.V0());
            if (P0 != null) {
                P0.groupcall_default_join_as = vb5Var.t2;
                boolean z5 = P0 instanceof rmb;
                int i = P0.flags;
                if (z5) {
                    P0.flags = i | 32768;
                } else {
                    P0.flags = i | 67108864;
                }
            }
            vke vkeVar = new vke();
            vkeVar.peer = rd7.o1(vb5Var.R2);
            vkeVar.join_as = r2cVar;
            ConnectionsManager.getInstance(l5Var.a).sendRequest(vkeVar, new gf1((byte) 2));
            vb5Var.A1();
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        wq1 wq1Var = this.a;
        vb5 vb5Var = (vb5) wq1Var.c;
        jc2 jc2Var = vb5Var.S2;
        l5 l5Var = vb5Var.m1;
        if (jc2Var.k()) {
            int i2 = l5Var.a;
            int i3 = l5Var.a;
            nlb P0 = rd7.w1(i2).P0(vb5Var.V0());
            if (P0 != null) {
                P0.flags &= -2097153;
                P0.call = null;
                jq7.f(i3).k(jq7.x2, Long.valueOf(vb5Var.V0()), Long.valueOf(vb5Var.S2.b.id), Boolean.FALSE);
            }
            ake akeVar = new ake();
            jc2 jc2Var2 = vb5Var.S2;
            akeVar.call = jc2Var2.h(jc2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(akeVar, new jg(wq1Var, (byte) 29));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        vb5Var.dismiss();
        jq7.e().k(jq7.w2, new Object[0]);
    }
}
