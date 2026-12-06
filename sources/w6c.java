// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class w6c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ l7c c;

    public /* synthetic */ w6c(l7c l7cVar, boolean z, byte b) {
        this.a = b;
        this.c = l7cVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        byte b = this.a;
        l7c l7cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                l7cVar.W0(z ? 1.0f : 0.0f);
                if (!z) {
                    Activity parentActivity = l7cVar.getParentActivity();
                    i = ((e) l7cVar).classGuid;
                    ul.i3(parentActivity, i);
                    l7cVar.s0.setVisibility(8);
                    l7cVar.U0(true);
                    break;
                } else {
                    l7cVar.r0.setVisibility(8);
                    break;
                }
            default:
                if (!z) {
                    l7cVar.p0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
