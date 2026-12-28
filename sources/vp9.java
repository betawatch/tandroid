// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class vp9 {
    public final /* synthetic */ mq9 a;

    public vp9(mq9 mq9Var) {
        this.a = mq9Var;
    }

    public final void a(nm0 nm0Var) {
        mq9 mq9Var = this.a;
        ArrayList arrayList = mq9Var.w3;
        int indexOf = arrayList.indexOf(nm0Var);
        if (indexOf < 0 || !mq9.C3(nm0Var)) {
            return;
        }
        int V3 = mq9Var.V3(indexOf);
        if (V3 >= arrayList.size()) {
            V3 = arrayList.size() - 1;
        }
        bp9 bp9Var = mq9Var.U3;
        if (bp9Var != null) {
            bp9Var.d();
        }
        while (V3 >= indexOf) {
            arrayList.remove(V3);
            V3--;
        }
        nm0 nm0Var2 = null;
        nm0 nm0Var3 = indexOf > 0 ? (nm0) arrayList.get(indexOf - 1) : null;
        if (nm0Var3 != null && !nm0Var3.i && !mq9.C3(nm0Var3) && !mq9.J3(nm0Var3.b)) {
            nm0Var2 = nm0Var3;
        }
        if (arrayList.isEmpty()) {
            nm0Var2 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(nm0Var2);
        }
        mq9Var.j3.O(false);
        bp9 bp9Var2 = mq9Var.U3;
        if (bp9Var2 != null) {
            bp9Var2.h();
        }
        if (nm0Var2 != null) {
            mq9Var.post(new ip9(mq9Var, nm0Var2, (byte) 23));
        }
    }
}
