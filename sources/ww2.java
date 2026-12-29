// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ww2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ww2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                jx2 jx2Var = (jx2) obj;
                ArrayList arrayList = jx2Var.x;
                if (tL_error == null) {
                    aad aadVar = (aad) tLObject;
                    int i = 0;
                    if (j == 0 || !(aadVar instanceof cad)) {
                        jx2Var.getUserConfig().h = aadVar.saved_count;
                        jx2Var.getUserConfig().u(false);
                        nm.h3(new yw2(jx2Var, aadVar.users, i, aadVar.contacts, (byte) 0));
                        break;
                    } else {
                        jx2Var.h = true;
                        if (!arrayList.isEmpty() && jx2Var.r) {
                            jx2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        jx2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        jx2Var.getUserConfig().u(false);
                        nm.h3(new nw2(jx2Var, (byte) 7));
                        if (z21.a) {
                            ug4.b("load contacts don't change");
                            break;
                        }
                    }
                }
                break;
            case 1:
                ag4 ag4Var = (ag4) obj;
                if (tL_error != null) {
                    ag4Var.j(0, false);
                    break;
                } else if (tLObject instanceof Vector) {
                    ag4Var.B0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (ag4Var.p0 == null) {
                            ag4Var.p0 = new HashMap();
                        }
                        for (int i2 = 0; i2 < vector.objects.size(); i2++) {
                            f3c f3cVar = (f3c) vector.objects.get(i2);
                            ag4Var.p0.put(Long.valueOf(f3cVar.offset), f3cVar);
                        }
                    }
                    HashMap hashMap = ag4Var.p0;
                    if (hashMap == null || !hashMap.containsKey(Long.valueOf(j))) {
                        ag4Var.j(0, false);
                        break;
                    } else {
                        for (int i3 = 0; i3 < ag4Var.F0.size(); i3++) {
                            zf4 zf4Var = (zf4) ag4Var.F0.get(i3);
                            if (ag4Var.M != null || ag4Var.Z == zf4Var.e) {
                                ag4Var.F0.remove(i3);
                                if (!ag4Var.n(zf4Var, null)) {
                                    jld jldVar = zf4Var.f;
                                    if (jldVar != null) {
                                        jldVar.disableFree = false;
                                        jldVar.freeResources();
                                        break;
                                    } else {
                                        lld lldVar = zf4Var.g;
                                        if (lldVar != null) {
                                            lldVar.disableFree = false;
                                            lldVar.freeResources();
                                            break;
                                        } else {
                                            gld gldVar = zf4Var.h;
                                            if (gldVar != null) {
                                                gldVar.disableFree = false;
                                                gldVar.freeResources();
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 2:
                lk6 lk6Var = (lk6) obj;
                if (tLObject != null) {
                    nm.h3(new oj6((Object) lk6Var, (Object) tLObject, this.b, (byte) 0));
                    break;
                }
                break;
            case 3:
                zk6 zk6Var = (zk6) obj;
                if (tL_error == null) {
                    nm.h3(new og2((Object) zk6Var, this.b, (Object) tLObject, (byte) 1));
                    break;
                }
                break;
            case 4:
                nm.h3(new oj6(obj, this.b, (Object) tLObject, (byte) 26));
                break;
            case 5:
                nm.h3(new l3a(obj, (Object) tLObject, this.b, (byte) 0));
                break;
            case 6:
                t7a t7aVar = (t7a) obj;
                if (j != 0) {
                    t7aVar.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 7:
                oha ohaVar = (oha) obj;
                if (tL_error == null) {
                    ohaVar.getMessagesController().d4((y1d) tLObject, false);
                }
                if (j != 0) {
                    ohaVar.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 8:
                nm.h3(new l3a(obj, this.b, (Object) tLObject, (byte) 6));
                break;
            default:
                wwe wweVar = (wwe) obj;
                wweVar.getClass();
                nm.h3(new l3a((Object) wweVar, this.b, (Object) tLObject, (byte) 13));
                break;
        }
    }
}
