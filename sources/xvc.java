// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xvc extends AnimatorListenerAdapter {
    public final /* synthetic */ qd2 a;
    public final /* synthetic */ l87 b;
    public final /* synthetic */ yvc c;

    public xvc(yvc yvcVar, qd2 qd2Var, l87 l87Var) {
        this.c = yvcVar;
        this.a = qd2Var;
        this.b = l87Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        l87 l87Var = this.b;
        ArrayList arrayList = l87Var.a;
        yvc yvcVar = this.c;
        arrayList.remove(yvcVar);
        l87Var.a();
        l87Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = yvcVar.g;
        if (recordCircle != null) {
            recordCircle.O = false;
        }
    }
}
