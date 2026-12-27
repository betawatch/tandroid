// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class y9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ w9 c;
    public final /* synthetic */ uu2 d;

    public /* synthetic */ y9(uu2 uu2Var, String str, w9 w9Var, byte b) {
        this.a = b;
        this.d = uu2Var;
        this.b = str;
        this.c = w9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        uu2 uu2Var = this.d;
        w9 w9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) uu2Var.b.get(str);
                if (num == null) {
                    ar4.j("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                uu2Var.d.add(str);
                try {
                    uu2Var.b(num.intValue(), w9Var, obj);
                    return;
                } catch (Exception e) {
                    uu2Var.d.remove(str);
                    throw e;
                }
            default:
                Integer num2 = (Integer) uu2Var.b.get(str);
                if (num2 == null) {
                    ar4.j("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                uu2Var.d.add(str);
                try {
                    uu2Var.b(num2.intValue(), w9Var, obj);
                    return;
                } catch (Exception e2) {
                    uu2Var.d.remove(str);
                    throw e2;
                }
        }
    }
}
