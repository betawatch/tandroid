// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zu7 implements OnBackAnimationCallback {
    public final /* synthetic */ ns4 a;
    public final /* synthetic */ ns4 b;
    public final /* synthetic */ ls4 c;
    public final /* synthetic */ ls4 d;

    public zu7(ns4 ns4Var, ns4 ns4Var2, ls4 ls4Var, ls4 ls4Var2) {
        this.a = ns4Var;
        this.b = ns4Var2;
        this.c = ls4Var;
        this.d = ls4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new ze0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new ze0(backEvent));
    }
}
