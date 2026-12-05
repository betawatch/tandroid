// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class z6a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ g8a c;

    public /* synthetic */ z6a(g8a g8aVar, boolean z, byte b) {
        this.a = b;
        this.c = g8aVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        g8a g8aVar = this.c;
        switch (b) {
            case 0:
                g8aVar.j0.setVisibility(z ? 0 : 8);
                g8aVar.i0.setVisibility(z ? 8 : 0);
                g8aVar.G1 = null;
                if (!z && (arrayList2 = g8aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = g8aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    g8aVar.r0.E(false);
                }
                if (!z && (arrayList = g8aVar.D1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = g8aVar.k0;
                if (z && g8aVar.j0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                g8aVar.J1 = null;
                break;
        }
    }
}
