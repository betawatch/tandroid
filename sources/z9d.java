// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class z9d extends AnimatorListenerAdapter {
    public final /* synthetic */ dg2 a;
    public final /* synthetic */ sg7 b;
    public final /* synthetic */ aad c;

    public z9d(aad aadVar, dg2 dg2Var, sg7 sg7Var) {
        this.c = aadVar;
        this.a = dg2Var;
        this.b = sg7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        sg7 sg7Var = this.b;
        ArrayList arrayList = sg7Var.a;
        aad aadVar = this.c;
        arrayList.remove(aadVar);
        sg7Var.a();
        sg7Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = aadVar.g;
        if (recordCircle != null) {
            recordCircle.R = false;
        }
    }
}
