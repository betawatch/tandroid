// default package

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vr4 implements bg3 {
    public final b6 a;
    public final wc5 b;

    public vr4(b6 b6Var, GroupCallMessage groupCallMessage) {
        wc5 wc5Var = new wc5(b6Var.getContext());
        this.b = wc5Var;
        wc5Var.setBackgroundColor(yn2.o(-16777216, 34));
        rua ruaVar = wc5Var.w;
        ruaVar.setMaxLines(1);
        ruaVar.setSingleLine(true);
        ruaVar.setEllipsize(TextUtils.TruncateAt.END);
        wc5Var.set(groupCallMessage);
        wc5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(wc5Var);
    }

    @Override // bg3
    public final void a() {
        this.a.removeView(this.b);
    }
}
