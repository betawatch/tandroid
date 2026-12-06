// default package

import android.text.TextUtils;
import org.telegram.messenger.voip.GroupCallMessage;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zs4 implements ah3 {
    public final b6 a;
    public final fe5 b;

    public zs4(b6 b6Var, GroupCallMessage groupCallMessage) {
        fe5 fe5Var = new fe5(b6Var.getContext());
        this.b = fe5Var;
        fe5Var.setBackgroundColor(qo2.o(-16777216, 34));
        hxa hxaVar = fe5Var.w;
        hxaVar.setMaxLines(1);
        hxaVar.setSingleLine(true);
        hxaVar.setEllipsize(TextUtils.TruncateAt.END);
        fe5Var.set(groupCallMessage);
        fe5Var.setAlpha(0.0f);
        this.a = b6Var;
        b6Var.addView(fe5Var);
    }

    @Override // ah3
    public final void a() {
        this.a.removeView(this.b);
    }
}
