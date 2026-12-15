// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
