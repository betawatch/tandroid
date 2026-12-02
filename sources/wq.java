// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
