// default package

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xlb extends p84 {
    public final Rect o;
    public final /* synthetic */ zlb p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xlb(zlb zlbVar, zlb zlbVar2) {
        super(zlbVar2);
        this.p = zlbVar;
        this.o = new Rect();
    }

    @Override // p84
    public final int g(float f, float f2) {
        int i;
        zlb zlbVar = this.p;
        int childCount = zlbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            slb e = zlbVar.e(i2);
            if (e.k > 0 && (i = e.l) > 0) {
                if (f >= e.p && f < r5 + r3) {
                    if (f2 >= e.q && f2 < r2 + i) {
                        return i2;
                    }
                }
            }
        }
        return TLObject.FLAG_31;
    }

    @Override // p84
    public final void h(ArrayList arrayList) {
        zlb zlbVar = this.p;
        int childCount = zlbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            slb e = zlbVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override // p84
    public final void l(int i, v4 v4Var) {
        Rect rect = this.o;
        if (i >= 0) {
            zlb zlbVar = this.p;
            if (i < zlbVar.getChildCount()) {
                slb e = zlbVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                rlb rlbVar = e.b;
                CharSequence text = rlbVar != null ? rlbVar.getText() : null;
                if (text == null || text.length() == 0) {
                    text = " ";
                }
                v4Var.o(text);
                TL_iv.pageTableCell pagetablecell = e.c;
                if (pagetablecell == null || !pagetablecell.header) {
                    return;
                }
                v4Var.k(true);
                return;
            }
        }
        rect.set(0, 0, 1, 1);
        v4Var.h(rect);
        v4Var.p(false);
        v4Var.j("");
    }
}
