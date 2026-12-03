// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class vi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qd[] b;

    public /* synthetic */ vi0(qd[] qdVarArr, byte b) {
        this.a = b;
        this.b = qdVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qd[] qdVarArr = this.b;
        switch (b) {
            case 0:
                qd qdVar = new qd(3, null, a.b);
                qdVarArr[0] = qdVar;
                qdVar.q(500L);
                break;
            case 1:
                qd qdVar2 = qdVarArr[0];
                if (qdVar2 != null) {
                    qdVar2.dismiss();
                    break;
                }
                break;
            case 2:
                try {
                    qdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                qdVarArr[0] = null;
                break;
            case 3:
                try {
                    qdVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                qdVarArr[0] = null;
                break;
            case 4:
                pl.e3(new vi0(qdVarArr, (byte) 6));
                break;
            case 5:
                pl.e3(new vi0(qdVarArr, (byte) 7));
                break;
            case 6:
                qdVarArr[0].dismiss();
                break;
            case 7:
                qdVarArr[0].dismiss();
                break;
            case 8:
                qd qdVar3 = qdVarArr[0];
                if (qdVar3 != null) {
                    qdVar3.dismiss();
                    break;
                }
                break;
            case 9:
                try {
                    qdVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                qdVarArr[0] = null;
                break;
            default:
                try {
                    qdVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                qdVarArr[0] = null;
                break;
        }
    }
}
