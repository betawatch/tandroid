// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vl3(int i, String str, VoIPService voIPService, boolean z) {
        this.a = (byte) 4;
        this.e = voIPService;
        this.b = i;
        this.d = z;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                pm.h3(new wl3((bm3) obj2, this.b, (oee) obj, this.d, tLObject, (byte) 0));
                break;
            case 1:
                pm.h3(new wl3((g1a) obj2, this.b, (oee) obj, this.d, tLObject, (byte) 1));
                break;
            case 2:
                pm.h3(new wl3((hba) obj2, tLObject, (waa) obj, this.d, this.b));
                break;
            case 3:
                pm.h3(new wl3((c0b) obj2, (int[]) obj, tLObject, this.b, this.d));
                break;
            default:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$57(this.b, this.d, (String) obj, tLObject, jxbVar);
                break;
        }
    }

    public /* synthetic */ vl3(hba hbaVar, waa waaVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = hbaVar;
        this.c = waaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ vl3(c0b c0bVar, int[] iArr, int i, boolean z) {
        this.a = (byte) 3;
        this.e = c0bVar;
        this.c = iArr;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ vl3(kgf kgfVar, int i, oee oeeVar, boolean z, byte b) {
        this.a = b;
        this.e = kgfVar;
        this.b = i;
        this.c = oeeVar;
        this.d = z;
    }
}
