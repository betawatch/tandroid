// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y92 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ege b;

    public /* synthetic */ y92(ege egeVar, byte b) {
        this.a = b;
        this.b = egeVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        ege egeVar = this.b;
        switch (b) {
            case 0:
                egeVar.a(new ax8((String) obj));
                break;
            case 1:
                q0f q0fVar = (q0f) obj;
                if (q0fVar != null) {
                    egeVar.a(q0fVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                ug5.m("disconnect session", str);
                egeVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                egeVar.a(Boolean.valueOf(z));
                break;
            case 4:
                egeVar.a((TL_stars.StarGift) obj);
                break;
            default:
                egeVar.a((Boolean) obj);
                break;
        }
    }
}
