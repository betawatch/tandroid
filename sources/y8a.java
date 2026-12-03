// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class y8a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && y8a.class == obj.getClass()) {
                y8a y8aVar = (y8a) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(y8aVar.c)) || Objects.equals(this.c, y8aVar.c);
                if (this.a != y8aVar.a || this.b != y8aVar.b || !z) {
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
