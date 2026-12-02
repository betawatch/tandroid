// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ vl1(ov1 ov1Var, String str, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ov1 ov1Var = this.b;
                String str = this.c;
                ov1Var.getClass();
                if (str != null && str.length() != 0) {
                    ov1Var.getMessagesController().M4(str, ov1Var.f);
                    break;
                } else {
                    ov1Var.getSendMessagesHelper().q0(mca.b("/start", ov1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    break;
                }
                break;
            case 1:
                this.b.Ba(this.c);
                break;
            case 2:
                this.b.V8(this.c);
                break;
            case 3:
                this.b.sa(this.c, false);
                break;
            case 4:
                ov1 ov1Var2 = this.b;
                String str2 = this.c;
                ov1Var2.getClass();
                ov1Var2.presentFragment(new pzc(str2));
                break;
            case 5:
                ov1 ov1Var3 = this.b;
                String str3 = this.c;
                String str4 = ov1Var3.getMessagesController().l4.P1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                y01.w(ov1Var3.getParentActivity(), str4 + Uri.encode(str3), false);
                break;
            case 6:
                y01.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 7:
                ov1 ov1Var4 = this.b;
                gl.g(this.c);
                p31.b0(ov1Var4).i(ue6.M0(2131747009, null)).j();
                break;
            case 8:
                this.b.W8(this.c);
                break;
            case 9:
                y01.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 10:
                ov1 ov1Var5 = this.b;
                gl.g(this.c);
                p31.b0(ov1Var5).i(ue6.M0(2131747009, null)).j();
                break;
            default:
                y01.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
