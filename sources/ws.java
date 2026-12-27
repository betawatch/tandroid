// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ws extends vs {
    @Override // vs, xs
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // xs
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
