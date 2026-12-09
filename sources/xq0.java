// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xq0 implements zkc {
    public final /* synthetic */ byte a;

    public /* synthetic */ xq0(byte b) {
        this.a = b;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList n = ndc.n();
                int size = n.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = n.get(i);
                    i++;
                    int i2 = ps0.b;
                    sgc L = sgc.L(ps0.class);
                    L.H = (fdc) obj3;
                    arrayList.add(L);
                }
                break;
            case 2:
                break;
            case 3:
                break;
            default:
                Boolean bool = (Boolean) obj;
                HashSet<Long> hashSet = (HashSet) obj2;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.convertToConferenceCall(bool.booleanValue(), hashSet);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xq0(Object obj, byte b) {
        this.a = b;
    }
}
