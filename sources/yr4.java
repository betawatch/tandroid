// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ lq3 a;

    public /* synthetic */ yr4(lq3 lq3Var) {
        this.a = lq3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        tk4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (tzc tzcVar : (List) obj) {
            if (tzcVar.c == 1) {
                arrayList.add(tzcVar);
            }
        }
        this.a.a(arrayList);
    }
}
