// default package

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yz1 extends ImageView {
    public float a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.b = chatActivityEnterView;
    }

    @Override // android.view.View
    public final float getTranslationX() {
        return this.a;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        this.a = f;
        float M = an.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f2 = M + chatActivityEnterView.H + chatActivityEnterView.y;
        qz1 qz1Var = chatActivityEnterView.C2;
        float M2 = an.M((qz1Var == null || qz1Var.getVisibility() != 0) ? 0.0f : -44.0f);
        qz1 qz1Var2 = chatActivityEnterView.C2;
        float alpha = (M2 * (qz1Var2 == null ? 0.0f : qz1Var2.getAlpha())) + f2;
        qz1 qz1Var3 = chatActivityEnterView.p2;
        float M3 = an.M((qz1Var3 == null || qz1Var3.getVisibility() != 0) ? 0.0f : -44.0f);
        qz1 qz1Var4 = chatActivityEnterView.p2;
        super.setTranslationX((M3 * (qz1Var4 != null ? qz1Var4.getAlpha() : 0.0f)) + alpha);
    }
}
