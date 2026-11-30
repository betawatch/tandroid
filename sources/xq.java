// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xq extends wq {
    @Override // wq, yq
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // yq
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
