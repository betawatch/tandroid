// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class wzf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zzf b;
    public final /* synthetic */ yzf c;

    public /* synthetic */ wzf(zzf zzfVar, yzf yzfVar, byte b) {
        this.a = b;
        this.b = zzfVar;
        this.c = yzfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yzf yzfVar = this.c;
        zzf zzfVar = this.b;
        switch (b) {
            case 0:
                if (((yzf) zzfVar.c) == yzfVar) {
                    zzfVar.d = null;
                    zzfVar.l(yzfVar);
                    break;
                }
                break;
            case 1:
                if (((yzf) zzfVar.c) == yzfVar) {
                    wzf wzfVar = (wzf) zzfVar.d;
                    if (wzfVar != null) {
                        nm.r(wzfVar);
                        zzfVar.d = null;
                    }
                    int i = yzfVar.d;
                    if (i != 0) {
                        wzf wzfVar2 = new wzf(zzfVar, yzfVar, (byte) 2);
                        zzfVar.e = wzfVar2;
                        nm.i3(wzfVar2, 20000L);
                        ao2 ao2Var = yzfVar.a;
                        ((ConnectionsManager) ao2Var.b).checkWebProxyInternal(yzfVar.b, i, new xzf(zzfVar, yzfVar));
                        break;
                    } else {
                        zzfVar.l(yzfVar);
                        break;
                    }
                }
                break;
            default:
                if (((yzf) zzfVar.c) == yzfVar) {
                    zzfVar.e = null;
                    zzfVar.l(yzfVar);
                    break;
                }
                break;
        }
    }
}
