// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wjd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zjd b;
    public final /* synthetic */ yjd c;

    public /* synthetic */ wjd(zjd zjdVar, yjd yjdVar, byte b) {
        this.a = b;
        this.b = zjdVar;
        this.c = yjdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yjd yjdVar = this.c;
        zjd zjdVar = this.b;
        switch (b) {
            case 0:
                if (((yjd) zjdVar.c) == yjdVar) {
                    zjdVar.d = null;
                    zjdVar.j(yjdVar);
                    break;
                }
                break;
            case 1:
                if (((yjd) zjdVar.c) == yjdVar) {
                    wjd wjdVar = (wjd) zjdVar.d;
                    if (wjdVar != null) {
                        cm.r(wjdVar);
                        zjdVar.d = null;
                    }
                    int i = yjdVar.d;
                    if (i != 0) {
                        wjd wjdVar2 = new wjd(zjdVar, yjdVar, (byte) 2);
                        zjdVar.e = wjdVar2;
                        cm.g3(wjdVar2, 20000L);
                        wf1 wf1Var = yjdVar.a;
                        ((ConnectionsManager) wf1Var.b).checkWebProxyInternal(yjdVar.b, i, new xjd(zjdVar, yjdVar));
                        break;
                    } else {
                        zjdVar.j(yjdVar);
                        break;
                    }
                }
                break;
            default:
                if (((yjd) zjdVar.c) == yjdVar) {
                    zjdVar.e = null;
                    zjdVar.j(yjdVar);
                    break;
                }
                break;
        }
    }
}
