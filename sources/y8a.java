// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
