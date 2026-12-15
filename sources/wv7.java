// default package

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class wv7 {
    public final Bundle a;
    public IconCompat b;
    public final vi9[] c;
    public final boolean d;
    public final boolean e;
    public final byte f;
    public final int g;
    public final CharSequence h;
    public final PendingIntent i;

    /* JADX WARN: Multi-variable type inference failed */
    public wv7(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, vi9[] vi9VarArr, boolean z, int i, boolean z2) {
        this.e = true;
        this.b = iconCompat;
        if (iconCompat != null && iconCompat.i() == 2) {
            this.g = iconCompat.g();
        }
        this.h = hw7.c(charSequence);
        this.i = pendingIntent;
        this.a = bundle;
        this.c = vi9VarArr;
        this.d = z;
        this.f = i;
        this.e = z2;
    }

    public final IconCompat a() {
        int i;
        IconCompat iconCompat = this.b;
        if (iconCompat != null || (i = this.g) == 0) {
            return iconCompat;
        }
        IconCompat e = IconCompat.e(null, "", i);
        this.b = e;
        return e;
    }
}
