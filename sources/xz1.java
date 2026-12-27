// default package

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xz1 extends ImageView {
    public float a;
    public final /* synthetic */ ChatActivityEnterView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz1(ChatActivityEnterView chatActivityEnterView, Context context) {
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
        pz1 pz1Var = chatActivityEnterView.C2;
        float M2 = an.M((pz1Var == null || pz1Var.getVisibility() != 0) ? 0.0f : -44.0f);
        pz1 pz1Var2 = chatActivityEnterView.C2;
        float alpha = (M2 * (pz1Var2 == null ? 0.0f : pz1Var2.getAlpha())) + f2;
        pz1 pz1Var3 = chatActivityEnterView.p2;
        float M3 = an.M((pz1Var3 == null || pz1Var3.getVisibility() != 0) ? 0.0f : -44.0f);
        pz1 pz1Var4 = chatActivityEnterView.p2;
        super.setTranslationX((M3 * (pz1Var4 != null ? pz1Var4.getAlpha() : 0.0f)) + alpha);
    }
}
