// default package

import android.os.Bundle;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z91 extends qe5 {
    public final /* synthetic */ e A0;
    public final /* synthetic */ int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z91(Bundle bundle, int i, e eVar) {
        super(bundle);
        this.z0 = i;
        this.A0 = eVar;
    }

    @Override // qe5
    public final void z0(HashSet hashSet) {
        int size = hashSet.size();
        int i = this.z0;
        if (size == 1) {
            w8d b2 = rd7.w1(i).b2((Long) hashSet.iterator().next());
            x8d c2 = rd7.w1(i).c2(b2.id);
            if (c2 == null) {
                tne tneVar = new tne();
                tneVar.id = rd7.w1(i).s1(b2.id);
                ConnectionsManager.getInstance(i).sendRequest(tneVar, new gc7((Object) this, i, (Object) b2, (byte) 2));
                return;
            }
            efi.m(b2, false, c2.video_calls_available, getParentActivity(), c2, l5.a(i));
        } else {
            tje tjeVar = new tje();
            tjeVar.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i).sendRequest(tjeVar, new gc7(i, (Object) hashSet, (Object) this.A0, (byte) 3));
        }
        finishFragment();
    }
}
