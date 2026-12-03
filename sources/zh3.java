// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class zh3 extends FrameLayout {
    public e a;
    public FrameLayout b;
    public a c;
    public mc9 d;
    public s1a e;
    public int f;
    public final /* synthetic */ ai3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh3(ai3 ai3Var, Context context) {
        super(context);
        this.h = ai3Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        zh3 zh3Var;
        super.setTranslationX(f);
        ai3 ai3Var = this.h;
        zh3[] zh3VarArr = ai3Var.f;
        if (ai3Var.n && (zh3Var = zh3VarArr[0]) == this) {
            ai3Var.e.i(Math.abs(zh3Var.getTranslationX()) / zh3VarArr[0].getMeasuredWidth(), zh3VarArr[1].f);
        }
    }
}
