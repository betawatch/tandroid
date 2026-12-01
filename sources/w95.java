// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class w95 extends m20 {
    public final /* synthetic */ LaunchActivity E;
    public final /* synthetic */ jc5 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w95(jc5 jc5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = jc5Var;
        this.E = launchActivity2;
    }

    @Override // m20
    public final TextView a() {
        TextView textView = new TextView(this.E);
        of4.x(textView, ctb.Yg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new pf3(this, textView, (byte) 23));
        return textView;
    }
}
