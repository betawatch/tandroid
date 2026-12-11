// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x7a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ e9a c;

    public /* synthetic */ x7a(e9a e9aVar, boolean z, byte b) {
        this.a = b;
        this.c = e9aVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        e9a e9aVar = this.c;
        switch (b) {
            case 0:
                e9aVar.j0.setVisibility(z ? 0 : 8);
                e9aVar.i0.setVisibility(z ? 8 : 0);
                e9aVar.G1 = null;
                if (!z && (arrayList2 = e9aVar.C1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = e9aVar.F1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    e9aVar.r0.E(false);
                }
                if (!z && (arrayList = e9aVar.D1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = e9aVar.k0;
                if (z && e9aVar.j0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                e9aVar.J1 = null;
                break;
        }
    }
}
