// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ vy8(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                sla slaVar = (sla) frameLayout;
                if (slaVar.e.h() && slaVar.h.getCurrentPosition() != 0) {
                    slaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        l05.a1(false, ok0.a(i).b());
                        break;
                    } else {
                        i15 i15Var = new i15(slaVar.getContext(), i, slaVar.c, null, null);
                        i15Var.V0(ok0.a(i).c(slaVar.c));
                        i15Var.show();
                        break;
                    }
                }
                break;
            default:
                uoa uoaVar = (uoa) frameLayout;
                e eVar = uoaVar.y1;
                if (!z) {
                    eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                    ohb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    uoaVar.Y0(this.c, uoaVar.m1, eVar);
                    break;
                }
        }
    }
}
