// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class xj5 implements or3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xj5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // or3
    public final void dispose() {
        switch (this.a) {
            case 0:
                yj5 yj5Var = (yj5) this.b;
                yj5Var.c.removeCallbacks((b1c) this.c);
                return;
            default:
                String str = (String) this.b;
                cp7 cp7Var = (cp7) this.c;
                synchronized (dp7.b) {
                    LinkedHashMap linkedHashMap = dp7.c;
                    dp7 dp7Var = (dp7) linkedHashMap.get(str);
                    if (dp7Var != null) {
                        dp7Var.a.remove(cp7Var);
                        if (dp7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            dp7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
