// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class yo9 implements ht9 {
    public final /* synthetic */ op9 a;

    public yo9(op9 op9Var) {
        this.a = op9Var;
    }

    public final int a(ql0 ql0Var) {
        int i;
        ArrayList arrayList = this.a.u3;
        int indexOf = arrayList.indexOf(ql0Var);
        return ul.M((indexOf < 0 || (i = indexOf + 1) >= arrayList.size() || ((ql0) arrayList.get(i)).c <= 0) ? 11.0f : 5.0f);
    }

    public final int b(ql0 ql0Var) {
        ArrayList arrayList = this.a.u3;
        int indexOf = arrayList.indexOf(ql0Var);
        return ul.M((indexOf <= 0 || ((ql0) arrayList.get(indexOf + (-1))).c <= 0) ? 8.0f : 2.0f);
    }

    public final void c(ql0 ql0Var, int i) {
        op9 op9Var = this.a;
        mp9 mp9Var = op9Var.q3;
        if (i == 7) {
            op9Var.b5(ql0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
        }
        op9Var.k4 = null;
        op9Var.l4 = ql0Var;
        co9 co9Var = op9Var.S3;
        if (co9Var != null) {
            co9Var.d();
        }
        if (ql0Var != null) {
            kt9.c(ql0Var.b, "");
            View J1 = op9Var.J1(ql0Var);
            if (J1 instanceof kt9) {
                ((kt9) J1).getEditText().setTextSilently("");
            }
        }
        co9 co9Var2 = op9Var.S3;
        if (co9Var2 != null) {
            co9Var2.h();
        }
        switch (i) {
            case 1:
                mp9Var.c(3);
                break;
            case 2:
                mp9Var.c(6);
                break;
            case 3:
                o92.o0(op9Var.getContext(), "", new cn7(op9Var, (byte) 29), op9Var.p3);
                break;
            case 4:
            case 5:
                mp9Var.c(1);
                break;
            case 6:
                op9Var.w3();
                break;
        }
    }

    public final void d(ql0 ql0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        op9 op9Var = this.a;
        if (!z3) {
            op9Var.b5(ql0Var, pageBlock, i, i2, z, z2);
            return;
        }
        if (ql0Var == null) {
            ql0Var = op9Var.h5();
        }
        if (ql0Var != null) {
            ArrayList arrayList = ql0Var.k;
            if (op9Var.u3.indexOf(ql0Var) < 0 || op9.A3(ql0Var) || ql0Var.i) {
                return;
            }
            co9 co9Var = op9Var.S3;
            if (co9Var != null) {
                co9Var.d();
            }
            boolean z4 = arrayList.isEmpty() && !kt9.n(ql0Var.b);
            if (z4) {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                ql0Var.b = pageblockblockquote;
            } else {
                if (kt9.n(ql0Var.b)) {
                    long a = om9.a();
                    TL_iv.RichText h = kt9.h(ql0Var.b);
                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                        op9Var.v3.put(Long.valueOf(a), h);
                    }
                    arrayList.add(Long.valueOf(a));
                }
                ql0Var.b = new TL_iv.pageBlockParagraph();
                arrayList.add(Long.valueOf(om9.a()));
            }
            op9Var.A4();
            if (z4 && (op9Var.findFocus() instanceof en9)) {
                op9Var.a2();
                co9 co9Var2 = op9Var.S3;
                if (co9Var2 != null) {
                    co9Var2.h();
                }
                op9Var.g3(ql0Var);
                return;
            }
            op9Var.h3.O(false);
            co9 co9Var3 = op9Var.S3;
            if (co9Var3 != null) {
                co9Var3.h();
            }
            op9Var.post(new so9(op9Var, ql0Var, (byte) 5));
        }
    }
}
