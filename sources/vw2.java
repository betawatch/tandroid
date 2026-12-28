// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class vw2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vw2(Object obj, long j, byte b) {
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
                hx2 hx2Var = (hx2) obj;
                ArrayList arrayList = hx2Var.x;
                if (tL_error == null) {
                    g7d g7dVar = (g7d) tLObject;
                    int i = 0;
                    if (j == 0 || !(g7dVar instanceof i7d)) {
                        hx2Var.getUserConfig().h = g7dVar.saved_count;
                        hx2Var.getUserConfig().u(false);
                        nm.h3(new xw2(hx2Var, g7dVar.users, i, g7dVar.contacts, (byte) 0));
                        break;
                    } else {
                        hx2Var.h = true;
                        if (!arrayList.isEmpty() && hx2Var.r) {
                            hx2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        hx2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        hx2Var.getUserConfig().u(false);
                        nm.h3(new mw2(hx2Var, (byte) 7));
                        if (y21.a) {
                            tg4.b("load contacts don't change");
                            break;
                        }
                    }
                }
                break;
            case 1:
                zf4 zf4Var = (zf4) obj;
                if (tL_error != null) {
                    zf4Var.j(0, false);
                    break;
                } else if (tLObject instanceof Vector) {
                    zf4Var.B0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (zf4Var.p0 == null) {
                            zf4Var.p0 = new HashMap();
                        }
                        for (int i2 = 0; i2 < vector.objects.size(); i2++) {
                            o0c o0cVar = (o0c) vector.objects.get(i2);
                            zf4Var.p0.put(Long.valueOf(o0cVar.offset), o0cVar);
                        }
                    }
                    HashMap hashMap = zf4Var.p0;
                    if (hashMap == null || !hashMap.containsKey(Long.valueOf(j))) {
                        zf4Var.j(0, false);
                        break;
                    } else {
                        for (int i3 = 0; i3 < zf4Var.F0.size(); i3++) {
                            yf4 yf4Var = (yf4) zf4Var.F0.get(i3);
                            if (zf4Var.M != null || zf4Var.Z == yf4Var.e) {
                                zf4Var.F0.remove(i3);
                                if (!zf4Var.n(yf4Var, null)) {
                                    pid pidVar = yf4Var.f;
                                    if (pidVar != null) {
                                        pidVar.disableFree = false;
                                        pidVar.freeResources();
                                        break;
                                    } else {
                                        rid ridVar = yf4Var.g;
                                        if (ridVar != null) {
                                            ridVar.disableFree = false;
                                            ridVar.freeResources();
                                            break;
                                        } else {
                                            mid midVar = yf4Var.h;
                                            if (midVar != null) {
                                                midVar.disableFree = false;
                                                midVar.freeResources();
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
                qj6 qj6Var = (qj6) obj;
                if (tLObject != null) {
                    nm.h3(new ti6((Object) qj6Var, (Object) tLObject, this.b, (byte) 0));
                    break;
                }
                break;
            case 3:
                ek6 ek6Var = (ek6) obj;
                if (tL_error == null) {
                    nm.h3(new ng2((Object) ek6Var, this.b, (Object) tLObject, (byte) 1));
                    break;
                }
                break;
            case 4:
                nm.h3(new ti6(obj, (Object) tLObject, this.b, (byte) 29));
                break;
            case 5:
                y5a y5aVar = (y5a) obj;
                if (j != 0) {
                    y5aVar.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 6:
                vfa vfaVar = (vfa) obj;
                if (tL_error == null) {
                    vfaVar.getMessagesController().f4((ezc) tLObject, false);
                }
                if (j != 0) {
                    vfaVar.getMessagesStorage().v1(j);
                    break;
                }
                break;
            case 7:
                nm.h3(new eoa((deb) obj, this.b, tLObject, (byte) 5));
                break;
            default:
                tte tteVar = (tte) obj;
                tteVar.getClass();
                nm.h3(new eoa(tteVar, this.b, tLObject, (byte) 12));
                break;
        }
    }
}
