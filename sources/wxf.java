// default package

import java.util.Comparator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class wxf implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ wxf(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                long j = t9f.h(((Integer) obj).intValue()).c0;
                long j2 = t9f.h(((Integer) obj2).intValue()).c0;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 1:
                return Integer.compare(((a1g) obj).a.b, ((a1g) obj2).a.b);
            case 2:
                return Long.compare(((z0g) obj).b, ((z0g) obj2).b);
            default:
                return Long.compare(((w1g) obj2).A, ((w1g) obj).A);
        }
    }
}
