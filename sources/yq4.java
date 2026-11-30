// default package

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yq4 implements hf3 {
    public final b6 a;
    public final yb5 b;

    public yq4(b6 b6Var, GroupCallMessage groupCallMessage) {
        yb5 yb5Var = new yb5(b6Var.getContext());
        this.b = yb5Var;
        yb5Var.setBackgroundColor(fn2.o(-16777216, 34));
        nta ntaVar = yb5Var.w;
        ntaVar.setMaxLines(1);
        ntaVar.setSingleLine(true);
        ntaVar.setEllipsize(TextUtils.TruncateAt.END);
        yb5Var.set(groupCallMessage);
        yb5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(yb5Var);
    }

    @Override // hf3
    public final void a() {
        this.a.removeView(this.b);
    }
}
