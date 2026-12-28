// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z72 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d8f b;

    public /* synthetic */ z72(d8f d8fVar, byte b) {
        this.a = b;
        this.b = d8fVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                d8fVar.a(new qp8((String) obj));
                break;
            case 1:
                qsf qsfVar = (qsf) obj;
                if (qsfVar != null) {
                    d8fVar.a(qsfVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                sc5.m("disconnect session", str);
                d8fVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                d8fVar.a(Boolean.valueOf(z));
                break;
            case 4:
                d8fVar.a((TL_stars.StarGift) obj);
                break;
            default:
                d8fVar.a((Boolean) obj);
                break;
        }
    }
}
