// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ym2 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dn2 b;

    public /* synthetic */ ym2(dn2 dn2Var, byte b) {
        this.a = b;
        this.b = dn2Var;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        dn2 dn2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(zef.l(0, dn2Var.h));
                zef c = zef.c(1, R.drawable.msg_groups_create, md6.M0(2131751862, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(zef.G(2, pm.M(14.0f)));
                ArrayList arrayList2 = dn2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(zef.u(3, md6.M0(2131751892, null)));
                    ArrayList arrayList3 = dn2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        jlb jlbVar = (jlb) obj3;
                        nlb P0 = dn2Var.getMessagesController().P0(jlbVar.id);
                        zef x = zef.x(jlbVar);
                        long j = jlbVar.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (P0 != null) {
                            ArrayList<kpb> arrayList4 = P0.linked_peers;
                            M0 = md6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = md6.M0(2131748415, null);
                        }
                        x.n = M0;
                        arrayList.add(x);
                    }
                    break;
                }
                break;
            default:
                bvb bvbVar = (bvb) obj2;
                if (bvbVar == null) {
                    noh.d(0, dn2Var.b, dn2Var);
                    break;
                } else {
                    d41.b0(dn2Var).f0(bvbVar, false);
                    break;
                }
        }
    }
}
