// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class yk5 implements ts3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yk5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ts3
    public final void dispose() {
        switch (this.a) {
            case 0:
                zk5 zk5Var = (zk5) this.b;
                zk5Var.c.removeCallbacks((tne) this.c);
                return;
            default:
                String str = (String) this.b;
                pp7 pp7Var = (pp7) this.c;
                synchronized (qp7.b) {
                    LinkedHashMap linkedHashMap = qp7.c;
                    qp7 qp7Var = (qp7) linkedHashMap.get(str);
                    if (qp7Var != null) {
                        qp7Var.a.remove(pp7Var);
                        if (qp7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            qp7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
