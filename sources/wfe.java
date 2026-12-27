// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wfe {
    public static final wfe[] f = new wfe[4];
    public final int a;
    public final LongSparseLongArray b = new LongSparseLongArray();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final vfe e = new vfe(this);

    public wfe(int i) {
        this.a = i;
    }

    public final void a(oo9 oo9Var) {
        TLRPC.UserStatus userStatus;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = this.c;
        arrayList.clear();
        for (int i = 0; i < oo9Var.getChildCount(); i++) {
            View childAt = oo9Var.getChildAt(i);
            long dialogId = childAt instanceof vl3 ? ((vl3) childAt).getDialogId() : childAt instanceof jfe ? ((jfe) childAt).getDialogId() : 0L;
            LongSparseLongArray longSparseLongArray = this.b;
            int i2 = this.a;
            if (dialogId > 0) {
                TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(dialogId));
                if (b2 != null && !b2.bot && !b2.self && !b2.contact && (userStatus = b2.status) != null && !(userStatus instanceof TLRPC.TL_userStatusEmpty) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            } else {
                TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-dialogId));
                if (yg2.T(O0) && !yg2.p0(O0) && currentTimeMillis - longSparseLongArray.get(dialogId, 0L) > 3600000) {
                    longSparseLongArray.put(dialogId, currentTimeMillis);
                    arrayList.add(Long.valueOf(dialogId));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.d.addAll(arrayList);
        vfe vfeVar = this.e;
        an.r(vfeVar);
        an.i3(vfeVar, 300L);
    }
}
