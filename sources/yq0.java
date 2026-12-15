// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class yq0 implements smc {
    public final /* synthetic */ byte a;

    public /* synthetic */ yq0(byte b) {
        this.a = b;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList n = jfc.n();
                int size = n.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = n.get(i);
                    i++;
                    int i2 = qs0.b;
                    iic M = iic.M(qs0.class);
                    M.H = (bfc) obj3;
                    arrayList.add(M);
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

    public /* synthetic */ yq0(Object obj, byte b) {
        this.a = b;
    }
}
