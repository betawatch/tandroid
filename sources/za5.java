// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class za5 extends a30 {
    public final /* synthetic */ LaunchActivity E;
    public final /* synthetic */ nd5 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za5(nd5 nd5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = nd5Var;
        this.E = launchActivity2;
    }

    @Override // a30
    public final TextView a() {
        TextView textView = new TextView(this.E);
        tg4.x(textView, lvb.Yg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new ig3(this, textView, (byte) 24));
        return textView;
    }
}
