// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class xi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie[] b;

    public /* synthetic */ xi0(ie[] ieVarArr, byte b) {
        this.a = b;
        this.b = ieVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ie[] ieVarArr = this.b;
        switch (b) {
            case 0:
                ie ieVar = new ie(3, null, a.b);
                ieVarArr[0] = ieVar;
                ieVar.q(500L);
                break;
            case 1:
                ie ieVar2 = ieVarArr[0];
                if (ieVar2 != null) {
                    ieVar2.dismiss();
                    break;
                }
                break;
            case 2:
                try {
                    ieVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                ieVarArr[0] = null;
                break;
            case 3:
                try {
                    ieVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                ieVarArr[0] = null;
                break;
            case 4:
                hm.c3(new xi0(ieVarArr, (byte) 6));
                break;
            case 5:
                hm.c3(new xi0(ieVarArr, (byte) 7));
                break;
            case 6:
                ieVarArr[0].dismiss();
                break;
            case 7:
                ieVarArr[0].dismiss();
                break;
            case 8:
                ie ieVar3 = ieVarArr[0];
                if (ieVar3 != null) {
                    ieVar3.dismiss();
                    break;
                }
                break;
            case 9:
                try {
                    ieVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                ieVarArr[0] = null;
                break;
            default:
                try {
                    ieVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                ieVarArr[0] = null;
                break;
        }
    }
}
