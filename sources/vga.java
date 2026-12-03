// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vga implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fha b;

    public /* synthetic */ vga(fha fhaVar, byte b) {
        this.a = b;
        this.b = fhaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        fha fhaVar = this.b;
        switch (b) {
            case 0:
                k11.u(fhaVar.getParentActivity(), fhaVar.getMessagesController().l4.y2.f);
                fhaVar.getMessagesController().u4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                fhaVar.getClass();
                fhaVar.presentFragment(new u8(3));
                break;
            case 2:
                fhaVar.getMessagesController().u4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                fhaVar.getClass();
                fhaVar.presentFragment(new odc(8, null));
                break;
            case 4:
                fhaVar.getMessagesController().u4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                fhaVar.d0();
                break;
            default:
                int i = fhaVar.R + 1;
                fhaVar.R = i;
                if (i >= 2) {
                    fhaVar.presentFragment(new jb3());
                    break;
                } else {
                    boolean z = d21.a;
                    try {
                        Toast.makeText(fhaVar.getParentActivity(), of6.M0(2131751582, null), 0).show();
                        break;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        return;
                    }
                }
        }
    }
}
