// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
            arrayList.add(new hu6(0, ((z81) arrayList2.get(i)).d.a.getPath(), 0, ((z81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        View view = ig9Var.a;
        x81 x81Var = (x81) view;
        dna dnaVar = (dna) x81Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        l81 l81Var = ((z81) arrayList.get(i)).d;
        boolean z = l81Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(l81Var);
        File file = l81Var.a;
        long lastModified = file.lastModified();
        String M0 = l81Var.h == 5 ? kh6.M0(2131753926, null) : file.getName();
        String s = kh6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        dnaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            dnaVar.setPhoto(file.getPath());
        }
        dnaVar.getImageView().setRoundRadius(bm.M(l81Var.h == 5 ? 20.0f : 4.0f));
        x81Var.d = z2;
        x81Var.c.setText(bm.j0(l81Var.c, false, false));
        x81Var.a.a(this.r.h.j.contains(l81Var), z);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        x81 x81Var = new x81(this, viewGroup.getContext(), (byte) 0);
        x81Var.e = (byte) 2;
        x81Var.b.addView(new dna(3, null, viewGroup.getContext()));
        return new re9(x81Var);
    }
}
