// default package

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xnb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ ytb b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ nu9 d;

    public xnb(nu9 nu9Var, TextView textView, ytb ytbVar, TextView textView2) {
        this.d = nu9Var;
        this.a = textView;
        this.b = ytbVar;
        this.c = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = cm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        nu9 nu9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(zdf.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(zdf.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            nu9Var.requestLayout();
        }
        nu9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
