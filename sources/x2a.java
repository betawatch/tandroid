// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class x2a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && x2a.class == obj.getClass()) {
                x2a x2aVar = (x2a) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(x2aVar.c)) || Objects.equals(this.c, x2aVar.c);
                if (this.a != x2aVar.a || this.b != x2aVar.b || !z) {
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
