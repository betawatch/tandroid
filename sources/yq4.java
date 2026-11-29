// default package

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yq4 implements eg3 {
    public final b6 a;
    public final pb5 b;

    public yq4(b6 b6Var, GroupCallMessage groupCallMessage) {
        pb5 pb5Var = new pb5(b6Var.getContext());
        this.b = pb5Var;
        pb5Var.setBackgroundColor(co2.p(-16777216, 34));
        osa osaVar = pb5Var.w;
        osaVar.setMaxLines(1);
        osaVar.setSingleLine(true);
        osaVar.setEllipsize(TextUtils.TruncateAt.END);
        pb5Var.set(groupCallMessage);
        pb5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(pb5Var);
    }

    @Override // eg3
    public final void a() {
        this.a.removeView(this.b);
    }
}
