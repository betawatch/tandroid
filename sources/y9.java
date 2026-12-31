// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class y9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ w9 c;
    public final /* synthetic */ qq2 d;

    public /* synthetic */ y9(qq2 qq2Var, String str, w9 w9Var, byte b) {
        this.a = b;
        this.d = qq2Var;
        this.b = str;
        this.c = w9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        qq2 qq2Var = this.d;
        w9 w9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) qq2Var.b.get(str);
                if (num == null) {
                    tk4.i("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                qq2Var.d.add(str);
                try {
                    qq2Var.b(num.intValue(), w9Var, obj);
                    return;
                } catch (Exception e) {
                    qq2Var.d.remove(str);
                    throw e;
                }
            default:
                Integer num2 = (Integer) qq2Var.b.get(str);
                if (num2 == null) {
                    tk4.i("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                qq2Var.d.add(str);
                try {
                    qq2Var.b(num2.intValue(), w9Var, obj);
                    return;
                } catch (Exception e2) {
                    qq2Var.d.remove(str);
                    throw e2;
                }
        }
    }
}
