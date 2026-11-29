// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xr extends wr {
    @Override // wr, yr
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // yr
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
