// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class v95 extends m20 {
    public final /* synthetic */ LaunchActivity E;
    public final /* synthetic */ jc5 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v95(jc5 jc5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = jc5Var;
        this.E = launchActivity2;
    }

    @Override // m20
    public final TextView a() {
        TextView textView = new TextView(this.E);
        nf4.x(textView, etb.Yg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new pf3(this, textView, (byte) 23));
        return textView;
    }
}
