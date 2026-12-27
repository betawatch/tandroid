// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zta implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jua b;

    public /* synthetic */ zta(jua juaVar, byte b) {
        this.a = b;
        this.b = juaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jua juaVar = this.b;
        switch (b) {
            case 0:
                g31.u(juaVar.getParentActivity(), juaVar.getMessagesController().r4.F2.f);
                juaVar.getMessagesController().C4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                juaVar.getClass();
                juaVar.presentFragment(new x8(3));
                break;
            case 2:
                juaVar.getMessagesController().C4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                juaVar.getClass();
                juaVar.presentFragment(new ybe(8, null));
                break;
            case 4:
                juaVar.getMessagesController().C4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                juaVar.l0();
                break;
            default:
                int i = juaVar.U + 1;
                juaVar.U = i;
                if (i >= 2) {
                    juaVar.presentFragment(new he3());
                    break;
                } else {
                    boolean z = a41.a;
                    try {
                        Toast.makeText(juaVar.getParentActivity(), qo6.M0(2131751548, null), 0).show();
                        break;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
        }
    }
}
