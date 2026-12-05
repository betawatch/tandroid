// default package

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class w16 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ View b;
    public final /* synthetic */ x16 c;

    public w16(x16 x16Var, boolean z, View view) {
        this.c = x16Var;
        this.a = z;
        this.b = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        x16 x16Var = this.c;
        if (z) {
            x16Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(x16Var.j);
        view2.addOnLayoutChangeListener(x16Var.i);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        x16 x16Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(x16Var.j);
        view2.removeOnLayoutChangeListener(x16Var.i);
    }
}
