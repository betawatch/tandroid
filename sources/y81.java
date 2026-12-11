// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
            arrayList.add(new vt6(0, ((z81) arrayList2.get(i)).d.a.getPath(), 0, ((z81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        View view = zf9Var.a;
        x81 x81Var = (x81) view;
        wma wmaVar = (wma) x81Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        l81 l81Var = ((z81) arrayList.get(i)).d;
        boolean z = l81Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(l81Var);
        File file = l81Var.a;
        long lastModified = file.lastModified();
        String M0 = l81Var.h == 5 ? jh6.M0(2131753926, null) : file.getName();
        String s = jh6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        wmaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            wmaVar.setPhoto(file.getPath());
        }
        wmaVar.getImageView().setRoundRadius(am.M(l81Var.h == 5 ? 20.0f : 4.0f));
        x81Var.d = z2;
        x81Var.c.setText(am.j0(l81Var.c, false, false));
        x81Var.a.a(this.r.h.j.contains(l81Var), z);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        x81 x81Var = new x81(this, viewGroup.getContext(), (byte) 0);
        x81Var.e = (byte) 2;
        x81Var.b.addView(new wma(3, null, viewGroup.getContext()));
        return new ie9(x81Var);
    }
}
