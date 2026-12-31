// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class x91 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x91(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        soc socVar;
        byte b = this.a;
        byte b2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                la1 la1Var = (la1) obj;
                if (tLObject != null) {
                    vkd vkdVar = (vkd) tLObject;
                    k3d k3dVar = new k3d();
                    k3dVar.messages = vkdVar.messages;
                    k3dVar.pts = vkdVar.pts;
                    k3dVar.pts_count = vkdVar.pts_count;
                    l8d l8dVar = new l8d();
                    l8dVar.updates.add(k3dVar);
                    la1Var.getMessagesController().d4(l8dVar, false);
                    if (vkdVar.offset != 0) {
                        g8e g8eVar = new g8e();
                        g8eVar.revoke = z;
                        la1Var.getConnectionsManager().sendRequest(g8eVar, new x91(la1Var, z, b2));
                        break;
                    }
                }
                break;
            case 1:
                pm.h3(new kd7(obj, (Object) tLObject, z, (byte) 10));
                break;
            case 2:
                u92 u92Var = (u92) obj;
                if (tLObject instanceof g8d) {
                    u92Var.getMessagesController().d4((g8d) tLObject, false);
                    pm.h3(new yhf(u92Var, z, (byte) 11));
                    break;
                } else {
                    pm.h3(new n92(u92Var, (byte) 4));
                    break;
                }
            case 3:
                pm.h3(new gi(obj, (Object) jxbVar, (Object) tLObject, this.b, (byte) 9));
                break;
            case 4:
                pm.h3(new kd7(obj, (Object) tLObject, z, (byte) 22));
                break;
            case 5:
                pm.h3(new gi(obj, (Object) jxbVar, (Object) tLObject, this.b, (byte) 21));
                break;
            case 6:
                gg7 gg7Var = (gg7) obj;
                if (jxbVar == null) {
                    g8d g8dVar = (g8d) tLObject;
                    if (z) {
                        for (int i = 0; i < g8dVar.updates.size(); i++) {
                            a2d a2dVar = g8dVar.updates.get(i);
                            if ((a2dVar instanceof w4d) && (socVar = ((w4d) a2dVar).poll) != null && !socVar.closed) {
                                gg7Var.I0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    gg7Var.d4(g8dVar, false);
                    break;
                }
                break;
            case 7:
                pm.h3(new jf7(obj, (Object) jxbVar, (Object) tLObject, this.b, (byte) 8));
                break;
            case 8:
                m mVar = (m) obj;
                mVar.getClass();
                pm.h3(new jf7((Object) mVar, (Object) jxbVar, (Object) tLObject, this.b, (byte) 10));
                break;
            case 9:
                pm.h3(new ky7((fc8) obj, jxbVar, tLObject, z));
                break;
            case 10:
                pe8 pe8Var = (pe8) obj;
                if (tLObject != null) {
                    pm.h3(new pv6((Object) pe8Var, (Object) tLObject, z, (byte) 12));
                    break;
                }
                break;
            case 11:
                nef nefVar = (nef) obj;
                nefVar.getClass();
                pm.h3(new jf7((Object) nefVar, (Object) jxbVar, (Object) tLObject, this.b, (byte) 19));
                break;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, jxbVar);
                break;
            default:
                pm.h3(new aef(obj, (Object) tLObject, z, (byte) 6));
                break;
        }
    }
}
