// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ rcc c;

    public /* synthetic */ wo3(boolean[] zArr, rcc rccVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = rccVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                rcc rccVar = this.c;
                hp3[] hp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    rccVar.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                rcc rccVar2 = this.c;
                hp3[] hp3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    rccVar2.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
