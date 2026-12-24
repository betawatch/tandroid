// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ rfc c;

    public /* synthetic */ yo3(boolean[] zArr, rfc rfcVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = rfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                rfc rfcVar = this.c;
                np3[] np3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    rfcVar.a(null, null, true);
                    break;
                }
                break;
            case 1:
                boolean[] zArr2 = this.b;
                rfc rfcVar2 = this.c;
                np3[] np3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    rfcVar2.a(null, null, true);
                    break;
                }
                break;
            case 2:
                boolean[] zArr3 = this.b;
                rfc rfcVar3 = this.c;
                np3[] np3VarArr3 = DictationAsr.a;
                if (!zArr3[0]) {
                    rfcVar3.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr4 = this.b;
                rfc rfcVar4 = this.c;
                np3[] np3VarArr4 = DictationAsr.a;
                if (!zArr4[0]) {
                    rfcVar4.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
