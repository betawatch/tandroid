// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class y45 {
    public final List a;
    public final boolean b;

    public y45(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            wo6.j("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((l73) it.next()) instanceof a55) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                wo6.j("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (l73 l73Var : this.a) {
            }
        }
    }
}
