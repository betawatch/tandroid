// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class w45 {
    public final List a;
    public final boolean b;

    public w45(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            to6.k("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((j73) it.next()) instanceof y45) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                to6.k("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (j73 j73Var : this.a) {
            }
        }
    }
}
