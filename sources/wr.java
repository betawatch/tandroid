// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wr extends vr {
    @Override // vr, xr
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // xr
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
