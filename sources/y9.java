// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class y9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ w9 c;
    public final /* synthetic */ av2 d;

    public /* synthetic */ y9(av2 av2Var, String str, w9 w9Var, byte b) {
        this.a = b;
        this.d = av2Var;
        this.b = str;
        this.c = w9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        av2 av2Var = this.d;
        w9 w9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) av2Var.b.get(str);
                if (num == null) {
                    hr4.h("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                av2Var.d.add(str);
                try {
                    av2Var.b(num.intValue(), w9Var, obj);
                    return;
                } catch (Exception e) {
                    av2Var.d.remove(str);
                    throw e;
                }
            default:
                Integer num2 = (Integer) av2Var.b.get(str);
                if (num2 == null) {
                    hr4.h("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                av2Var.d.add(str);
                try {
                    av2Var.b(num2.intValue(), w9Var, obj);
                    return;
                } catch (Exception e2) {
                    av2Var.d.remove(str);
                    throw e2;
                }
        }
    }
}
