// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class yh5 implements er3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yh5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // er3
    public final void dispose() {
        switch (this.a) {
            case 0:
                zh5 zh5Var = (zh5) this.b;
                zh5Var.c.removeCallbacks((rze) this.c);
                return;
            default:
                String str = (String) this.b;
                om7 om7Var = (om7) this.c;
                synchronized (pm7.b) {
                    LinkedHashMap linkedHashMap = pm7.c;
                    pm7 pm7Var = (pm7) linkedHashMap.get(str);
                    if (pm7Var != null) {
                        pm7Var.a.remove(om7Var);
                        if (pm7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            pm7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
