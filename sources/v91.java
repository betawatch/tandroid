// default package

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class v91 extends m91 {
    public nu2 n;
    public final ArrayList r;
    public pq2 s;
    public final /* synthetic */ aa1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v91(aa1 aa1Var) {
        super(aa1Var, 1);
        this.w = aa1Var;
        this.r = new ArrayList();
    }

    @Override // m91, l91
    public final void F() {
        super.F();
        ArrayList arrayList = this.r;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                return;
            }
            arrayList.add(new p07(0, ((t91) arrayList2.get(i)).d.a.getPath(), 0, ((t91) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        if (this.s == null) {
            pq2 pq2Var = new pq2(new ColorDrawable(j6c.v0(null, j6c.R9, false)), j6c.L4);
            this.s = pq2Var;
            pq2Var.x = true;
        }
        p0b p0bVar = (p0b) co9Var.a;
        f91 f91Var = ((t91) this.e.get(i)).d;
        Object tag = p0bVar.getTag();
        ImageReceiver imageReceiver = p0bVar.c;
        boolean z = f91Var == tag;
        p0bVar.setTag(f91Var);
        int max = (int) Math.max(100.0f, cm.e1().x / cm.p);
        byte b = f91Var.d;
        File file = f91Var.a;
        if (b == 1) {
            imageReceiver.c0(qy5.g("vthumb://0:" + file.getAbsolutePath()), nk4.o(max, max, "_"), this.s, null, null, 0);
            p0bVar.m(cm.j0(f91Var.c, false, false), true);
        } else {
            imageReceiver.c0(qy5.g("thumb://0:" + file.getAbsolutePath()), nk4.o(max, max, "_"), this.s, null, null, 0);
            p0bVar.m(cm.j0(f91Var.c, false, false), false);
        }
        p0bVar.j(this.w.h.j.contains(f91Var), z);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new nu2(viewGroup.getContext(), null);
        }
        u91 u91Var = new u91(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        u91Var.setStyle(1);
        return new lm9(u91Var);
    }
}
