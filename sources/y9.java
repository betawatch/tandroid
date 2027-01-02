// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ w9 c;
    public final /* synthetic */ up2 d;

    public /* synthetic */ y9(up2 up2Var, String str, w9 w9Var, byte b) {
        this.a = b;
        this.d = up2Var;
        this.b = str;
        this.c = w9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        up2 up2Var = this.d;
        w9 w9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) up2Var.b.get(str);
                if (num == null) {
                    zi4.i("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                up2Var.d.add(str);
                try {
                    up2Var.b(num.intValue(), w9Var, obj);
                    return;
                } catch (Exception e) {
                    up2Var.d.remove(str);
                    throw e;
                }
            default:
                Integer num2 = (Integer) up2Var.b.get(str);
                if (num2 == null) {
                    zi4.i("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                up2Var.d.add(str);
                try {
                    up2Var.b(num2.intValue(), w9Var, obj);
                    return;
                } catch (Exception e2) {
                    up2Var.d.remove(str);
                    throw e2;
                }
        }
    }
}
