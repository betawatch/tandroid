// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class v9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ t9 c;
    public final /* synthetic */ tq2 d;

    public /* synthetic */ v9(tq2 tq2Var, String str, t9 t9Var, byte b) {
        this.a = b;
        this.d = tq2Var;
        this.b = str;
        this.c = t9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        tq2 tq2Var = this.d;
        t9 t9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) tq2Var.b.get(str);
                if (num == null) {
                    oj4.j("Attempting to launch an unregistered ActivityResultLauncher with contract ", t9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                tq2Var.d.add(str);
                try {
                    tq2Var.b(num.intValue(), t9Var, obj);
                    return;
                } catch (Exception e) {
                    tq2Var.d.remove(str);
                    throw e;
                }
            default:
                Integer num2 = (Integer) tq2Var.b.get(str);
                if (num2 == null) {
                    oj4.j("Attempting to launch an unregistered ActivityResultLauncher with contract ", t9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                tq2Var.d.add(str);
                try {
                    tq2Var.b(num2.intValue(), t9Var, obj);
                    return;
                } catch (Exception e2) {
                    tq2Var.d.remove(str);
                    throw e2;
                }
        }
    }
}
