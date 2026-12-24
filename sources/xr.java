// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
