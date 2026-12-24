// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xz4 {
    public final List a;
    public final boolean b;

    public xz4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            vi6.i("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((z43) it.next()) instanceof zz4) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                vi6.i("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (z43 z43Var : this.a) {
            }
        }
    }
}
