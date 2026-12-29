// default package

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zfb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ zlb b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ mo9 d;

    public zfb(mo9 mo9Var, TextView textView, zlb zlbVar, TextView textView2) {
        this.d = mo9Var;
        this.a = textView;
        this.b = zlbVar;
        this.c = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = nm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        mo9 mo9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(euh.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(euh.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            mo9Var.requestLayout();
        }
        mo9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
