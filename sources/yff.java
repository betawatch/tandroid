// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class yff {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            nac.a(view, charSequence);
            return;
        }
        pac pacVar = pac.w;
        if (pacVar != null && pacVar.a == view) {
            pac.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new pac(view, charSequence);
            return;
        }
        pac pacVar2 = pac.x;
        if (pacVar2 != null && pacVar2.a == view) {
            pacVar2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
