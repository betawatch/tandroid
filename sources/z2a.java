// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z2a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ g4a c;

    public /* synthetic */ z2a(g4a g4aVar, boolean z, byte b) {
        this.a = b;
        this.c = g4aVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        g4a g4aVar = this.c;
        switch (b) {
            case 0:
                g4aVar.j0.setVisibility(z ? 0 : 8);
                g4aVar.i0.setVisibility(z ? 8 : 0);
                g4aVar.G1 = null;
                if (!z && (arrayList2 = g4aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = g4aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    g4aVar.r0.E(false);
                }
                if (!z && (arrayList = g4aVar.D1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = g4aVar.k0;
                if (z && g4aVar.j0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                g4aVar.J1 = null;
                break;
        }
    }
}
