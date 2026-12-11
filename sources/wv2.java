// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw2 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ wv2(gw2 gw2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = gw2Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        gw2 gw2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && gw2Var.N == null && gw2Var.O == null) {
                    if (user.phone == null && (str = gw2Var.M) != null) {
                        user.phone = qe8.i(str, false);
                    }
                    gw2Var.b.setText(user.first_name);
                    iw3 iw3Var = gw2Var.b.d;
                    iw3Var.setSelection(iw3Var.length());
                    gw2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull Y1 = gw2Var.getMessagesController().Y1(gw2Var.I);
                if (Y1 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = Y1.note;
                    jw3 jw3Var = gw2Var.d;
                    if (tL_textWithEntities != null) {
                        jw3Var.setText(tL_textWithEntities);
                    } else {
                        jw3Var.setText("");
                    }
                }
                if (gw2Var.K) {
                    gw2Var.d.d.requestFocus();
                    am.H3(gw2Var.d.d);
                    break;
                }
                break;
            default:
                gw2Var.e0(user);
                break;
        }
    }
}
