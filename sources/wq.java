// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
