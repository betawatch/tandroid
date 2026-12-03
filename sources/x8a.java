// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class x8a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && x8a.class == obj.getClass()) {
                x8a x8aVar = (x8a) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(x8aVar.c)) || Objects.equals(this.c, x8aVar.c);
                if (this.a != x8aVar.a || this.b != x8aVar.b || !z) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), Boolean.valueOf(this.b), this.c);
    }
}
