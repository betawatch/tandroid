// default package

import java.util.UUID;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wt2 implements vz4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wt2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vz4
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fu2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((cr4) obj).a.await();
                return fsc.a;
            default:
                ((ewc) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
