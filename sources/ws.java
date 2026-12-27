// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
