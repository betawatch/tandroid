// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zlb extends z91 {
    @Override // z91
    public final void e(int i, Object obj, jhe jheVar) {
        at7.b0(i).a.b(new p89(i, obj, jheVar, (byte) 21));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // z91
    public final void f(int i, Object obj, long j, y91 y91Var) {
        b6d b6dVar;
        Integer num = (Integer) obj;
        byte b = 2;
        if (num.intValue() == 1) {
            f6d f6dVar = new f6d();
            f6dVar.hash = (int) j;
            b6dVar = f6dVar;
        } else if (num.intValue() == 2) {
            e6d e6dVar = new e6d();
            e6dVar.hash = (int) j;
            b6dVar = e6dVar;
        } else if (num.intValue() == 3) {
            g6d g6dVar = new g6d();
            g6dVar.hash = (int) j;
            b6dVar = g6dVar;
        } else {
            b6d b6dVar2 = new b6d();
            b6dVar2.hash = (int) j;
            b6dVar = b6dVar2;
        }
        ConnectionsManager.getInstance(i).sendRequest(b6dVar, new gp7(y91Var, b));
    }

    @Override // z91
    public final void g(int i, Object obj, Object obj2) {
        at7.b0(i).a.b(new p89(i, obj2, obj, (byte) 22));
    }
}
