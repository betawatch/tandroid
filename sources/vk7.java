// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vk7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl7 b;

    public /* synthetic */ vk7(bl7 bl7Var, byte b) {
        this.a = b;
        this.b = bl7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bl7 bl7Var = this.b;
        switch (b) {
            case 0:
                al7 al7Var = bl7Var.l2;
                HashSet hashSet = bl7Var.Y1;
                if (hashSet.size() != 0 && al7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : bl7Var.d2.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    al7Var.a(arrayList);
                    bl7Var.dismiss();
                    break;
                }
                break;
            default:
                bl7Var.Y1.clear();
                bl7Var.T1.d.b(true);
                bl7Var.c1(true, false);
                break;
        }
    }
}
