// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yr extends xr {
    @Override // xr, zr
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // zr
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
