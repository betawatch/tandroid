// default package

import android.view.View;
import android.widget.Toast;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wda implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gea b;

    public /* synthetic */ wda(gea geaVar, byte b) {
        this.a = b;
        this.b = geaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        gea geaVar = this.b;
        switch (b) {
            case 0:
                n01.u(geaVar.getParentActivity(), geaVar.getMessagesController().l4.w2.f);
                geaVar.getMessagesController().v4(0L, "PREMIUM_GRACE");
                break;
            case 1:
                geaVar.getClass();
                geaVar.presentFragment(new u8(3));
                break;
            case 2:
                geaVar.getMessagesController().v4(0L, "VALIDATE_PHONE_NUMBER");
                break;
            case 3:
                geaVar.getClass();
                geaVar.presentFragment(new gac(8, null));
                break;
            case 4:
                geaVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                break;
            case 5:
                geaVar.b0();
                break;
            default:
                int i = geaVar.R + 1;
                geaVar.R = i;
                if (i >= 2) {
                    geaVar.presentFragment(new t93());
                    break;
                } else {
                    boolean z = g11.a;
                    try {
                        Toast.makeText(geaVar.getParentActivity(), sc6.M0(2131751582, null), 0).show();
                        break;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        return;
                    }
                }
        }
    }
}
