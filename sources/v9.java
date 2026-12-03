// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class v9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ t9 c;
    public final /* synthetic */ zr2 d;

    public /* synthetic */ v9(zr2 zr2Var, String str, t9 t9Var, byte b) {
        this.a = b;
        this.d = zr2Var;
        this.b = str;
        this.c = t9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        zr2 zr2Var = this.d;
        t9 t9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) zr2Var.b.get(str);
                if (num == null) {
                    el4.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", t9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                zr2Var.d.add(str);
                try {
                    zr2Var.b(num.intValue(), t9Var, obj);
                    return;
                } catch (Exception e) {
                    zr2Var.d.remove(str);
                    throw e;
                }
            default:
                Integer num2 = (Integer) zr2Var.b.get(str);
                if (num2 == null) {
                    el4.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", t9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                zr2Var.d.add(str);
                try {
                    zr2Var.b(num2.intValue(), t9Var, obj);
                    return;
                } catch (Exception e2) {
                    zr2Var.d.remove(str);
                    throw e2;
                }
        }
    }
}
