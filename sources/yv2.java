// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yv2 implements hq7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        wa waVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c30 c30Var = (c30) obj;
                if (i == 25) {
                    c30Var.o(false);
                    break;
                }
                break;
            case 1:
                oqb oqbVar = (oqb) obj;
                if (i == 263) {
                    oqbVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((fx0) obj).invalidate();
                break;
            case 3:
                v39 v39Var = (v39) obj;
                if (objArr.length > 1 && objArr[1] == v39Var.k2) {
                    v39Var.y0();
                    break;
                }
                break;
            case 4:
                aob aobVar = (aob) obj;
                if (i == 257) {
                    hl.d3(new qbb(aobVar, (byte) 15));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                syc sycVar = (syc) obj;
                if (!sycVar.r && (waVar = sycVar.a) != null) {
                    waVar.g3.O(true);
                    break;
                }
                break;
        }
    }
}
