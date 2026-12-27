// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class w6a implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ y6a a;

    public w6a(y6a y6aVar) {
        this.a = y6aVar;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        lk4.b("[LivePlayer] connectionState = " + i);
        y6a y6aVar = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (y6aVar.J == z2) {
            return;
        }
        y6aVar.J = z2;
        an.h3(new um6(y6aVar, (byte) 3));
    }
}
