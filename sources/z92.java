// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z92 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qhe b;

    public /* synthetic */ z92(qhe qheVar, byte b) {
        this.a = b;
        this.b = qheVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                qheVar.a(new ay8((String) obj));
                break;
            case 1:
                f2f f2fVar = (f2f) obj;
                if (f2fVar != null) {
                    qheVar.a(f2fVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                wg5.m("disconnect session", str);
                qheVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                qheVar.a(Boolean.valueOf(z));
                break;
            case 4:
                qheVar.a((TL_stars.StarGift) obj);
                break;
            default:
                qheVar.a((Boolean) obj);
                break;
        }
    }
}
