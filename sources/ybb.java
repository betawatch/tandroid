// default package

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ybb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ uhb b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ bk9 d;

    public ybb(bk9 bk9Var, TextView textView, uhb uhbVar, TextView textView2) {
        this.d = bk9Var;
        this.a = textView;
        this.b = uhbVar;
        this.c = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = ol.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        bk9 bk9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(sye.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(sye.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            bk9Var.requestLayout();
        }
        bk9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
