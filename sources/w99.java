// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w99 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ w99(FrameLayout frameLayout, boolean z, int i, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.b = z;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = this.b;
        FrameLayout frameLayout = this.d;
        switch (b) {
            case 0:
                vxa vxaVar = (vxa) frameLayout;
                if (vxaVar.e.h() && vxaVar.h.getCurrentPosition() != 0) {
                    vxaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        a85.c1(false, hm0.a(i).b());
                        break;
                    } else {
                        w85 w85Var = new w85(vxaVar.getContext(), i, vxaVar.c, null, null);
                        w85Var.W0(hm0.a(i).c(vxaVar.c));
                        w85Var.show();
                        break;
                    }
                }
                break;
            default:
                t0b t0bVar = (t0b) frameLayout;
                e eVar = t0bVar.k1;
                if (!z) {
                    eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                    nub.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    t0bVar.a1(this.c, t0bVar.c1, eVar);
                    break;
                }
        }
    }
}
