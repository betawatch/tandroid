// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class za9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ za9(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                dza dzaVar = (dza) frameLayout;
                if (dzaVar.e.h() && dzaVar.h.getCurrentPosition() != 0) {
                    dzaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        g85.c1(false, km0.a(i).b());
                        break;
                    } else {
                        c95 c95Var = new c95(dzaVar.getContext(), i, dzaVar.c, null, null);
                        c95Var.W0(km0.a(i).c(dzaVar.c));
                        c95Var.show();
                        break;
                    }
                }
                break;
            default:
                a2b a2bVar = (a2b) frameLayout;
                e eVar = a2bVar.k1;
                if (!z) {
                    eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                    svb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    a2bVar.a1(this.c, a2bVar.c1, eVar);
                    break;
                }
        }
    }
}
