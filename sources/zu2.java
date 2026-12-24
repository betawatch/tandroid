// default package

import java.util.UUID;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class zu2 implements a15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zu2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // a15
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((iv2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((is4) obj).a.await();
                return nuc.a;
            default:
                ((qyc) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
