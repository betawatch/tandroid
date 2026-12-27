// default package

import android.database.ContentObserver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yz2 extends ContentObserver {
    public final wd a;
    public final /* synthetic */ a03 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz2(a03 a03Var) {
        super(null);
        this.b = a03Var;
        this.a = new wd((byte) 25);
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        synchronized (this.b.f) {
            if (this.b.d) {
                return;
            }
            Utilities.e.a(this.a);
            Utilities.e.c(this.a, 500L);
        }
    }
}
