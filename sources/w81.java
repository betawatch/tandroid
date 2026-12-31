// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class w81 extends r81 {
    public final ArrayList n;
    public final /* synthetic */ e91 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w81(e91 e91Var) {
        super(e91Var, 2);
        this.r = e91Var;
        this.n = new ArrayList();
    }

    @Override // r81, q81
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
            arrayList.add(new ds6(0, ((x81) arrayList2.get(i)).d.a.getPath(), 0, ((x81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        View view = rc9Var.a;
        v81 v81Var = (v81) view;
        qia qiaVar = (qia) v81Var.b.getChildAt(0);
        ArrayList arrayList = this.e;
        k81 k81Var = ((x81) arrayList.get(i)).d;
        boolean z = k81Var == view.getTag();
        boolean z2 = i != arrayList.size() - 1;
        view.setTag(k81Var);
        File file = k81Var.a;
        long lastModified = file.lastModified();
        String M0 = k81Var.h == 5 ? rf6.M0(2131753894, null) : file.getName();
        String s = rf6.s(lastModified / 1000, true);
        String name = file.getName();
        Pattern pattern = Utilities.a;
        int lastIndexOf = name.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? name.substring(lastIndexOf + 1) : null;
        qiaVar.d(M0, s, substring != null ? substring.toUpperCase() : null, null, 0, z2);
        if (!z) {
            qiaVar.setPhoto(file.getPath());
        }
        qiaVar.getImageView().setRoundRadius(pm.M(k81Var.h == 5 ? 20.0f : 4.0f));
        v81Var.d = z2;
        v81Var.c.setText(pm.j0(k81Var.c, false, false));
        v81Var.a.a(this.r.h.j.contains(k81Var), z);
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        v81 v81Var = new v81(this, viewGroup.getContext(), (byte) 0);
        v81Var.e = (byte) 2;
        v81Var.b.addView(new qia(3, null, viewGroup.getContext()));
        return new bb9(v81Var);
    }
}
