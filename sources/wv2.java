// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wv2 implements ss7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y40 y40Var = (y40) obj;
                if (i == 25) {
                    y40Var.o(false);
                    break;
                }
                break;
            case 1:
                pte pteVar = (pte) obj;
                if (i == 269) {
                    pteVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                h85 h85Var = (h85) obj;
                if (h85Var.p >= 0 && h85Var.i()) {
                    h85Var.r();
                    break;
                }
                break;
            case 3:
                ((ky0) obj).invalidate();
                break;
            case 4:
                h59 h59Var = (h59) obj;
                if (objArr.length > 1 && objArr[1] == h59Var.n2) {
                    h59Var.y0();
                    break;
                }
                break;
            case 5:
                bre breVar = (bre) obj;
                if (i == 263) {
                    pm.h3(new ocb(breVar, (byte) 11));
                    break;
                }
                break;
            case 6:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                m3g m3gVar = (m3g) obj;
                if (!m3gVar.r && (zaVar = m3gVar.a) != null) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
        }
    }
}
