// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw2 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ yv2(iw2 iw2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = iw2Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        iw2 iw2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && iw2Var.N == null && iw2Var.O == null) {
                    if (user.phone == null && (str = iw2Var.M) != null) {
                        user.phone = ze8.i(str, false);
                    }
                    iw2Var.b.setText(user.first_name);
                    kw3 kw3Var = iw2Var.b.d;
                    kw3Var.setSelection(kw3Var.length());
                    iw2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull Y1 = iw2Var.getMessagesController().Y1(iw2Var.I);
                if (Y1 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = Y1.note;
                    lw3 lw3Var = iw2Var.d;
                    if (tL_textWithEntities != null) {
                        lw3Var.setText(tL_textWithEntities);
                    } else {
                        lw3Var.setText("");
                    }
                }
                if (iw2Var.K) {
                    iw2Var.d.d.requestFocus();
                    bm.H3(iw2Var.d.d);
                    break;
                }
                break;
            default:
                iw2Var.d0(user);
                break;
        }
    }
}
