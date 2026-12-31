// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vj1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        kxb kxbVar;
        int i = 0;
        switch (this.a) {
            case 0:
                pm.h3(new sd7(this.c, (Object) jxbVar, (Object) tLObject, this.d, this.b, (byte) 6));
                break;
            case 1:
                pm.h3(new gi(this.c, this.b, (Object) tLObject, this.d, (byte) 12));
                break;
            case 2:
                pm.h3(new sd7(this.c, (Object) jxbVar, (Object) tLObject, this.d, this.b, (byte) 8));
                break;
            case 3:
                pm.h3(new gi(this.c, (Object) tLObject, this.d, this.b, (byte) 16));
                break;
            case 4:
                pm.h3(new gi(this.c, (Object) tLObject, this.d, this.b, (byte) 19));
                break;
            case 5:
                zn6 zn6Var = (zn6) this.c;
                kxb kxbVar2 = (kxb) this.d;
                boolean z = this.b;
                if (jxbVar == null) {
                    umd umdVar = (umd) tLObject;
                    if (umdVar.invites.size() > 0 && kxbVar2 != null) {
                        while (i < umdVar.invites.size()) {
                            if (umdVar.invites.get(i).link.equals(kxbVar2.link)) {
                                kxbVar = umdVar.invites.remove(i);
                                pm.h3(new tn6(zn6Var, kxbVar, jxbVar, tLObject, z, (byte) 0));
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                kxbVar = null;
                pm.h3(new tn6(zn6Var, kxbVar, jxbVar, tLObject, z, (byte) 0));
            case 6:
                pm.h3(new gi((cw6) this.c, jxbVar, tLObject, (String) this.d, this.b));
                break;
            case 7:
                pm.h3(new gi(this.c, (Object) tLObject, this.d, this.b, (byte) 26));
                break;
            case 8:
                gg7 gg7Var = (gg7) this.c;
                boolean z2 = this.b;
                c5e c5eVar = (c5e) this.d;
                gg7Var.getClass();
                pm.h3(new gi((Object) gg7Var, (Object) tLObject, z2, (Object) c5eVar, (byte) 28));
                break;
            case 9:
                pm.h3(new pv6(this.c, this.b, this.d, (byte) 2));
                break;
            case 10:
                pm.h3(new jf7(this.c, this.d, (Object) tLObject, this.b, (byte) 0));
                break;
            case 11:
                pm.h3(new jf7(this.c, this.d, (Object) tLObject, this.b, (byte) 2));
                break;
            case 12:
                sca scaVar = (sca) this.c;
                bn1 bn1Var = (bn1) this.d;
                boolean z3 = this.b;
                scaVar.getClass();
                pm.h3(new jf7((Object) scaVar, tLObject, (Object) bn1Var, z3, (byte) 4));
                break;
            case 13:
                pm.h3(new sd7(this.c, (Object) jxbVar, this.b, (Object) tLObject, this.d, (byte) 16));
                break;
            case 14:
                sz9 sz9Var = (sz9) this.c;
                String str = (String) this.d;
                boolean z4 = this.b;
                bm6 bm6Var = sz9Var.h;
                ArrayList arrayList = sz9Var.g;
                int i2 = sz9Var.m;
                if (jxbVar == null) {
                    ihd ihdVar = (ihd) tLObject;
                    sz9Var.n = str.toLowerCase();
                    gg7.w1(i2).o4(ihdVar.users, false);
                    gg7.w1(i2).h4(ihdVar.chats, false);
                    arrayList.clear();
                    bm6Var.b();
                    arrayList.addAll(ihdVar.participants);
                    long e = zhf.h(i2).e();
                    int size = ihdVar.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = ihdVar.participants.get(i);
                        long G1 = z77.G1(channelParticipant.peer);
                        if (z4 || G1 != e) {
                            bm6Var.k(G1, channelParticipant);
                        } else {
                            arrayList.remove(channelParticipant);
                        }
                        i++;
                    }
                    break;
                }
                break;
            case 15:
                Utilities.d.b(new sd7((hoa) this.c, this.b, tLObject, jxbVar, (coa) this.d));
                break;
            default:
                pm.h3(new jf7((a7b) this.c, tLObject, this.b, (bf) this.d));
                break;
        }
    }

    public /* synthetic */ vj1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
