// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class y5a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && y5a.class == obj.getClass()) {
                y5a y5aVar = (y5a) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(y5aVar.c)) || Objects.equals(this.c, y5aVar.c);
                if (this.a != y5aVar.a || this.b != y5aVar.b || !z) {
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
