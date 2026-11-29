// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class v9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ t9 c;
    public final /* synthetic */ pr2 d;

    public /* synthetic */ v9(pr2 pr2Var, String str, t9 t9Var, byte b) {
        this.a = b;
        this.d = pr2Var;
        this.b = str;
        this.c = t9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        pr2 pr2Var = this.d;
        t9 t9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) pr2Var.b.get(str);
                if (num == null) {
                    qj4.m("Attempting to launch an unregistered ActivityResultLauncher with contract ", t9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                pr2Var.d.add(str);
                try {
                    pr2Var.b(num.intValue(), t9Var, obj);
                    return;
                } catch (Exception e) {
                    pr2Var.d.remove(str);
                    throw e;
                }
            default:
                Integer num2 = (Integer) pr2Var.b.get(str);
                if (num2 == null) {
                    qj4.m("Attempting to launch an unregistered ActivityResultLauncher with contract ", t9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                pr2Var.d.add(str);
                try {
                    pr2Var.b(num2.intValue(), t9Var, obj);
                    return;
                } catch (Exception e2) {
                    pr2Var.d.remove(str);
                    throw e2;
                }
        }
    }
}
