// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
