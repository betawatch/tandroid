// default package

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v8b implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ teb b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ zi9 d;

    public v8b(zi9 zi9Var, TextView textView, teb tebVar, TextView textView2) {
        this.d = zi9Var;
        this.a = textView;
        this.b = tebVar;
        this.c = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = pm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        zi9 zi9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(g2i.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(g2i.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            zi9Var.requestLayout();
        }
        zi9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
