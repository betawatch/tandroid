// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y85 extends c20 {
    public final /* synthetic */ LaunchActivity E;
    public final /* synthetic */ lb5 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y85(lb5 lb5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.F = lb5Var;
        this.E = launchActivity2;
    }

    @Override // c20
    public final TextView a() {
        TextView textView = new TextView(this.E);
        se4.x(textView, xrb.Yg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new ve3(this, textView, (byte) 23));
        return textView;
    }
}
