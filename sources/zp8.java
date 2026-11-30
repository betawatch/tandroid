// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp8 implements kv4, b99, kd5 {
    public final /* synthetic */ bq8 a;

    public /* synthetic */ zp8(bq8 bq8Var) {
        this.a = bq8Var;
    }

    @Override // kd5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.Y();
    }

    @Override // b99
    public final boolean e(int i, View view) {
        bq8 bq8Var = this.a;
        if (i < bq8Var.r || i >= bq8Var.s) {
            return false;
        }
        if (!bq8Var.E) {
            throw null;
        }
        bq8Var.X(Long.valueOf(bq8Var.getMessagesController().x0.keyAt(i - bq8Var.r)), view);
        return true;
    }

    @Override // kv4
    public final Object j(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(pqb.p1(0.12f, pqb.w0(null, pqb.p7, false)));
        }
        return null;
    }
}
