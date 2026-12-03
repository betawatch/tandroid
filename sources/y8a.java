// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
