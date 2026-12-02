// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
