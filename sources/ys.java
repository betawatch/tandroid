// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
