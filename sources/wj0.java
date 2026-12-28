// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze[] b;

    public /* synthetic */ wj0(ze[] zeVarArr, byte b) {
        this.a = b;
        this.b = zeVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ze[] zeVarArr = this.b;
        switch (b) {
            case 0:
                ze zeVar = new ze(3, null, a.b);
                zeVarArr[0] = zeVar;
                zeVar.r(500L);
                break;
            case 1:
                ze zeVar2 = zeVarArr[0];
                if (zeVar2 != null) {
                    zeVar2.dismiss();
                    break;
                }
                break;
            case 2:
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                zeVarArr[0] = null;
                break;
            case 3:
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                zeVarArr[0] = null;
                break;
            case 4:
                nm.h3(new wj0(zeVarArr, (byte) 6));
                break;
            case 5:
                nm.h3(new wj0(zeVarArr, (byte) 7));
                break;
            case 6:
                zeVarArr[0].dismiss();
                break;
            case 7:
                zeVarArr[0].dismiss();
                break;
            case 8:
                ze zeVar3 = zeVarArr[0];
                if (zeVar3 != null) {
                    zeVar3.dismiss();
                    break;
                }
                break;
            case 9:
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                zeVarArr[0] = null;
                break;
            default:
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                zeVarArr[0] = null;
                break;
        }
    }
}
