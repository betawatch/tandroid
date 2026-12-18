// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class x8d extends AnimatorListenerAdapter {
    public final /* synthetic */ bf2 a;
    public final /* synthetic */ uf7 b;
    public final /* synthetic */ y8d c;

    public x8d(y8d y8dVar, bf2 bf2Var, uf7 uf7Var) {
        this.c = y8dVar;
        this.a = bf2Var;
        this.b = uf7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        uf7 uf7Var = this.b;
        ArrayList arrayList = uf7Var.a;
        y8d y8dVar = this.c;
        arrayList.remove(y8dVar);
        uf7Var.a();
        uf7Var.c.invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = y8dVar.g;
        if (recordCircle != null) {
            recordCircle.R = false;
        }
    }
}
