// default package

import android.telephony.SubscriptionManager;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xua extends SubscriptionManager.OnSubscriptionsChangedListener {
    public boolean a;

    @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
    public final void onSubscriptionsChanged() {
        if (this.a) {
            this.a = false;
        } else {
            Utilities.d.b(new uua((byte) 1));
        }
    }
}
