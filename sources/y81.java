// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class y81 extends s81 {
    public final ArrayList n;
    public final /* synthetic */ g91 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y81(g91 g91Var) {
        super(g91Var, 2);
        this.r = g91Var;
        this.n = new ArrayList();
    }

    @Override // s81, r81
    public final void F() {
        super.F();
        ArrayList arrayList = this.n;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                return;
            }
            arrayList.add(new xv6(0, ((z81) arrayList2.get(i)).d.a.getPath(), 0, ((z81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        View view = cj9Var.a;
        x81 x81Var = (x81) view;
        jqa jqaVar = (jqa) x81Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        l81 l81Var = ((z81) arrayList.get(i)).d;
        boolean z = l81Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(l81Var);
        File file = l81Var.a;
        long lastModified = file.lastModified();
        String M0 = l81Var.h == 5 ? wi6.M0(2131753926, null) : file.getName();
        String s = wi6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        jqaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            jqaVar.setPhoto(file.getPath());
        }
        jqaVar.getImageView().setRoundRadius(bm.M(l81Var.h == 5 ? 20.0f : 4.0f));
        x81Var.d = z2;
        x81Var.c.setText(bm.j0(l81Var.c, false, false));
        x81Var.a.a(this.r.h.j.contains(l81Var), z);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        x81 x81Var = new x81(this, viewGroup.getContext(), (byte) 0);
        x81Var.e = (byte) 2;
        x81Var.b.addView(new jqa(3, null, viewGroup.getContext()));
        return new lh9(x81Var);
    }
}
