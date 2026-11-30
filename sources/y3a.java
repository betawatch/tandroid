// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y3a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ f5a c;

    public /* synthetic */ y3a(f5a f5aVar, boolean z, byte b) {
        this.a = b;
        this.c = f5aVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        f5a f5aVar = this.c;
        switch (b) {
            case 0:
                f5aVar.j0.setVisibility(z ? 0 : 8);
                f5aVar.i0.setVisibility(z ? 8 : 0);
                f5aVar.G1 = null;
                if (!z && (arrayList2 = f5aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = f5aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    f5aVar.r0.E(false);
                }
                if (!z && (arrayList = f5aVar.D1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = f5aVar.k0;
                if (z && f5aVar.j0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                f5aVar.J1 = null;
                break;
        }
    }
}
