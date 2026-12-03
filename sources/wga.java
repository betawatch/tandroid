// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wga implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gha b;

    public /* synthetic */ wga(gha ghaVar, byte b) {
        this.a = b;
        this.b = ghaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        gha ghaVar = this.b;
        switch (b) {
            case 0:
                l11.u(ghaVar.getParentActivity(), ghaVar.getMessagesController().n4.y2.f);
                ghaVar.getMessagesController().w4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                ghaVar.getClass();
                ghaVar.presentFragment(new u8(3));
                break;
            case 2:
                ghaVar.getMessagesController().w4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                ghaVar.getClass();
                ghaVar.presentFragment(new pdc(8, null));
                break;
            case 4:
                ghaVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                ghaVar.d0();
                break;
            default:
                int i = ghaVar.R + 1;
                ghaVar.R = i;
                if (i >= 2) {
                    ghaVar.presentFragment(new kb3());
                    break;
                } else {
                    boolean z = e21.a;
                    try {
                        Toast.makeText(ghaVar.getParentActivity(), qf6.M0(2131751582, null), 0).show();
                        break;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
        }
    }
}
