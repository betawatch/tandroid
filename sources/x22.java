// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x22 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x22(b3b b3bVar, boolean z, int i, List list) {
        this.a = (byte) 2;
        this.d = b3bVar;
        this.b = z;
        this.c = i;
        this.e = list;
    }

    @Override // xjf
    public final void a(Object obj) {
        l5 accountInstance;
        byte b = this.a;
        boolean z = this.b;
        int i = this.c;
        final byte b2 = 0;
        char c = 1;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((l32) obj3).i0.i((ArrayList) obj2, this.b, this.c, ((Long) obj).longValue());
                break;
            case 1:
                ghb ghbVar = (ghb) obj2;
                Long l = (Long) obj;
                f98 f98Var = ((h88) obj3).a;
                w8d w8dVar = f98Var.H2.getAdapter().A0;
                long j = w8dVar != null ? w8dVar.id : 0L;
                HashMap hashMap = new HashMap();
                hashMap.put("id", ghbVar.id);
                hashMap.put("query_id", String.valueOf(ghbVar.query_id));
                hashMap.put("bot", String.valueOf(j));
                w8d w8dVar2 = f98Var.H2.getAdapter().A0;
                hashMap.put("bot_name", w8dVar2 != null ? w8dVar2.username : "");
                e eVar = f98Var.n0.f;
                accountInstance = f98Var.getAccountInstance();
                long j2 = j;
                u6a.R(this.c, f98Var.f1, 0L, l.longValue(), accountInstance, null, null, null, null, ghbVar, f98Var.s1.a, hashMap, eVar, this.b);
                f98Var.F1.setFieldText("");
                f98Var.U(l.longValue() <= 0);
                ut6.e0(f98Var.g2).x0(j2, false);
                break;
            case 2:
                b3b b3bVar = (b3b) obj3;
                List list = (List) obj2;
                d3b d3bVar = b3bVar.q;
                TLObject g2 = rd7.w1(b3bVar.c).g2(b3bVar.D);
                b3bVar.G = false;
                if (g2 == null) {
                    b3bVar.J = 0;
                    b3bVar.H = "";
                    pm.r(d3bVar);
                    pm.h3(d3bVar);
                    break;
                } else {
                    b3bVar.q(i, list, z);
                    break;
                }
            default:
                final rff rffVar = (rff) obj2;
                final j71 j71Var = new j71((boolean[]) obj3, i, (Runnable) obj, (byte) 8);
                if (!z) {
                    sff sffVar = rffVar.i;
                    if (!rffVar.a) {
                        wxd wxdVar = new wxd();
                        wxdVar.hash = rffVar.b;
                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(sffVar.a);
                        final char c2 = c == true ? 1 : 0;
                        connectionsManager.sendRequest(wxdVar, new RequestDelegate() { // from class: pff
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, bvb bvbVar) {
                                switch (c2) {
                                    case 0:
                                        rff rffVar2 = rffVar;
                                        rffVar2.getClass();
                                        pm.h3(new qff(rffVar2, tLObject, j71Var, bvbVar));
                                        break;
                                    case 1:
                                        rff rffVar3 = rffVar;
                                        rffVar3.getClass();
                                        pm.h3(new qff(rffVar3, j71Var, tLObject, bvbVar, (byte) 2));
                                        break;
                                    default:
                                        rff rffVar4 = rffVar;
                                        rffVar4.getClass();
                                        pm.h3(new qff(rffVar4, j71Var, tLObject, bvbVar, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        hzd hzdVar = new hzd();
                        hzdVar.deleted = true;
                        hzdVar.bot = rd7.w1(sffVar.a).s1(rffVar.c);
                        hzdVar.recipients = new cyb();
                        ConnectionsManager.getInstance(sffVar.a).sendRequest(hzdVar, new RequestDelegate() { // from class: pff
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, bvb bvbVar) {
                                switch (b2) {
                                    case 0:
                                        rff rffVar2 = rffVar;
                                        rffVar2.getClass();
                                        pm.h3(new qff(rffVar2, tLObject, j71Var, bvbVar));
                                        break;
                                    case 1:
                                        rff rffVar3 = rffVar;
                                        rffVar3.getClass();
                                        pm.h3(new qff(rffVar3, j71Var, tLObject, bvbVar, (byte) 2));
                                        break;
                                    default:
                                        rff rffVar4 = rffVar;
                                        rffVar4.getClass();
                                        pm.h3(new qff(rffVar4, j71Var, tLObject, bvbVar, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    sff sffVar2 = rffVar.i;
                    if (!rffVar.a) {
                        tvd tvdVar = new tvd();
                        tvdVar.hash = rffVar.b;
                        tvdVar.confirmed = true;
                        final byte b3 = 2;
                        ConnectionsManager.getInstance(sffVar2.a).sendRequest(tvdVar, new RequestDelegate() { // from class: pff
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, bvb bvbVar) {
                                switch (b3) {
                                    case 0:
                                        rff rffVar2 = rffVar;
                                        rffVar2.getClass();
                                        pm.h3(new qff(rffVar2, tLObject, j71Var, bvbVar));
                                        break;
                                    case 1:
                                        rff rffVar3 = rffVar;
                                        rffVar3.getClass();
                                        pm.h3(new qff(rffVar3, j71Var, tLObject, bvbVar, (byte) 2));
                                        break;
                                    default:
                                        rff rffVar4 = rffVar;
                                        rffVar4.getClass();
                                        pm.h3(new qff(rffVar4, j71Var, tLObject, bvbVar, (byte) 0));
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        xvd xvdVar = new xvd();
                        xvdVar.bot_id = rd7.w1(sffVar2.a).s1(rffVar.c);
                        ConnectionsManager.getInstance(sffVar2.a).sendRequestTyped(xvdVar, new pa7(rffVar, j71Var, (byte) 20));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ x22(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }

    public /* synthetic */ x22(boolean[] zArr, int i, boolean z, rff rffVar) {
        this.a = (byte) 3;
        this.d = zArr;
        this.c = i;
        this.b = z;
        this.e = rffVar;
    }
}
