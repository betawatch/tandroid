// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ sm3 a;

    public /* synthetic */ xm4(sm3 sm3Var) {
        this.a = sm3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        zf4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (wnc wncVar : (List) obj) {
            if (wncVar.c == 1) {
                arrayList.add(wncVar);
            }
        }
        this.a.a(arrayList);
    }
}
