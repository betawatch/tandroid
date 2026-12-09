// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class xr {
    public abstract void a(StaticLayout.Builder builder, TextView textView);

    public boolean b(TextView textView) {
        return ((Boolean) yr.e(textView, Boolean.FALSE, "getHorizontallyScrolling")).booleanValue();
    }
}
