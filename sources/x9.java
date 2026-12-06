// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class x9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ v9 c;
    public final /* synthetic */ es2 d;

    public /* synthetic */ x9(es2 es2Var, String str, v9 v9Var, byte b) {
        this.a = b;
        this.d = es2Var;
        this.b = str;
        this.c = v9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        es2 es2Var = this.d;
        v9 v9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) es2Var.b.get(str);
                if (num == null) {
                    ql4.j("Attempting to launch an unregistered ActivityResultLauncher with contract ", v9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                es2Var.d.add(str);
                try {
                    es2Var.b(num.intValue(), v9Var, obj);
                    return;
                } catch (Exception e) {
                    es2Var.d.remove(str);
                    throw e;
                }
            default:
                Integer num2 = (Integer) es2Var.b.get(str);
                if (num2 == null) {
                    ql4.j("Attempting to launch an unregistered ActivityResultLauncher with contract ", v9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                es2Var.d.add(str);
                try {
                    es2Var.b(num2.intValue(), v9Var, obj);
                    return;
                } catch (Exception e2) {
                    es2Var.d.remove(str);
                    throw e2;
                }
        }
    }
}
