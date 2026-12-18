// default package

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class x18 {
    public final Bundle a;
    public IconCompat b;
    public final rp9[] c;
    public final boolean d;
    public final boolean e;
    public final byte f;
    public final int g;
    public final CharSequence h;
    public final PendingIntent i;

    /* JADX WARN: Multi-variable type inference failed */
    public x18(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, rp9[] rp9VarArr, boolean z, int i, boolean z2) {
        this.e = true;
        this.b = iconCompat;
        if (iconCompat != null && iconCompat.i() == 2) {
            this.g = iconCompat.g();
        }
        this.h = i28.c(charSequence);
        this.i = pendingIntent;
        this.a = bundle;
        this.c = rp9VarArr;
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
