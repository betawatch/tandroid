// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ fn3 a;

    public /* synthetic */ vn4(fn3 fn3Var) {
        this.a = fn3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ug4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (ddf ddfVar : (List) obj) {
            if (ddfVar.c == 1) {
                arrayList.add(ddfVar);
            }
        }
        this.a.a(arrayList);
    }
}
