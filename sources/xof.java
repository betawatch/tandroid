// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xof extends AnimatorListenerAdapter {
    public final /* synthetic */ pd2 a;
    public final /* synthetic */ fb7 b;
    public final /* synthetic */ yof c;

    public xof(yof yofVar, pd2 pd2Var, fb7 fb7Var) {
        this.c = yofVar;
        this.a = pd2Var;
        this.b = fb7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        fb7 fb7Var = this.b;
        ArrayList arrayList = (ArrayList) fb7Var.c;
        yof yofVar = this.c;
        arrayList.remove(yofVar);
        fb7Var.a();
        ((ViewGroup) fb7Var.d).invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = yofVar.g;
        if (recordCircle != null) {
            recordCircle.R = false;
        }
    }
}
