// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class y9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ w9 c;
    public final /* synthetic */ ss2 d;

    public /* synthetic */ y9(ss2 ss2Var, String str, w9 w9Var, byte b) {
        this.a = b;
        this.d = ss2Var;
        this.b = str;
        this.c = w9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        ss2 ss2Var = this.d;
        w9 w9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) ss2Var.b.get(str);
                if (num == null) {
                    nm4.l("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                ss2Var.d.add(str);
                try {
                    ss2Var.b(num.intValue(), w9Var, obj);
                    return;
                } catch (Exception e) {
                    ss2Var.d.remove(str);
                    throw e;
                }
            default:
                Integer num2 = (Integer) ss2Var.b.get(str);
                if (num2 == null) {
                    nm4.l("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                ss2Var.d.add(str);
                try {
                    ss2Var.b(num2.intValue(), w9Var, obj);
                    return;
                } catch (Exception e2) {
                    ss2Var.d.remove(str);
                    throw e2;
                }
        }
    }
}
