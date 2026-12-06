// default package

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class v81 extends n81 {
    public ss2 n;
    public final ArrayList r;
    public uo2 s;
    public final /* synthetic */ a91 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v81(a91 a91Var) {
        super(a91Var, 1);
        this.w = a91Var;
        this.r = new ArrayList();
    }

    @Override // n81, m81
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
            arrayList.add(new ct6(0, ((t81) arrayList2.get(i)).d.a.getPath(), 0, ((t81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        if (this.s == null) {
            uo2 uo2Var = new uo2(new ColorDrawable(svb.x0(null, svb.X9, false)), svb.R4);
            this.s = uo2Var;
            uo2Var.x = true;
        }
        sqa sqaVar = (sqa) ef9Var.a;
        g81 g81Var = ((t81) this.e.get(i)).d;
        Object tag = sqaVar.getTag();
        ImageReceiver imageReceiver = sqaVar.c;
        boolean z = g81Var == tag;
        sqaVar.setTag(g81Var);
        int max = (int) Math.max(100.0f, ul.d1().x / ul.p);
        byte b = g81Var.d;
        File file = g81Var.a;
        if (b == 1) {
            imageReceiver.d0(sr5.g("vthumb://0:" + file.getAbsolutePath()), xg4.m(max, max, "_"), this.s, null, null, 0);
            sqaVar.m(ul.j0(g81Var.c, false, false), true);
        } else {
            imageReceiver.d0(sr5.g("thumb://0:" + file.getAbsolutePath()), xg4.m(max, max, "_"), this.s, null, null, 0);
            sqaVar.m(ul.j0(g81Var.c, false, false), false);
        }
        sqaVar.i(this.w.h.j.contains(g81Var), z);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new ss2(viewGroup.getContext(), null);
        }
        u81 u81Var = new u81(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        u81Var.setStyle(1);
        return new md9(u81Var);
    }
}
