// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zv8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ zv8(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                xia xiaVar = (xia) frameLayout;
                if (xiaVar.e.h() && xiaVar.h.getCurrentPosition() != 0) {
                    xiaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        uy4.g1(false, pk0.a(i).b());
                        break;
                    } else {
                        rz4 rz4Var = new rz4(xiaVar.getContext(), i, xiaVar.c, null, null);
                        rz4Var.b1(pk0.a(i).c(xiaVar.c));
                        rz4Var.show();
                        break;
                    }
                }
                break;
            default:
                zla zlaVar = (zla) frameLayout;
                e eVar = zlaVar.y1;
                if (!z) {
                    eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                    seb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    zlaVar.U0(this.c, zlaVar.m1, eVar);
                    break;
                }
        }
    }
}
