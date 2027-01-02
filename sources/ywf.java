// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ywf extends AnimatorListenerAdapter {
    public final /* synthetic */ nb2 a;
    public final /* synthetic */ s47 b;
    public final /* synthetic */ zwf c;

    public ywf(zwf zwfVar, nb2 nb2Var, s47 s47Var) {
        this.c = zwfVar;
        this.a = nb2Var;
        this.b = s47Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setEnterTransitionInProgress(false);
        s47 s47Var = this.b;
        ArrayList arrayList = (ArrayList) s47Var.b;
        zwf zwfVar = this.c;
        arrayList.remove(zwfVar);
        s47Var.a();
        ((ViewGroup) s47Var.d).invalidate();
        ChatActivityEnterView.RecordCircle recordCircle = zwfVar.g;
        if (recordCircle != null) {
            recordCircle.R = false;
        }
    }
}
