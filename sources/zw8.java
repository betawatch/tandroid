// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ FrameLayout d;

    public /* synthetic */ zw8(FrameLayout frameLayout, boolean z, int i, byte b) {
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
                wja wjaVar = (wja) frameLayout;
                if (wjaVar.e.h() && wjaVar.h.getCurrentPosition() != 0) {
                    wjaVar.a();
                    break;
                } else {
                    int i = this.c;
                    if (!z) {
                        ty4.g1(false, pj0.a(i).b());
                        break;
                    } else {
                        qz4 qz4Var = new qz4(wjaVar.getContext(), i, wjaVar.c, null, null);
                        qz4Var.b1(pj0.a(i).c(wjaVar.c));
                        qz4Var.show();
                        break;
                    }
                }
                break;
            default:
                yma ymaVar = (yma) frameLayout;
                e eVar = ymaVar.y1;
                if (!z) {
                    eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                    qfb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                    break;
                } else {
                    ymaVar.U0(this.c, ymaVar.m1, eVar);
                    break;
                }
        }
    }
}
