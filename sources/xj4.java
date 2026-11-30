// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xj4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ ik3 a;

    public /* synthetic */ xj4(ik3 ik3Var) {
        this.a = ik3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        yc4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (mgc mgcVar : (List) obj) {
            if (mgcVar.c == 1) {
                arrayList.add(mgcVar);
            }
        }
        this.a.a(arrayList);
    }
}
