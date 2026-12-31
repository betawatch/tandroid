// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zea implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jfa b;

    public /* synthetic */ zea(jfa jfaVar, byte b) {
        this.a = b;
        this.b = jfaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jfa jfaVar = this.b;
        switch (b) {
            case 0:
                j4h.u(jfaVar.getParentActivity(), (String) jfaVar.getMessagesController().r4.G2.g);
                jfaVar.getMessagesController().A4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                jfaVar.getClass();
                jfaVar.presentFragment(new x8(3));
                break;
            case 2:
                jfaVar.getMessagesController().A4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                jfaVar.getClass();
                jfaVar.presentFragment(new nef(8, null));
                break;
            case 4:
                jfaVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                jfaVar.k0();
                break;
            default:
                int i = jfaVar.U + 1;
                jfaVar.U = i;
                if (i >= 2) {
                    jfaVar.presentFragment(new w93());
                    break;
                } else {
                    boolean z = n21.a;
                    try {
                        Toast.makeText(jfaVar.getParentActivity(), rf6.M0(2131751548, null), 0).show();
                        break;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
        }
    }
}
