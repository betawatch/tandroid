// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class wq9 implements gv9 {
    public final /* synthetic */ mr9 a;

    public wq9(mr9 mr9Var) {
        this.a = mr9Var;
    }

    public final int a(wl0 wl0Var) {
        int i;
        ArrayList arrayList = this.a.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        return bm.M((indexOf < 0 || (i = indexOf + 1) >= arrayList.size() || ((wl0) arrayList.get(i)).c <= 0) ? 11.0f : 5.0f);
    }

    public final int b(wl0 wl0Var) {
        ArrayList arrayList = this.a.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        return bm.M((indexOf <= 0 || ((wl0) arrayList.get(indexOf + (-1))).c <= 0) ? 8.0f : 2.0f);
    }

    public final void c(wl0 wl0Var, int i) {
        mr9 mr9Var = this.a;
        kr9 kr9Var = mr9Var.q3;
        if (i == 7) {
            mr9Var.b5(wl0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
        }
        mr9Var.k4 = null;
        mr9Var.l4 = wl0Var;
        aq9 aq9Var = mr9Var.S3;
        if (aq9Var != null) {
            aq9Var.d();
        }
        if (wl0Var != null) {
            jv9.c(wl0Var.b, "");
            View J1 = mr9Var.J1(wl0Var);
            if (J1 instanceof jv9) {
                ((jv9) J1).getEditText().setTextSilently("");
            }
        }
        aq9 aq9Var2 = mr9Var.S3;
        if (aq9Var2 != null) {
            aq9Var2.h();
        }
        byte b = 1;
        switch (i) {
            case 1:
                kr9Var.i(3);
                break;
            case 2:
                kr9Var.i(6);
                break;
            case 3:
                q92.p0(mr9Var.getContext(), "", new kp9(mr9Var, b), mr9Var.p3);
                break;
            case 4:
            case 5:
                kr9Var.i(1);
                break;
            case 6:
                mr9Var.w3();
                break;
        }
    }

    public final void d(wl0 wl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        mr9 mr9Var = this.a;
        if (!z3) {
            mr9Var.b5(wl0Var, pageBlock, i, i2, z, z2);
            return;
        }
        if (wl0Var == null) {
            wl0Var = mr9Var.h5();
        }
        if (wl0Var != null) {
            ArrayList arrayList = wl0Var.k;
            if (mr9Var.u3.indexOf(wl0Var) < 0 || mr9.A3(wl0Var) || wl0Var.i) {
                return;
            }
            aq9 aq9Var = mr9Var.S3;
            if (aq9Var != null) {
                aq9Var.d();
            }
            boolean z4 = arrayList.isEmpty() && !jv9.n(wl0Var.b);
            if (z4) {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                wl0Var.b = pageblockblockquote;
            } else {
                if (jv9.n(wl0Var.b)) {
                    long a = ko9.a();
                    TL_iv.RichText h = jv9.h(wl0Var.b);
                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                        mr9Var.v3.put(Long.valueOf(a), h);
                    }
                    arrayList.add(Long.valueOf(a));
                }
                wl0Var.b = new TL_iv.pageBlockParagraph();
                arrayList.add(Long.valueOf(ko9.a()));
            }
            mr9Var.A4();
            if (z4 && (mr9Var.findFocus() instanceof bp9)) {
                mr9Var.a2();
                aq9 aq9Var2 = mr9Var.S3;
                if (aq9Var2 != null) {
                    aq9Var2.h();
                }
                mr9Var.g3(wl0Var);
                return;
            }
            mr9Var.h3.O(false);
            aq9 aq9Var3 = mr9Var.S3;
            if (aq9Var3 != null) {
                aq9Var3.h();
            }
            mr9Var.post(new rq9(mr9Var, wl0Var, (byte) 5));
        }
    }
}
