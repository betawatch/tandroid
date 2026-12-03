// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                k11.u(ghaVar.getParentActivity(), ghaVar.getMessagesController().l4.x2.f);
                ghaVar.getMessagesController().u4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                ghaVar.getClass();
                ghaVar.presentFragment(new u8(3));
                break;
            case 2:
                ghaVar.getMessagesController().u4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                ghaVar.getClass();
                ghaVar.presentFragment(new pdc(8, null));
                break;
            case 4:
                ghaVar.getMessagesController().u4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                ghaVar.d0();
                break;
            default:
                int i = ghaVar.R + 1;
                ghaVar.R = i;
                if (i >= 2) {
                    ghaVar.presentFragment(new jb3());
                    break;
                } else {
                    boolean z = d21.a;
                    try {
                        Toast.makeText(ghaVar.getParentActivity(), pf6.M0(2131751582, null), 0).show();
                        break;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
        }
    }
}
