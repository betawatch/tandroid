// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fv2 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ vu2(fv2 fv2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = fv2Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        fv2 fv2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && fv2Var.N == null && fv2Var.O == null) {
                    if (user.phone == null && (str = fv2Var.M) != null) {
                        user.phone = ob8.h(str, false);
                    }
                    fv2Var.b.setText(user.first_name);
                    hv3 hv3Var = fv2Var.b.d;
                    hv3Var.setSelection(hv3Var.length());
                    fv2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull Y1 = fv2Var.getMessagesController().Y1(fv2Var.I);
                if (Y1 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = Y1.note;
                    iv3 iv3Var = fv2Var.d;
                    if (tL_textWithEntities != null) {
                        iv3Var.setText(tL_textWithEntities);
                    } else {
                        iv3Var.setText("");
                    }
                }
                if (fv2Var.K) {
                    fv2Var.d.d.requestFocus();
                    gl.F3(fv2Var.d.d);
                    break;
                }
                break;
            default:
                fv2Var.c0(user);
                break;
        }
    }
}
