// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zsa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jta b;

    public /* synthetic */ zsa(jta jtaVar, byte b) {
        this.a = b;
        this.b = jtaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jta jtaVar = this.b;
        switch (b) {
            case 0:
                f31.u(jtaVar.getParentActivity(), jtaVar.getMessagesController().r4.E2.f);
                jtaVar.getMessagesController().C4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                jtaVar.getClass();
                jtaVar.presentFragment(new x8(3));
                break;
            case 2:
                jtaVar.getMessagesController().C4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                jtaVar.getClass();
                jtaVar.presentFragment(new mae(8, null));
                break;
            case 4:
                jtaVar.getMessagesController().C4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                jtaVar.l0();
                break;
            default:
                int i = jtaVar.U + 1;
                jtaVar.U = i;
                if (i >= 2) {
                    jtaVar.presentFragment(new ge3());
                    break;
                } else {
                    boolean z = z31.a;
                    try {
                        Toast.makeText(jtaVar.getParentActivity(), oo6.M0(2131751548, null), 0).show();
                        break;
                    } catch (Exception e) {
                        lk4.g(e, true);
                        return;
                    }
                }
        }
    }
}
