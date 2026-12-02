// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zk4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ dl3 a;

    public /* synthetic */ zk4(dl3 dl3Var) {
        this.a = dl3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        zd4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (cjc cjcVar : (List) obj) {
            if (cjcVar.c == 1) {
                arrayList.add(cjcVar);
            }
        }
        this.a.a(arrayList);
    }
}
