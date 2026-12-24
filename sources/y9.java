// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class y9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ w9 c;
    public final /* synthetic */ cv2 d;

    public /* synthetic */ y9(cv2 cv2Var, String str, w9 w9Var, byte b) {
        this.a = b;
        this.d = cv2Var;
        this.b = str;
        this.c = w9Var;
    }

    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        cv2 cv2Var = this.d;
        w9 w9Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) cv2Var.b.get(str);
                if (num == null) {
                    jr4.i("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                cv2Var.d.add(str);
                try {
                    cv2Var.b(num.intValue(), w9Var, obj);
                    return;
                } catch (Exception e) {
                    cv2Var.d.remove(str);
                    throw e;
                }
            default:
                Integer num2 = (Integer) cv2Var.b.get(str);
                if (num2 == null) {
                    jr4.i("Attempting to launch an unregistered ActivityResultLauncher with contract ", w9Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                cv2Var.d.add(str);
                try {
                    cv2Var.b(num2.intValue(), w9Var, obj);
                    return;
                } catch (Exception e2) {
                    cv2Var.d.remove(str);
                    throw e2;
                }
        }
    }
}
