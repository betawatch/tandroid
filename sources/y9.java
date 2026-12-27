// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class y9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ w9 c;
    public final /* synthetic */ tu2 d;

    public /* synthetic */ y9(tu2 tu2Var, String str, w9 w9Var, byte b) {
        this.a = b;
        this.d = tu2Var;
        this.b = str;
        this.c = w9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        tu2 tu2Var = this.d;
        w9 w9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) tu2Var.b.get(str);
                if (num == null) {
                    zq4.i("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                tu2Var.d.add(str);
                try {
                    tu2Var.b(num.intValue(), w9Var, obj);
                    return;
                } catch (Exception e) {
                    tu2Var.d.remove(str);
                    throw e;
                }
            default:
                Integer num2 = (Integer) tu2Var.b.get(str);
                if (num2 == null) {
                    zq4.i("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                tu2Var.d.add(str);
                try {
                    tu2Var.b(num2.intValue(), w9Var, obj);
                    return;
                } catch (Exception e2) {
                    tu2Var.d.remove(str);
                    throw e2;
                }
        }
    }
}
