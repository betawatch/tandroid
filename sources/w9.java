// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class w9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ u9 c;
    public final /* synthetic */ gs2 d;

    public /* synthetic */ w9(gs2 gs2Var, String str, u9 u9Var, byte b) {
        this.a = b;
        this.d = gs2Var;
        this.b = str;
        this.c = u9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        gs2 gs2Var = this.d;
        u9 u9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) gs2Var.b.get(str);
                if (num == null) {
                    gn4.i("Attempting to launch an unregistered ActivityResultLauncher with contract ", u9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                gs2Var.d.add(str);
                try {
                    gs2Var.b(num.intValue(), u9Var, obj);
                    return;
                } catch (Exception e) {
                    gs2Var.d.remove(str);
                    throw e;
                }
            default:
                Integer num2 = (Integer) gs2Var.b.get(str);
                if (num2 == null) {
                    gn4.i("Attempting to launch an unregistered ActivityResultLauncher with contract ", u9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                gs2Var.d.add(str);
                try {
                    gs2Var.b(num2.intValue(), u9Var, obj);
                    return;
                } catch (Exception e2) {
                    gs2Var.d.remove(str);
                    throw e2;
                }
        }
    }
}
