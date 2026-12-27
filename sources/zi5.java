// default package

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zi5 extends s40 {
    public final /* synthetic */ LaunchActivity H;
    public final /* synthetic */ nl5 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi5(nl5 nl5Var, LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity);
        this.I = nl5Var;
        this.H = launchActivity2;
    }

    @Override // s40
    public final TextView a() {
        TextView textView = new TextView(this.H);
        jl4.w(textView, fqd.Qg, null, 1, 20.0f);
        textView.setGravity(51);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new pk3(this, textView, (byte) 26));
        return textView;
    }
}
