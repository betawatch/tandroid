// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class vq5 implements aw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vq5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // aw3
    public final void dispose() {
        switch (this.a) {
            case 0:
                wq5 wq5Var = (wq5) this.b;
                wq5Var.c.removeCallbacks((ndc) this.c);
                return;
            default:
                String str = (String) this.b;
                xw7 xw7Var = (xw7) this.c;
                synchronized (yw7.b) {
                    LinkedHashMap linkedHashMap = yw7.c;
                    yw7 yw7Var = (yw7) linkedHashMap.get(str);
                    if (yw7Var != null) {
                        yw7Var.a.remove(xw7Var);
                        if (yw7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            yw7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
