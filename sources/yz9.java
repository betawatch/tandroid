// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yz9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ d1a c;

    public /* synthetic */ yz9(d1a d1aVar, boolean z, byte b) {
        this.a = b;
        this.c = d1aVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = this.b;
        d1a d1aVar = this.c;
        switch (b) {
            case 0:
                d1aVar.m0.setVisibility(z ? 0 : 8);
                d1aVar.l0.setVisibility(z ? 8 : 0);
                d1aVar.J1 = null;
                if (!z && (arrayList2 = d1aVar.F1) != null) {
                    arrayList2.clear();
                    ArrayList arrayList3 = d1aVar.I1;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    d1aVar.u0.E(false);
                }
                if (!z && (arrayList = d1aVar.G1) != null) {
                    arrayList.clear();
                    break;
                }
                break;
            default:
                FrameLayout frameLayout = d1aVar.n0;
                if (z && d1aVar.m0.getVisibility() == 0) {
                    r1 = 0;
                }
                frameLayout.setVisibility(r1);
                d1aVar.M1 = null;
                break;
        }
    }
}
