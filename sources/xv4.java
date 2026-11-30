// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xv4 {
    public final List a;
    public final boolean b;

    public xv4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            kr5.i("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((s23) it.next()) instanceof zv4) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                kr5.i("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (s23 s23Var : this.a) {
            }
        }
    }
}
