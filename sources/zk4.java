// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zk4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ dl3 a;

    public /* synthetic */ zk4(dl3 dl3Var) {
        this.a = dl3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ae4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (zic zicVar : (List) obj) {
            if (zicVar.c == 1) {
                arrayList.add(zicVar);
            }
        }
        this.a.a(arrayList);
    }
}
