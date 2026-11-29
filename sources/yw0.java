// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yw0 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx0 b;

    public /* synthetic */ yw0(wx0 wx0Var, byte b) {
        this.a = b;
        this.b = wx0Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        wx0 wx0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                ox0 ox0Var = wx0Var.E;
                if (ox0Var != null) {
                    if (!bool.booleanValue()) {
                        ox0Var.Q = System.currentTimeMillis();
                        ox0Var.v("secondary_button_pressed", null);
                        break;
                    } else {
                        ox0Var.Q = System.currentTimeMillis();
                        ox0Var.v("main_button_pressed", null);
                        break;
                    }
                }
                break;
            default:
                hm.c3(new x30(wx0Var, (TLRPC.UserFull) obj, (byte) 21));
                break;
        }
    }
}
