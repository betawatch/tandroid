// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wr4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ jq3 a;

    public /* synthetic */ wr4(jq3 jq3Var) {
        this.a = jq3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        rk4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (iyc iycVar : (List) obj) {
            if (iycVar.c == 1) {
                arrayList.add(iycVar);
            }
        }
        this.a.a(arrayList);
    }
}
