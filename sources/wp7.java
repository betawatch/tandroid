// default package

import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_account_getSavedMusicIds;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wp7 {
    public final int a;
    public final HashSet b = new HashSet();
    public boolean c;
    public boolean d;

    public wp7(int i) {
        this.a = i;
        if (this.c || this.d) {
            return;
        }
        this.c = true;
        TLMethod_account_getSavedMusicIds tLMethod_account_getSavedMusicIds = new TLMethod_account_getSavedMusicIds();
        tLMethod_account_getSavedMusicIds.hash = 0L;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getSavedMusicIds, new qk5(this, (byte) 12));
    }
}
