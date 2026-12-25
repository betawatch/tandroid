// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ys extends xs {
    @Override // xs, zs
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // zs
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
