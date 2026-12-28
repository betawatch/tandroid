// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class w9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ u9 c;
    public final /* synthetic */ fs2 d;

    public /* synthetic */ w9(fs2 fs2Var, String str, u9 u9Var, byte b) {
        this.a = b;
        this.d = fs2Var;
        this.b = str;
        this.c = u9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        fs2 fs2Var = this.d;
        u9 u9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) fs2Var.b.get(str);
                if (num == null) {
                    fn4.h("Attempting to launch an unregistered ActivityResultLauncher with contract ", u9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                fs2Var.d.add(str);
                try {
                    fs2Var.b(num.intValue(), u9Var, obj);
                    return;
                } catch (Exception e) {
                    fs2Var.d.remove(str);
                    throw e;
                }
            default:
                Integer num2 = (Integer) fs2Var.b.get(str);
                if (num2 == null) {
                    fn4.h("Attempting to launch an unregistered ActivityResultLauncher with contract ", u9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                fs2Var.d.add(str);
                try {
                    fs2Var.b(num2.intValue(), u9Var, obj);
                    return;
                } catch (Exception e2) {
                    fs2Var.d.remove(str);
                    throw e2;
                }
        }
    }
}
