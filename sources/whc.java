// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class whc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ lic c;

    public /* synthetic */ whc(lic licVar, boolean z, byte b) {
        this.a = b;
        this.c = licVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        lic licVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                licVar.e1(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = licVar.getParentActivity();
                    i = ((e) licVar).classGuid;
                    cm.j3(parentActivity, i);
                    licVar.v0.setVisibility(8);
                    licVar.c1(true);
                    break;
                } else {
                    licVar.u0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    licVar.s0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
