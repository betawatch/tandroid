// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class y9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ w9 c;
    public final /* synthetic */ us2 d;

    public /* synthetic */ y9(us2 us2Var, String str, w9 w9Var, byte b) {
        this.a = b;
        this.d = us2Var;
        this.b = str;
        this.c = w9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        us2 us2Var = this.d;
        w9 w9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) us2Var.b.get(str);
                if (num == null) {
                    lm4.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                us2Var.d.add(str);
                try {
                    us2Var.b(num.intValue(), w9Var, obj);
                    return;
                } catch (Exception e) {
                    us2Var.d.remove(str);
                    throw e;
                }
            default:
                Integer num2 = (Integer) us2Var.b.get(str);
                if (num2 == null) {
                    lm4.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                us2Var.d.add(str);
                try {
                    us2Var.b(num2.intValue(), w9Var, obj);
                    return;
                } catch (Exception e2) {
                    us2Var.d.remove(str);
                    throw e2;
                }
        }
    }
}
