// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class wj5 implements nr3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wj5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // nr3
    public final void dispose() {
        switch (this.a) {
            case 0:
                xj5 xj5Var = (xj5) this.b;
                xj5Var.c.removeCallbacks((w0c) this.c);
                return;
            default:
                String str = (String) this.b;
                po7 po7Var = (po7) this.c;
                synchronized (qo7.b) {
                    LinkedHashMap linkedHashMap = qo7.c;
                    qo7 qo7Var = (qo7) linkedHashMap.get(str);
                    if (qo7Var != null) {
                        qo7Var.a.remove(po7Var);
                        if (qo7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            qo7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
