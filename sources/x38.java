// default package

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x38 extends ClickableSpan {
    public final /* synthetic */ g48 a;

    public x38(g48 g48Var) {
        this.a = g48Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        g48 g48Var = this.a;
        n01.u(g48Var.getParentActivity(), g48Var.E.privacy_policy_url);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(true);
        textPaint.setTypeface(hl.o());
    }
}
