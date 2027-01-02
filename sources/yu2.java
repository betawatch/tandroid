// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yu2 implements fq7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yu2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                x40 x40Var = (x40) obj;
                if (i == 25) {
                    x40Var.o(false);
                    break;
                }
                break;
            case 1:
                tte tteVar = (tte) obj;
                if (i == 269) {
                    tteVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                l65 l65Var = (l65) obj;
                if (l65Var.p >= 0 && l65Var.i()) {
                    l65Var.r();
                    break;
                }
                break;
            case 3:
                ((fy0) obj).invalidate();
                break;
            case 4:
                v19 v19Var = (v19) obj;
                if (objArr.length > 1 && objArr[1] == v19Var.n2) {
                    v19Var.y0();
                    break;
                }
                break;
            case 5:
                gre greVar = (gre) obj;
                if (i == 263) {
                    pm.h3(new x7b(greVar, (byte) 10));
                    break;
                }
                break;
            case 6:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                j3g j3gVar = (j3g) obj;
                if (!j3gVar.r && (zaVar = j3gVar.a) != null) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
        }
    }
}
