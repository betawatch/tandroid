// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ va9(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                uya uyaVar = (uya) frameLayout;
                if (uyaVar.e.h() && uyaVar.h.getCurrentPosition() != 0) {
                    uyaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        b85.c1(false, hm0.a(i).b());
                        break;
                    } else {
                        x85 x85Var = new x85(uyaVar.getContext(), i, uyaVar.c, null, null);
                        x85Var.W0(hm0.a(i).c(uyaVar.c));
                        x85Var.show();
                        break;
                    }
                }
                break;
            default:
                s1b s1bVar = (s1b) frameLayout;
                e eVar = s1bVar.k1;
                if (!z) {
                    eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                    lvb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    s1bVar.a1(this.c, s1bVar.c1, eVar);
                    break;
                }
        }
    }
}
