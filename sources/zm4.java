// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ bi3 a;

    public /* synthetic */ zm4(bi3 bi3Var) {
        this.a = bi3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        bg4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (doc docVar : (List) obj) {
            if (docVar.c == 1) {
                arrayList.add(docVar);
            }
        }
        this.a.a(arrayList);
    }
}
