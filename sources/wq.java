// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wq extends vq {
    @Override // vq, xq
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // xq
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
