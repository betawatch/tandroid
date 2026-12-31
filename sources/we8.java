// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class we8 extends FrameLayout {
    public pe8 a;
    public FrameLayout b;
    public a c;
    public rb9 d;
    public int e;
    public final /* synthetic */ xe8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we8(xe8 xe8Var, Context context) {
        super(context);
        this.f = xe8Var;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        we8 we8Var;
        super.setTranslationX(f);
        xe8 xe8Var = this.f;
        we8[] we8VarArr = xe8Var.n;
        if (xe8Var.s && (we8Var = we8VarArr[0]) == this) {
            xe8Var.h.j(Math.abs(we8Var.getTranslationX()) / we8VarArr[0].getMeasuredWidth(), we8VarArr[1].e);
        }
    }
}
